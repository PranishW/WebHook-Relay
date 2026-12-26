package DeliveryService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import DeliveryService.dto.DestinationRequest;
import DeliveryService.dto.DestinationResponse;
import DeliveryService.dto.DestinationUpdateRequest;
import DeliveryService.service.DestinationService;
import jakarta.validation.Valid;

import java.net.URI;
import java.security.Principal;
import java.util.List;


@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationService service;

    public DestinationController(DestinationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DestinationResponse> register(
            @Valid @RequestBody DestinationRequest request, Principal principal) {
        DestinationResponse response = service.register(principal.getName(), request);
        return ResponseEntity
                .created(URI.create("/api/destinations/" + response.id()))
                .body(response);
    }

    @GetMapping
    public List<DestinationResponse> list(Principal principal) {
        return service.list(principal.getName());
    }

    @PutMapping("/{id}")
    public DestinationResponse update(@PathVariable("id") Long id,
            @Valid @RequestBody DestinationUpdateRequest request, Principal principal) {
        return service.update(principal.getName(), id, request);
    }
}
