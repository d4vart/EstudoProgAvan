package arthur.securityspring.arthurspring.repository;

import arthur.securityspring.arthurspring.model.FilmeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmeRepository extends JpaRepository<FilmeModel, Long> {
}
