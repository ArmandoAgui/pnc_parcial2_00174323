package sv.edu.uca.plantillabase1.services;

import java.util.List;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicProviderResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;

public interface MagicProviderService {

    MagicProviderResponse create(CreateMagicProviderRequest request);

    List<MagicProviderResponse> findAll(String name, MagicArticleType type);

    MagicProviderResponse findById(Long id);

    MagicProviderResponse update(Long id, UpdateMagicProviderRequest request);

    void delete(Long id);
}
