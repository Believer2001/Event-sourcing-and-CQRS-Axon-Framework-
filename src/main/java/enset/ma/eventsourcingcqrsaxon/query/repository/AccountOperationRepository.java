package enset.ma.eventsourcingcqrsaxon.query.repository;

import enset.ma.eventsourcingcqrsaxon.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {
List<AccountOperation> findByAccountId(String accountId);
AccountOperation save(AccountOperation accountOperation);
}
