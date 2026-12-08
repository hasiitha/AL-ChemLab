package lk.chemlab.web;

import com.fasterxml.jackson.databind.JsonNode;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;
import lk.chemlab.config.AppProperties;
import lk.chemlab.domain.Repositories;
import lk.chemlab.domain.Subscription;
import lk.chemlab.service.PayHereService;
import lk.chemlab.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

/** Server-to-server callbacks from the payment providers. */
@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {
    private final PayHereService payhere;
    private final AppProperties props;
    private final UserService users;
    private final Repositories.Subscriptions subs;

    public WebhookController(PayHereService payhere, AppProperties props, UserService users, Repositories.Subscriptions subs) {
        this.payhere = payhere; this.props = props; this.users = users; this.subs = subs;
    }

    /** PayHere posts form fields to notify_url. Always 200, so PayHere does not retry forever; bad signatures are ignored inside. */
    @PostMapping(path = "/payhere", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Void> payhere(@RequestParam Map<String, String> form) {
        payhere.handleNotify(form);
        return ResponseEntity.ok().build();
    }

    /**
     * RevenueCat forwards App Store and Google Play subscription events. The app sets RevenueCat's
     * app_user_id to the install's device id, so purchases on a phone unlock the same account.
     */
    @PostMapping("/revenuecat")
    @Transactional
    public ResponseEntity<Void> revenuecat(@RequestHeader(value = "Authorization", required = false) String auth, @RequestBody JsonNode body) {
        String expected = props.revenuecat().webhookAuth();
        if (expected == null || expected.isBlank() || auth == null
                || !MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), auth.getBytes(StandardCharsets.UTF_8))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        JsonNode e = body.path("event");
        String type = e.path("type").asText();
        String device = e.path("app_user_id").asText();
        String txn = e.path("original_transaction_id").asText(e.path("id").asText());
        var source = "PLAY_STORE".equals(e.path("store").asText()) ? Subscription.Source.PLAY_STORE : Subscription.Source.APP_STORE;
        var user = users.forDevice(device);
        Subscription s = subs.findByOrderId(txn).orElseGet(() -> subs.save(new Subscription(user, e.path("product_id").asText("store"), source, txn)));
        if (e.hasNonNull("expiration_at_ms")) s.setExpiresAt(Instant.ofEpochMilli(e.path("expiration_at_ms").asLong()));
        switch (type) {
            case "INITIAL_PURCHASE", "RENEWAL", "UNCANCELLATION", "PRODUCT_CHANGE" -> s.setStatus(Subscription.Status.ACTIVE);
            case "CANCELLATION" -> s.setStatus(Subscription.Status.CANCELLED);
            case "EXPIRATION" -> s.setStatus(Subscription.Status.EXPIRED);
            default -> { /* BILLING_ISSUE, TEST and others: no change */ }
        }
        return ResponseEntity.ok().build();
    }
}
