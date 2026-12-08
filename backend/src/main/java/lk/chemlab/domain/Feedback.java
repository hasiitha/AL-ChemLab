package lk.chemlab.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/** A suggestion sent from the app's "Suggest a change" page. */
@Entity
public class Feedback {
    public enum Kind { BUG, IMPROVEMENT, CONTENT, NEW_LAB }
    /** NEW until the weekly review; then PLANNED, DONE or DECLINED with a note. */
    public enum Status { NEW, PLANNED, DONE, DECLINED, DUPLICATE }
    /** Where the change lands if it is taken on. */
    public enum Target { UNDECIDED, CLIENT, SERVER, CONTENT, BOTH }

    @Id
    private UUID id = UUID.randomUUID();
    @ManyToOne
    private AppUser user;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Kind kind;
    @Column(length = 8)
    private String labId;
    @Column(nullable = false, length = 120)
    private String title;
    @Column(nullable = false, length = 4000)
    private String details;
    @Column(length = 200)
    private String contact;
    @Column(length = 20)
    private String appVersion;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status = Status.NEW;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Target target = Target.UNDECIDED;
    @Column(length = 2000)
    private String reviewNote;
    @Column(nullable = false)
    private Instant createdAt = Instant.now();
    private Instant reviewedAt;

    protected Feedback() {}
    public Feedback(AppUser user, Kind kind, String labId, String title, String details, String contact, String appVersion) {
        this.user = user; this.kind = kind; this.labId = labId; this.title = title; this.details = details; this.contact = contact; this.appVersion = appVersion;
    }

    public void review(Status status, Target target, String note) {
        this.status = status; this.target = target; this.reviewNote = note; this.reviewedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public Kind getKind() { return kind; }
    public String getLabId() { return labId; }
    public String getTitle() { return title; }
    public String getDetails() { return details; }
    public String getContact() { return contact; }
    public String getAppVersion() { return appVersion; }
    public Status getStatus() { return status; }
    public Target getTarget() { return target; }
    public String getReviewNote() { return reviewNote; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getReviewedAt() { return reviewedAt; }
}
