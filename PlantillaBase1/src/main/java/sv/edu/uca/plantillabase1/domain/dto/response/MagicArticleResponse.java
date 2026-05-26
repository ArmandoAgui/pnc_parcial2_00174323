package sv.edu.uca.plantillabase1.domain.dto.response;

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
public class MagicArticleResponse {

    private Long id;

    private String name;

    private MagicArticleType type;

    private BigDecimal price;

    private MagicProviderResponse provider;
}
