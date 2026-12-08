package lk.chemlab.service;

import java.time.Instant;
import java.util.Comparator;
import lk.chemlab.domain.AppUser;
import lk.chemlab.domain.Repositories;
import lk.chemlab.domain.Subscription;
import org.springframework.stereotype.Service;

@Service
public class EntitlementService {
    public record Entitlements(boolean active, String plan, Instant expiresAt) {}

    private final Repositories.Subscriptions subs;

    public EntitlementService(Repositories.Subscriptions subs) { this.subs = subs; }

    /** Active if any subscription, from PayHere or either app store, is active now. The latest expiry wins. */
    public Entitlements of(AppUser user) {
        Instant now = Instant.now();
        return subs.findByUserOrderByCreatedAtDesc(user).stream()
                .filter(s -> s.isActiveAt(now))
                .max(Comparator.comparing(s -> s.getExpiresAt() == null ? Instant.MAX : s.getExpiresAt()))
                .map(s -> new Entitlements(true, s.getPlan(), s.getExpiresAt()))
                .orElse(new Entitlements(false, null, null));
    }
}
