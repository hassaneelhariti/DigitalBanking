package hassane.elhariti.ebankbackend.repository;

import hassane.elhariti.ebankbackend.entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, Long> {
}
