package hassane.elhariti.ebankbackend.repository;


import hassane.elhariti.ebankbackend.entities.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<Operation, Long> {
    Page<Operation> findOperationsByBankAccountId(long bankAccountId, Pageable pageable);
    Page<Operation> findByBankAccountIdOrderByOperationDateDesc(long accountId, Pageable pageable);
}
