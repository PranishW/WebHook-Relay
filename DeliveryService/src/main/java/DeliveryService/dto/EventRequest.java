package DeliveryService.dto;

import jakarta.validation.constraints.*;
import java.util.Map;

public record EventRequest(
        @NotBlank @Size(max = 100)
        @Pattern(regexp = "[a-z_]+(\\.[a-z_]+)+", message = "use a format like order.shipped")
        String eventType,
        @NotEmpty Map<String, Object> data) {
}
