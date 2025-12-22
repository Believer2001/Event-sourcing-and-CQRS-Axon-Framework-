package enset.ma.eventsourcingcqrsaxon.commands.aggregates;

import enset.ma.eventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.commands.CreditAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.commands.DebitAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.commands.UpdateAccountCommand;
import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;
import enset.ma.eventsourcingcqrsaxon.events.*;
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

    // pour  commande pour faire debiter un compte

    @CommandHandler
    public  void Handler(DebitAccountCommand command) {
        log.info("==================debit   account {}", command.toString());
        if(!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("the  account is not activated");

        if(this.balance <command.getAmount())
            throw new IllegalArgumentException(" balance insufficient  ");
        if(command.getAmount() <= 0)
            throw new IllegalArgumentException("debit amount cannot be negative or zero");

        AggregateLifecycle.apply(new AccountDebitedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public  void On(AccountDebitedEvent event) {
        log.info("================== Account {} debited with amount {}", event.getAccountId(), event.getAmount());
        this.balance -= event.getAmount();
    }


    // pour faire la mise a jour du statu du compte
    @CommandHandler
    public  void Handler(UpdateAccountCommand command) {
        log.info("==================update account account status {}", command.toString());

        if(this.accountId==null)
            throw new IllegalArgumentException(" le compte n'exite pas  ");
        if(this.status==command.getStatus())
            throw new IllegalArgumentException(" le compte est deja dans ce status"+command.getStatus().toString());
        AggregateLifecycle.apply(new AccountUpdateStatusEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public  void On(AccountUpdateStatusEvent event) {
        log.info("================== Account {} status updated  to {}", event.getAccountId(), event.getStatus());
        this.status = event.getStatus();
    }



}
