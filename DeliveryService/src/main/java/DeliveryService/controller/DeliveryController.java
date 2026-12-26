package DeliveryService.controller;

import DeliveryService.dto.DeliveryResponse;
import DeliveryService.dto.DeliveryStatsResponse;
import DeliveryService.service.DeliveryQueryService;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryQueryService service;

    public DeliveryController(DeliveryQueryService service) {
        this.service = service;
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
}
