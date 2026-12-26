package DeliveryService.entity;

import jakarta.persistence.*;
import java.time.Instant;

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

	@Column(nullable = false)
	private Long destinationId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private DeliveryStatus status = DeliveryStatus.PENDING;

	@Column(nullable = false)
	private int attemptCount = 0;

	private Instant nextAttemptAt;

	@Column(nullable = false, updatable = false)
	private Instant createdAt = Instant.now();

	@Column(nullable = false)
	private String ownerId;

	@Column(nullable = false, length = 500)
	private String url;

	protected Delivery() {
	}

	public Delivery(String eventId, String eventType, Long destinationId, String ownerId, String url) {
		this.eventId = eventId;
		this.eventType = eventType;
		this.destinationId = destinationId;
		this.ownerId = ownerId;
		this.url = url;
	}

	public void replay() {
		this.status = DeliveryStatus.PENDING;
		this.attemptCount = 0;
		this.nextAttemptAt = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public String getEventId() {
		return eventId;
	}

	public String getEventType() {
		return eventType;
	}

	public Long getDestinationId() {
		return destinationId;
	}

	public String getUrl() {
		return url;
	}

	public DeliveryStatus getStatus() {
		return status;
	}

	public int getAttemptCount() {
		return attemptCount;
	}

	public Instant getNextAttemptAt() {
		return nextAttemptAt;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}
