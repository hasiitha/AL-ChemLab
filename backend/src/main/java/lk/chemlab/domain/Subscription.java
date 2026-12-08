package lk.chemlab.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Subscription {
    public enum Status { PENDING, ACTIVE, CANCELLED, EXPIRED, FAILED }
    public enum Source { PAYHERE, APP_STORE, PLAY_STORE }

    @Id
    private UUID id = UUID.randomUUID();
    @ManyToOne(optional = false)
    private AppUser user;
    @Column(nullable = false)
    private String plan;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Source source;
    /** Our order id sent to PayHere, or the store's transaction id. */
    @Column(unique = true)
    private String orderId;
    /** PayHere subscription_id, used to cancel or retry through their API. */
    private String externalSubscriptionId;
    private Instant expiresAt;
    @Column(nullable = false)
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    protected Subscription() {}
    public Subscription(AppUser user, String plan, Source source, String orderId) {
        this.user = user; this.plan = plan; this.source = source; this.orderId = orderId;
    }

    public boolean isActiveAt(Instant now) {
        return status == Status.ACTIVE && (expiresAt == null || expiresAt.isAfter(now));
    }

    public UUID getId() { return id; }
    public AppUser getUser() { return user; }
    public String getPlan() { return plan; }
    public Status getStatus() { return status; }
    public void setStatus(Status s) { this.status = s; this.updatedAt = Instant.now(); }
    public Source getSource() { return source; }
    public String getOrderId() { return orderId; }
    public String getExternalSubscriptionId() { return externalSubscriptionId; }
    public void setExternalSubscriptionId(String id) { this.externalSubscriptionId = id; }
    public Instant getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Instant t) { this.expiresAt = t; this.updatedAt = Instant.now(); }
}
