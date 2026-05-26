package sv.edu.uca.plantillabase1.services.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.edu.uca.plantillabase1.common.mappers.MagicProviderMapper;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicProviderResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;
import sv.edu.uca.plantillabase1.domain.entities.MagicProvider;
import sv.edu.uca.plantillabase1.exceptions.BusinessRuleException;
import sv.edu.uca.plantillabase1.exceptions.ResourceNotFoundException;
import sv.edu.uca.plantillabase1.repositories.MagicArticleRepository;
import sv.edu.uca.plantillabase1.repositories.MagicProviderRepository;
import sv.edu.uca.plantillabase1.services.MagicProviderService;

@Service
@RequiredArgsConstructor
public class MagicProviderServiceImpl implements MagicProviderService {

    private static final String PROVIDER_NOT_FOUND = "Magic provider not found";
    private static final String PROVIDER_NAME_ALREADY_EXISTS = "Magic provider name already exists";
    private static final String PROVIDER_NAME_CANNOT_BE_ONLY_NUMBERS = "Magic provider name cannot contain only numbers";
    private static final String PROVIDER_WITH_ARTICLES_CANNOT_BE_DELETED = "Magic provider with articles cannot be deleted";

    private final MagicProviderRepository magicProviderRepository;
    private final MagicArticleRepository magicArticleRepository;
    private final MagicProviderMapper magicProviderMapper;

    @Override
    @Transactional
    public MagicProviderResponse create(CreateMagicProviderRequest request) {
        validateName(request.getName());
        validateNameIsUnique(request.getName());

        MagicProvider provider = magicProviderMapper.toEntity(request);
        return magicProviderMapper.toDto(magicProviderRepository.save(provider));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MagicProviderResponse> findAll(String name, MagicArticleType type) {
        List<MagicProvider> providers = findWithSimpleFilters(name, type);

        return magicProviderMapper.toDtoList(providers);
    }

    @Override
    @Transactional(readOnly = true)
    public MagicProviderResponse findById(Long id) {
        return magicProviderMapper.toDto(findProviderById(id));
    }

    @Override
    @Transactional
    public MagicProviderResponse update(Long id, UpdateMagicProviderRequest request) {
        MagicProvider provider = findProviderById(id);

        if (request.getName() != null && !request.getName().equalsIgnoreCase(provider.getName())) {
            validateName(request.getName());
            validateNameIsUniqueForUpdate(request.getName(), id);
        }

        magicProviderMapper.updateEntity(provider, request);
        return magicProviderMapper.toDto(magicProviderRepository.save(provider));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MagicProvider provider = findProviderById(id);

        if (magicArticleRepository.existsByProviderId(provider.getId())) {
            throw new BusinessRuleException(PROVIDER_WITH_ARTICLES_CANNOT_BE_DELETED);
        }

        magicProviderRepository.delete(provider);
    }

    private MagicProvider findProviderById(Long id) {
        return magicProviderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PROVIDER_NOT_FOUND));
    }

    private List<MagicProvider> findWithSimpleFilters(String name, MagicArticleType type) {
        boolean hasName = name != null && !name.isBlank();

        if (hasName && type != null) {
            return magicProviderRepository.findByNameContainingIgnoreCaseAndType(name.trim(), type);
        }

        if (hasName) {
            return magicProviderRepository.findByNameContainingIgnoreCase(name.trim());
        }

        if (type != null) {
            return magicProviderRepository.findByType(type);
        }

        return magicProviderRepository.findAll();
    }

    private void validateName(String name) {
        if (name != null && name.trim().matches("\\d+")) {
            throw new BusinessRuleException(PROVIDER_NAME_CANNOT_BE_ONLY_NUMBERS);
        }
    }

    private void validateNameIsUnique(String name) {
        if (magicProviderRepository.existsByNameIgnoreCase(name.trim())) {
            throw new BusinessRuleException(PROVIDER_NAME_ALREADY_EXISTS);
        }
    }

    private void validateNameIsUniqueForUpdate(String name, Long id) {
        if (magicProviderRepository.existsByNameIgnoreCaseAndIdNot(name.trim(), id)) {
            throw new BusinessRuleException(PROVIDER_NAME_ALREADY_EXISTS);
        }
    }
}
