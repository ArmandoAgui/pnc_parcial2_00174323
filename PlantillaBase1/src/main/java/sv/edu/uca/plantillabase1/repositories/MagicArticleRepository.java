package sv.edu.uca.plantillabase1.repositories;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticle;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;

public interface MagicArticleRepository extends JpaRepository<MagicArticle, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    boolean existsByProviderId(Long providerId);

    @Query("""
            select article
            from MagicArticle article
            where (:category is null or article.type = :category)
              and (:providerId is null or article.provider.id = :providerId)
              and (:maxPrice is null or article.price <= :maxPrice)
            """)
    List<MagicArticle> findWithFilters(
            MagicArticleType category,
            Long providerId,
            BigDecimal maxPrice
    );
}
