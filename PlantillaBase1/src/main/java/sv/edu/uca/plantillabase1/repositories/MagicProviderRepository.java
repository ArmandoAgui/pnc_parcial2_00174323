package sv.edu.uca.plantillabase1.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;
import sv.edu.uca.plantillabase1.domain.entities.MagicProvider;

public interface MagicProviderRepository extends JpaRepository<MagicProvider, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    List<MagicProvider> findByType(MagicArticleType type);

    List<MagicProvider> findByNameContainingIgnoreCase(String name);

    List<MagicProvider> findByNameContainingIgnoreCaseAndType(String name, MagicArticleType type);
}
