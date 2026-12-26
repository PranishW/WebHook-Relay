package DeliveryService.dto;

public record DeliveryStatsResponse(long totalEvents, long successful,
                                    long failed, long pending) {
}
