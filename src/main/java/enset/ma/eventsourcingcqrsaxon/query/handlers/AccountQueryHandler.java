package enset.ma.eventsourcingcqrsaxon.query.handlers;

import enset.ma.eventsourcingcqrsaxon.query.dtos.AccountStatementDTO;
import enset.ma.eventsourcingcqrsaxon.query.entities.Account;
import enset.ma.eventsourcingcqrsaxon.query.entities.AccountOperation;
import enset.ma.eventsourcingcqrsaxon.query.queries.GetAccountStatementQuery;
import enset.ma.eventsourcingcqrsaxon.query.queries.GetAllAccountQuery;
import enset.ma.eventsourcingcqrsaxon.query.queries.WatchEventQuery;
import enset.ma.eventsourcingcqrsaxon.query.repository.AccountOperationRepository;
import enset.ma.eventsourcingcqrsaxon.query.repository.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j

@Component
public class AccountQueryHandler {

    private  final AccountRepository accountRepository;
    private final AccountOperationRepository accountOperationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, AccountOperationRepository accountOperationRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.accountRepository = accountRepository;
        this.accountOperationRepository = accountOperationRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccountQuery query) {
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementDTO on(GetAccountStatementQuery query) {
        Account account = accountRepository.findById(query.getAccountId()).orElseThrow(()-> new RuntimeException("Account not found"));
        List<AccountOperation> operations = accountOperationRepository.findByAccountId(query.getAccountId());
        return new  AccountStatementDTO(account, operations);

    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query) {
        log.info("Received WatchEventQuery: {}", query);
        return  AccountOperation.builder().build();
    }
}
