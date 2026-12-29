package SistemaRescateBackend.repository;

import SistemaRescateBackend.entity.Rescate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RescateRepository extends JpaRepository<Rescate, Long> {

}