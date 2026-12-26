package DeliveryService.entity;

import jakarta.persistence.*;
import java.time.Instant;

import EventService.entity.Destination;
import enums.DeliveryStatus;

@Entity
@Table(name = "deliveries")
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String eventId;

    @Column(nullable = false, length = 100)
    private String eventType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destination_id")
    private Destination destination;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DeliveryStatus status = DeliveryStatus.PENDING;

    @Column(nullable = false)
    private int attemptCount;

    private Instant nextAttemptAt;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Delivery() { }

    public Delivery(String eventId, String eventType, Destination destination) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.destination = destination;
    }

    public void replay() {
        this.status = DeliveryStatus.PENDING;
        this.attemptCount = 0;
        this.nextAttemptAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getEventId() { return eventId; }
    public String getEventType() { return eventType; }
    public Destination getDestination() { return destination; }
    public DeliveryStatus getStatus() { return status; }
    public int getAttemptCount() { return attemptCount; }
    public Instant getNextAttemptAt() { return nextAttemptAt; }
    public Instant getCreatedAt() { return createdAt; }
}
