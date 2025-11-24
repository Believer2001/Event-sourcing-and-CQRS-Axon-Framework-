package enset.ma.eventsourcingcqrsaxon.commands.controllers;

import enset.ma.eventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import enset.ma.eventsourcingcqrsaxon.commands.dtos.AddNewAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;

    public AccountCommandController(final CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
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
}
