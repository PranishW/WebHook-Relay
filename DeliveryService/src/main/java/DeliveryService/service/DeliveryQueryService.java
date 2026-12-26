package DeliveryService.service;

import DeliveryService.dto.DeliveryResponse;
import DeliveryService.dto.DeliveryStatsResponse;
import DeliveryService.entity.DeliveryStatus;
import DeliveryService.repository.DeliveryRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DeliveryQueryService {

    private final DeliveryRepository repository;

    public DeliveryQueryService(DeliveryRepository repository) {
        this.repository = repository;
    }

    public List<DeliveryResponse> recent(String ownerId, int limit) {
        int size = Math.max(1, Math.min(limit, 100));
        return repository
                .findByDestinationOwnerIdOrderByCreatedAtDesc(ownerId, PageRequest.of(0, size))
                .stream()
                .map(DeliveryResponse::from)
                .toList();
    }

    public DeliveryStatsResponse stats(String ownerId) {
        return new DeliveryStatsResponse(
                repository.countEvents(ownerId),
                count(ownerId, DeliveryStatus.DELIVERED),
                count(ownerId, DeliveryStatus.FAILED),
                count(ownerId, DeliveryStatus.PENDING) + count(ownerId, DeliveryStatus.RETRYING));
    }

    private long count(String ownerId, DeliveryStatus status) {
        return repository.countByDestinationOwnerIdAndStatus(ownerId, status);
    }
}
