package lk.chemlab.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/** One finished attempt at a lab: mode, calculation score and the technique mistakes made. */
@Entity
public class LabResult {
    @Id
    private UUID id = UUID.randomUUID();
    @ManyToOne(optional = false)
    private AppUser user;
    @Column(nullable = false, length = 8)
    private String labId;
    @Column(nullable = false, length = 10)
    private String mode;
    private int calcScore;
    private int calcOutOf;
    private int mistakeCount;
    /** Mistake keys and readings as JSON, kept for reports and for spotting common errors. */
    @Lob
    private String detailJson;
    private Instant finishedAt;
    @Column(nullable = false)
    private Instant receivedAt = Instant.now();

    protected LabResult() {}
    public LabResult(AppUser user, String labId, String mode, int calcScore, int calcOutOf, int mistakeCount, String detailJson, Instant finishedAt) {
        this.user = user; this.labId = labId; this.mode = mode; this.calcScore = calcScore; this.calcOutOf = calcOutOf;
        this.mistakeCount = mistakeCount; this.detailJson = detailJson; this.finishedAt = finishedAt;
    }
    public UUID getId() { return id; }
    public String getLabId() { return labId; }
    public int getCalcScore() { return calcScore; }
    public int getMistakeCount() { return mistakeCount; }
}
