package enset.ma.eventsourcingcqrsaxon.query.handlers;

import enset.ma.eventsourcingcqrsaxon.enums.TypeOperation;
import enset.ma.eventsourcingcqrsaxon.events.*;
import enset.ma.eventsourcingcqrsaxon.query.entities.Account;
import enset.ma.eventsourcingcqrsaxon.query.entities.AccountOperation;
import enset.ma.eventsourcingcqrsaxon.query.queries.WatchEventQuery;
import enset.ma.eventsourcingcqrsaxon.query.repository.AccountOperationRepository;
import enset.ma.eventsourcingcqrsaxon.query.repository.AccountRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class AccountEventHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository accountOperationRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    @EventHandler
    public  void on (AccountCreatedEvent event, EventMessage enventMessage) {
        log.info("*******************************");
        log.info("AccountCreatedEvent received");
        log.info("*******************************");
        Account account =Account.builder()
                .id(event.getAccountId())
                .balance(event.getInitialBalance())
                .currency(event.getCurrency())
                .status(event.getStatus())
                .creationDate(enventMessage.getTimestamp())

                .build();
        accountRepository.save(account);
    }

//activation
    @EventHandler
    public  void on (AccountActivactedEvent event, EventMessage enventMessage) {
        log.info("*******************************");
        log.info("AccountActivatedEvent received");
        log.info("*******************************");

        Account account =accountRepository.findById(event.getAccountId()).orElseThrow(()->new RuntimeException("Account not found"));
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }


    //mise a jour du status
    @EventHandler
    public  void on (AccountUpdateStatusEvent event, EventMessage enventMessage) {
        log.info("*******************************");
        log.info("AccountUpdateEvent received");
        log.info("*******************************");

        Account account =accountRepository.findById(event.getAccountId()).orElseThrow(()->new RuntimeException("Account not found"));
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }


    //   debit de compte

    @EventHandler
    public  void on (AccountDebitedEvent event, EventMessage enventMessage) {
        log.info("*******************************");
        log.info("AccountDebitedEvent received");
        log.info("*******************************");
        Account account = accountRepository.findById(event.getAccountId()).orElseThrow(() -> new RuntimeException("Account not found"));

        AccountOperation accountOperation = AccountOperation.builder()

                .amountOperation(event.getAmount())
                .currency(event.getCurrency())
                .typeOperation(TypeOperation.DEBIT)
                .dateOperation(enventMessage.getTimestamp())
                .account(account)
                .build();
        accountOperationRepository.save(accountOperation);
        account.setBalance(account.getBalance() - event.getAmount());
        accountRepository.save(account);
        log.info("==================== emitting  operation ====================");
        queryUpdateEmitter.emit(WatchEventQuery.class,
                e -> true, accountOperation);
    }

        //   crediter  un  compte

    @EventHandler
    public  void on (AccountCreditedEvent event, EventMessage enventMessage) {
        log.info("*******************************");
        log.info("AccountCreditedEvent received");
        log.info("*******************************");
        Account account =accountRepository.findById(event.getAccountId()).orElseThrow(()->new RuntimeException("Account not found"));

        AccountOperation accountOperation = AccountOperation.builder()

                .amountOperation(event.getAmount())
                .currency(event.getCurrency())
                .typeOperation(TypeOperation.CREDIT)
                .dateOperation(enventMessage.getTimestamp())
                .account(account)
                .build();
        accountOperationRepository.save(accountOperation);
        account.setBalance(account.getBalance() + event.getAmount());
        accountRepository.save(account);
        log.info("==================== emitting  operation ====================");
        queryUpdateEmitter.emit(WatchEventQuery.class,
                e->true,accountOperation);

    }
}


