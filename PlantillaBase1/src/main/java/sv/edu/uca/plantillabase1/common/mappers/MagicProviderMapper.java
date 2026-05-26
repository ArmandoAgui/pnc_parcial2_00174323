package sv.edu.uca.plantillabase1.common.mappers;

import java.util.List;
import org.springframework.stereotype.Component;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicProviderResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicProvider;

@Component
public class MagicProviderMapper {

    public MagicProvider toEntity(CreateMagicProviderRequest request) {
        return MagicProvider.builder()
                .name(request.getName().trim())
                .type(request.getType())
                .active(request.getActive())
                .build();
    }

    public MagicProviderResponse toDto(MagicProvider provider) {
        return MagicProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .active(provider.getActive())
                .build();
    }

    public List<MagicProviderResponse> toDtoList(List<MagicProvider> providers) {
        return providers.stream()
                .map(this::toDto)
                .toList();
    }

    public void updateEntity(MagicProvider provider, UpdateMagicProviderRequest request) {
        if (request.getName() != null) {
            provider.setName(request.getName().trim());
        }

        if (request.getType() != null) {
            provider.setType(request.getType());
        }

        if (request.getActive() != null) {
            provider.setActive(request.getActive());
        }
    }
}
