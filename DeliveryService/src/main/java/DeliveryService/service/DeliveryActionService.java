package DeliveryService.service;

import DeliveryService.dto.AttemptResponse;
import DeliveryService.dto.DeliveryResponse;
import DeliveryService.entity.Delivery;
import DeliveryService.entity.DeliveryStatus;
import DeliveryService.repository.DeliveryAttemptRepository;
import DeliveryService.repository.DeliveryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DeliveryActionService {

    private final DeliveryRepository deliveries;
    private final DeliveryAttemptRepository attempts;

    public DeliveryActionService(DeliveryRepository deliveries,
                                 DeliveryAttemptRepository attempts) {
        this.deliveries = deliveries;
        this.attempts = attempts;
    }

    @Transactional(readOnly = true)
    public List<AttemptResponse> attempts(String ownerId, Long id) {
        find(ownerId, id);
        return attempts.findByDeliveryIdOrderByAttemptedAtAsc(id).stream()
                .map(AttemptResponse::from)
                .toList();
    }

    @Transactional
    public DeliveryResponse replay(String ownerId, Long id) {
        Delivery delivery = find(ownerId, id);
        if (delivery.getStatus() != DeliveryStatus.FAILED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Only failed deliveries can be replayed");
        }
        if (!delivery.getDestination().isActive()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Destination is disabled");
        }
        delivery.replay();
        return DeliveryResponse.from(delivery);
    }

    private Delivery find(String ownerId, Long id) {
        return deliveries.findByIdAndDestinationOwnerId(id, ownerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Delivery not found"));
    }
}
