package DeliveryService.controller;

import DeliveryService.dto.*;
import DeliveryService.entity.DeliveryStatus;
import DeliveryService.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.Instant;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EventSummaryResponse> publish(
            @Valid @RequestBody EventRequest request,
            @RequestHeader(name = "Idempotency-Key", required = false) String key,
            Principal principal) {
        return ResponseEntity.accepted()
                .body(service.publish(principal.getName(), request, key));
    }

    @GetMapping
    public PageResponse<EventSummaryResponse> search(
            @RequestParam(name = "eventType", required = false) String eventType,
            @RequestParam(name = "status", required = false) DeliveryStatus status,
            @RequestParam(name = "from", required = false) Instant from,
            @RequestParam(name = "to", required = false) Instant to,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            Principal principal) {
        return service.search(principal.getName(), eventType, status, from, to, page, size);
    }

    @GetMapping("/{id}")
    public EventDetailResponse get(@PathVariable("id") String id, Principal principal) {
        return service.get(principal.getName(), id);
    }
}
