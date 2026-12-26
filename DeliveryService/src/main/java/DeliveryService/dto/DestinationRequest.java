package DeliveryService.dto;


import jakarta.validation.constraints.*;

public record DestinationRequest(
        @NotBlank @Size(max = 500) String url,
        @NotBlank @Size(max = 100)
        @Pattern(regexp = "[a-z_]+(\\.[a-z_]+)+", message = "use a format like order.shipped")
        String eventType) {
}
