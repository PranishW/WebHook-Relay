package EventService.service;

import EventService.dto.*;
import EventService.entity.*;
import EventService.repository.*;
import dto.PageResponse;
import enums.DeliveryStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

@Service
public class EventService {

    private final EventRepository events;
    private final DestinationRepository destinations;
    private final DeliveryRepository deliveries;

    public EventService(EventRepository events, DestinationRepository destinations,
                        DeliveryRepository deliveries) {
        this.events = events;
        this.destinations = destinations;
        this.deliveries = deliveries;
    }

    @Transactional
    public EventSummaryResponse publish(String ownerId, EventRequest request, String key) {
        if (key != null) {
            var existing = events.findByOwnerIdAndIdempotencyKey(ownerId, key);
            if (existing.isPresent()) {
                return EventSummaryResponse.from(existing.get());
            }
        }
        Event event = events.save(
                new Event(ownerId, request.eventType(), request.data(), key));
        destinations.findByOwnerIdAndEventTypeAndActiveTrue(ownerId, request.eventType())
                .forEach(d -> deliveries.save(
                        new Delivery(event.getId(), event.getEventType(), d)));
        return EventSummaryResponse.from(event);
    }

    @Transactional(readOnly = true)
    public PageResponse<EventSummaryResponse> search(String ownerId, String eventType,
            DeliveryStatus status, Instant from, Instant to, int page, int size) {
        var pageable = PageRequest.of(Math.max(page, 0), Math.max(1, Math.min(size, 100)));
        Page<Event> result = events.search(ownerId, eventType, status, from, to, pageable);
        return new PageResponse<>(
                result.getContent().stream().map(EventSummaryResponse::from).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements());
    }

    @Transactional(readOnly = true)
    public EventDetailResponse get(String ownerId, String id) {
        return events.findByIdAndOwnerId(id, ownerId)
                .map(EventDetailResponse::from)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Event not found"));
    }
}
