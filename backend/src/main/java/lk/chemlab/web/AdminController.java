package lk.chemlab.web;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.UUID;
import lk.chemlab.config.AppProperties;
import lk.chemlab.domain.Feedback;
import lk.chemlab.service.FeedbackService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/**
 * Weekly review of suggestions. Protected by the admin token (X-Admin-Token).
 * The weekly review pulls the digest, decides on each suggestion, and records the decision here.
 */
@RestController
@RequestMapping("/api/admin/feedback")
public class AdminController {
    public record ReviewIn(Feedback.Status status, Feedback.Target target, String note) {}
    public record FeedbackOut(UUID id, Feedback.Kind kind, String labId, String title, String details, String contact, String appVersion,
                              Feedback.Status status, Feedback.Target target, String reviewNote) {
        static FeedbackOut of(Feedback f) {
            return new FeedbackOut(f.getId(), f.getKind(), f.getLabId(), f.getTitle(), f.getDetails(), f.getContact(), f.getAppVersion(), f.getStatus(), f.getTarget(), f.getReviewNote());
        }
    }

    private final FeedbackService feedback;
    private final AppProperties props;

    public AdminController(FeedbackService feedback, AppProperties props) { this.feedback = feedback; this.props = props; }

    private void check(String token) {
        String expected = props.adminToken();
        if (expected == null || expected.length() < 24 || token == null
                || !MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), token.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping
    public List<FeedbackOut> list(@RequestHeader(value = "X-Admin-Token", required = false) String token,
                                  @RequestParam(defaultValue = "NEW") Feedback.Status status) {
        check(token);
        return feedback.byStatus(status).stream().map(FeedbackOut::of).toList();
    }

    @GetMapping(path = "/digest", produces = MediaType.TEXT_MARKDOWN_VALUE)
    public String digest(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        check(token);
        return feedback.weeklyDigest();
    }

    @PatchMapping("/{id}")
    public FeedbackOut review(@RequestHeader(value = "X-Admin-Token", required = false) String token, @PathVariable UUID id, @RequestBody ReviewIn in) {
        check(token);
        return FeedbackOut.of(feedback.review(id, in.status(), in.target() == null ? Feedback.Target.UNDECIDED : in.target(), in.note()));
    }
}
