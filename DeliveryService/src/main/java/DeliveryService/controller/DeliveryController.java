package DeliveryService.controller;

import DeliveryService.dto.AttemptResponse;
import DeliveryService.dto.DeliveryResponse;
import DeliveryService.dto.DeliveryStatsResponse;
import DeliveryService.service.DeliveryActionService;
import DeliveryService.service.DeliveryQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryQueryService service;

    private final DeliveryActionService actions;

    public DeliveryController(DeliveryQueryService service, DeliveryActionService actions) {
        this.service = service;
        this.actions = actions;
    }

    @GetMapping
    public List<DeliveryResponse> recent(
            @RequestParam(name = "limit", defaultValue = "20") int limit, Principal principal) {
        return service.recent(principal.getName(), limit);
    }

    @GetMapping("/stats")
    public DeliveryStatsResponse stats(Principal principal) {
        return service.stats(principal.getName());
    }

    @GetMapping("/{id}/attempts")
    public List<AttemptResponse> attempts(@PathVariable("id") Long id, Principal principal) {
        return actions.attempts(principal.getName(), id);
    }

    @PostMapping("/{id}/replay")
    public ResponseEntity<DeliveryResponse> replay(@PathVariable("id") Long id,
                                                   Principal principal) {
        return ResponseEntity.accepted().body(actions.replay(principal.getName(), id));
    }
}
