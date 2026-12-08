package lk.chemlab.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * A student. Until sign-in is added, each install is identified by an anonymous device id.
 * When accounts arrive, several device ids will map to one user.
 */
@Entity
@Table(name = "app_user")
public class AppUser {
    @Id
    private UUID id = UUID.randomUUID();
    @Column(nullable = false, unique = true, length = 64)
    private String deviceId;
    private String email;
    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected AppUser() {}
    public AppUser(String deviceId) { this.deviceId = deviceId; }

    public UUID getId() { return id; }
    public String getDeviceId() { return deviceId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Instant getCreatedAt() { return createdAt; }
}
