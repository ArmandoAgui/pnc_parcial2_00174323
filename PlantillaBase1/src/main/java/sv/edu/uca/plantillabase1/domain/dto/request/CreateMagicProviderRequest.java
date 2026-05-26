package sv.edu.uca.plantillabase1.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateMagicProviderRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "type is required")
    private MagicArticleType type;

    @NotNull(message = "active is required")
    private Boolean active;
}
