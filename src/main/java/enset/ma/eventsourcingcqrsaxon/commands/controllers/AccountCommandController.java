package enset.ma.eventsourcingcqrsaxon.commands.controllers;

import enset.ma.eventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.commands.CreditAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.dtos.AddNewAccountRequestDTO;
import enset.ma.eventsourcingcqrsaxon.commands.dtos.CreditAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;
    private  final EventStore eventStore;
    public AccountCommandController(final CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO dto) {
        // Création de la commande
        AddAccountCommand command = new AddAccountCommand(
                UUID.randomUUID().toString(),
                dto.initialBalance(),
                dto.currency()
        );

        // Envoi de la commande via le CommandGateway
        CompletableFuture<String> future = commandGateway.send(command);
        return  future;
    }

    // pour crediter un compte


    @PostMapping("/credit")
    public CompletableFuture<String> CreditAccount(@RequestBody CreditAccountRequestDTO dto) {
        // Création de la commande
        CreditAccountCommand command = new CreditAccountCommand(

                dto.accountId(),
                dto.amount(),
                dto.currency()
        );

        // Envoi de la commande via le CommandGateway
        CompletableFuture<String> future = commandGateway.send(command);
        return  future;
    }


    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception e){
        return e.getMessage();

    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId)
    {
        return eventStore.readEvents(accountId).asStream();
    }
}
