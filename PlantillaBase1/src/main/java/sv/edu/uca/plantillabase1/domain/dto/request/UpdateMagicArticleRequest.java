package sv.edu.uca.plantillabase1.domain.dto.request;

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
public class UpdateMagicArticleRequest {

    private String name;

    private MagicArticleType type;

    @Positive(message = "price must be greater than zero")
    private BigDecimal price;

    private Long providerId;
}
