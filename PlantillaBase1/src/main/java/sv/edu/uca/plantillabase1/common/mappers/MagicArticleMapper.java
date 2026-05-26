package sv.edu.uca.plantillabase1.common.mappers;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.MagicArticleResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticle;
import sv.edu.uca.plantillabase1.domain.entities.MagicProvider;

@Component
@RequiredArgsConstructor
public class MagicArticleMapper {

    private final MagicProviderMapper magicProviderMapper;

    public MagicArticle toEntity(CreateMagicArticleRequest request, MagicProvider provider) {
        return MagicArticle.builder()
                .name(request.getName().trim())
                .type(request.getType())
                .price(request.getPrice())
                .provider(provider)
                .build();
    }

    public MagicArticleResponse toDto(MagicArticle article) {
        return MagicArticleResponse.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(magicProviderMapper.toDto(article.getProvider()))
                .build();
    }

    public List<MagicArticleResponse> toDtoList(List<MagicArticle> articles) {
        return articles.stream()
                .map(this::toDto)
                .toList();
    }

    public void updateEntity(MagicArticle article, UpdateMagicArticleRequest request, MagicProvider provider) {
        if (request.getName() != null) {
            article.setName(request.getName().trim());
        }

        if (request.getType() != null) {
            article.setType(request.getType());
        }

        if (request.getPrice() != null) {
            article.setPrice(request.getPrice());
        }

        if (provider != null) {
            article.setProvider(provider);
        }
    }
}
