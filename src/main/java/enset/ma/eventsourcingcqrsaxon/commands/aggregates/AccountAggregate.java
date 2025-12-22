package enset.ma.eventsourcingcqrsaxon.commands.aggregates;

import enset.ma.eventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.commands.CreditAccountCommand;
import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;
import enset.ma.eventsourcingcqrsaxon.events.AccountActivactedEvent;
import enset.ma.eventsourcingcqrsaxon.events.AccountCreatedEvent;
import enset.ma.eventsourcingcqrsaxon.events.AccountCreditedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;

    // Default constructor required by Axon
    public AccountAggregate() {}
    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        log.info("==================Adding account {}", command);
        if(command.getInitialBalance() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
         //  dans un command handleron peut crrer une liste d 'evement :
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));

        // on creer donun evement pour activer le compte.

        AggregateLifecycle.apply(new AccountActivactedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        ));
    }

    // fonction d'evolution pour la creation
    @EventSourcingHandler
    public void On(AccountCreatedEvent event) {
        log.info("==================== Account {} created", event.getAccountId());
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }
     // fonction d'evolution pour activation
    @EventSourcingHandler
    public void On(AccountActivactedEvent event) {
        log.info("==================== Account {} activated", event.getAccountId());
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }


    // commande handler et event handler pour le credit
    @CommandHandler
    public  void Handler(CreditAccountCommand command) {
        log.info("==================crediting  account {}", command.toString());
        if(!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("the  account is not activated");

        if(command.getAmount() <= 0)
            throw new IllegalArgumentException("Initial balance cannot be negative or zero");


        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public  void On(AccountCreditedEvent event) {
        log.info("================== Account {} credited with amount {}", event.getAccountId(), event.getAmount());
        this.balance += event.getAmount();
    }

}
