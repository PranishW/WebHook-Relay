package DeliveryService.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "delivery_attempts")
public class DeliveryAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "delivery_id", nullable = false)
    private Long deliveryId;

    private Integer responseCode;

    @Column(length = 1000)
    private String error;

    private Integer durationMs;

    @Column(nullable = false, updatable = false)
    private Instant attemptedAt = Instant.now();

    public Long getId() { return id; }
    public Integer getResponseCode() { return responseCode; }
    public String getError() { return error; }
    public Integer getDurationMs() { return durationMs; }
    public Instant getAttemptedAt() { return attemptedAt; }
}
