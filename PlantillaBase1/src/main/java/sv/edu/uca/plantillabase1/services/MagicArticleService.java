package sv.edu.uca.plantillabase1.services;

import java.math.BigDecimal;
import java.util.List;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticlePriceRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicArticleResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;

public interface MagicArticleService {

    MagicArticleResponse create(CreateMagicArticleRequest request);

    List<MagicArticleResponse> findAll(MagicArticleType category, Long providerId, BigDecimal maxPrice);

    MagicArticleResponse findById(Long id);

    MagicArticleResponse update(Long id, UpdateMagicArticleRequest request);

    MagicArticleResponse updatePrice(Long id, UpdateMagicArticlePriceRequest request);

    void delete(Long id);
}
