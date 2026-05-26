package sv.edu.uca.plantillabase1.services.impl;

import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.edu.uca.plantillabase1.common.mappers.MagicArticleMapper;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticlePriceRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicArticleResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticle;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;
import sv.edu.uca.plantillabase1.domain.entities.MagicProvider;
import sv.edu.uca.plantillabase1.exceptions.BusinessRuleException;
import sv.edu.uca.plantillabase1.exceptions.ResourceNotFoundException;
import sv.edu.uca.plantillabase1.exceptions.UnprocessableBusinessRuleException;
import sv.edu.uca.plantillabase1.repositories.MagicArticleRepository;
import sv.edu.uca.plantillabase1.repositories.MagicProviderRepository;
import sv.edu.uca.plantillabase1.services.MagicArticleService;

@Service
@RequiredArgsConstructor
public class MagicArticleServiceImpl implements MagicArticleService {

    private static final String ARTICLE_NOT_FOUND = "Magic article not found";
    private static final String PROVIDER_NOT_FOUND = "Magic provider not found";
    private static final String ARTICLE_NAME_ALREADY_EXISTS = "Magic article name already exists";
    private static final String ARTICLE_NAME_CANNOT_BE_ONLY_NUMBERS = "Magic article name cannot contain only numbers";
    private static final String PROVIDER_TYPE_DOES_NOT_MATCH = "Magic provider can only provide articles of its own type";
    private static final String PROVIDER_IS_INACTIVE = "Magic provider is inactive";

    private final MagicArticleRepository magicArticleRepository;
    private final MagicProviderRepository magicProviderRepository;
    private final MagicArticleMapper magicArticleMapper;

    @Override
    @Transactional
    public MagicArticleResponse create(CreateMagicArticleRequest request) {
        validateName(request.getName());
        validateNameIsUnique(request.getName());

        MagicProvider provider = findProviderById(request.getProviderId());
        validateProviderCanSupplyArticle(provider, request.getType());

        MagicArticle article = magicArticleMapper.toEntity(request, provider);
        return magicArticleMapper.toDto(magicArticleRepository.save(article));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MagicArticleResponse> findAll(MagicArticleType category, Long providerId, BigDecimal maxPrice) {
        return magicArticleMapper.toDtoList(
                magicArticleRepository.findWithFilters(category, providerId, maxPrice)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public MagicArticleResponse findById(Long id) {
        return magicArticleMapper.toDto(findArticleById(id));
    }

    @Override
    @Transactional
    public MagicArticleResponse update(Long id, UpdateMagicArticleRequest request) {
        MagicArticle article = findArticleById(id);

        if (request.getName() != null && !request.getName().equalsIgnoreCase(article.getName())) {
            validateName(request.getName());
            validateNameIsUniqueForUpdate(request.getName(), id);
        }

        MagicProvider provider = request.getProviderId() != null
                ? findProviderById(request.getProviderId())
                : article.getProvider();

        MagicArticleType articleType = request.getType() != null ? request.getType() : article.getType();
        validateProviderCanSupplyArticle(provider, articleType);

        magicArticleMapper.updateEntity(article, request, provider);
        return magicArticleMapper.toDto(magicArticleRepository.save(article));
    }

    @Override
    @Transactional
    public MagicArticleResponse updatePrice(Long id, UpdateMagicArticlePriceRequest request) {
        MagicArticle article = findArticleById(id);
        article.setPrice(request.getPrice());

        return magicArticleMapper.toDto(magicArticleRepository.save(article));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MagicArticle article = findArticleById(id);
        magicArticleRepository.delete(article);
    }

    private MagicArticle findArticleById(Long id) {
        return magicArticleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ARTICLE_NOT_FOUND));
    }

    private MagicProvider findProviderById(Long id) {
        return magicProviderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PROVIDER_NOT_FOUND));
    }

    private void validateProviderCanSupplyArticle(MagicProvider provider, MagicArticleType articleType) {
        if (Boolean.FALSE.equals(provider.getActive())) {
            throw new UnprocessableBusinessRuleException(PROVIDER_IS_INACTIVE);
        }

        if (!provider.getType().equals(articleType)) {
            throw new UnprocessableBusinessRuleException(PROVIDER_TYPE_DOES_NOT_MATCH);
        }
    }

    private void validateName(String name) {
        if (name != null && name.trim().matches("\\d+")) {
            throw new BusinessRuleException(ARTICLE_NAME_CANNOT_BE_ONLY_NUMBERS);
        }
    }

    private void validateNameIsUnique(String name) {
        if (magicArticleRepository.existsByNameIgnoreCase(name.trim())) {
            throw new BusinessRuleException(ARTICLE_NAME_ALREADY_EXISTS);
        }
    }

    private void validateNameIsUniqueForUpdate(String name, Long id) {
        if (magicArticleRepository.existsByNameIgnoreCaseAndIdNot(name.trim(), id)) {
            throw new BusinessRuleException(ARTICLE_NAME_ALREADY_EXISTS);
        }
    }
}
