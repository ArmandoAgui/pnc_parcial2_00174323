package sv.edu.uca.plantillabase1.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateMagicArticleRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "type is required")
    private MagicArticleType type;

    @NotNull(message = "price is required")
    @Positive(message = "price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "providerId is required")
    private Long providerId;
}
