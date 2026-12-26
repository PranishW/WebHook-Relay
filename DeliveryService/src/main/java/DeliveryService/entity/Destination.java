package DeliveryService.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "destinations", uniqueConstraints =
        @UniqueConstraint(columnNames = {"owner_id", "url", "event_type"}))
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_id", nullable = false)
    private String ownerId;

    @Column(nullable = false, length = 500)
    private String url;

    @Column(name = "event_type", nullable = false, length = 100)
    private String eventType;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Destination() { }

    public Destination(String ownerId, String url, String eventType) {
        this.ownerId = ownerId;
        this.url = url;
        this.eventType = eventType;
    }

    public Long getId() { return id; }
    public String getUrl() { return url; }
    public String getEventType() { return eventType; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }

    public void update(String url, String eventType, boolean active) {
        this.url = url;
        this.eventType = eventType;
        this.active = active;
    }
}
