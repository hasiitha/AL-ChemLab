package lk.chemlab.config;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Settings under "chemlab." in application.yml. Secrets come from environment variables, never from git. */
@ConfigurationProperties(prefix = "chemlab")
public record AppProperties(
        /** Master switch. false = every lab is free and checkout is closed (v1). Flip at rollout, no app redeploy needed. */
        boolean subscriptionsEnabled,
        String adminToken,
        List<String> allowedOrigins,
        int feedbackPerDevicePerDay,
        Map<String, Plan> plans,
        PayHere payhere,
        RevenueCat revenuecat,
        GitHub github) {

    /** A subscription plan sold on the web through PayHere. */
    public record Plan(String name, BigDecimal amount, String currency, String recurrence, String duration, int months) {}

    public record PayHere(boolean sandbox, String merchantId, String merchantSecret, String returnUrl, String cancelUrl, String notifyUrl) {
        public String checkoutUrl() {
            return sandbox ? "https://sandbox.payhere.lk/pay/checkout" : "https://www.payhere.lk/pay/checkout";
        }
    }

    /** RevenueCat sends App Store and Google Play subscription events to our webhook with this Authorization value. */
    public record RevenueCat(String webhookAuth) {}

    /** Optional: copy each suggestion into GitHub Issues so the weekly review can work from the repo. */
    public record GitHub(String repo, String token, String label) {
        public boolean enabled() { return repo != null && !repo.isBlank() && token != null && !token.isBlank(); }
    }
}
