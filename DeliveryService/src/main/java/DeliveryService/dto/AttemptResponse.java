package DeliveryService.dto;

import DeliveryService.entity.DeliveryAttempt;
import java.time.Instant;

public record AttemptResponse(Long id, Integer responseCode, String error,
                              Integer durationMs, Instant attemptedAt) {

    public static AttemptResponse from(DeliveryAttempt a) {
        return new AttemptResponse(a.getId(), a.getResponseCode(), a.getError(),
                a.getDurationMs(), a.getAttemptedAt());
    }
}
