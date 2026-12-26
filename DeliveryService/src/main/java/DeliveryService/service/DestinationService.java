package DeliveryService.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import DeliveryService.dto.DestinationRequest;
import DeliveryService.dto.DestinationResponse;
import DeliveryService.dto.DestinationUpdateRequest;
import DeliveryService.entity.Destination;
import DeliveryService.repository.DestinationRepository;

import java.net.URI;
import java.util.List;

@Service
public class DestinationService {

    private final DestinationRepository repository;

    public DestinationService(DestinationRepository repository) {
        this.repository = repository;
    }

    public DestinationResponse register(String ownerId, DestinationRequest request) {
        validateUrl(request.url());
        if (repository.existsByOwnerIdAndUrlAndEventType(
                ownerId, request.url(), request.eventType())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Destination already registered");
        }
        Destination saved = repository.save(
                new Destination(ownerId, request.url(), request.eventType()));
        return DestinationResponse.from(saved);
    }

    public List<DestinationResponse> list(String ownerId) {
        return repository.findByOwnerIdOrderByIdDesc(ownerId).stream()
                .map(DestinationResponse::from)
                .toList();
    }

    public DestinationResponse update(String ownerId, Long id, DestinationUpdateRequest request) {
        Destination destination = repository.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Destination not found"));
        validateUrl(request.url());
        if (repository.existsByOwnerIdAndUrlAndEventTypeAndIdNot(
                ownerId, request.url(), request.eventType(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Destination already registered");
        }
        destination.update(request.url(), request.eventType(), request.active());
        return DestinationResponse.from(repository.save(destination));
    }

    private void validateUrl(String url) {
        try {
            URI uri = URI.create(url);
            if ("https".equalsIgnoreCase(uri.getScheme()) && uri.getHost() != null) {
                return;
            }
        } catch (IllegalArgumentException ignored) {
            // handled below
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A valid https URL is required");
    }
}
