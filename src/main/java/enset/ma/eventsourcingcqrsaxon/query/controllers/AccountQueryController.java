package enset.ma.eventsourcingcqrsaxon.query.controllers;

import enset.ma.eventsourcingcqrsaxon.query.dtos.AccountStatementDTO;
import enset.ma.eventsourcingcqrsaxon.query.entities.Account;
import enset.ma.eventsourcingcqrsaxon.query.entities.AccountOperation;
import enset.ma.eventsourcingcqrsaxon.query.queries.GetAccountStatementQuery;
import enset.ma.eventsourcingcqrsaxon.query.queries.GetAllAccountQuery;
import enset.ma.eventsourcingcqrsaxon.query.queries.WatchEventQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.awt.*;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/accounts")
public class AccountQueryController {
    private QueryGateway queryGateway;

    public AccountQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Account>> getAllAccount() {

   CompletableFuture<List<Account>> response = queryGateway.query(new GetAllAccountQuery(), ResponseTypes.multipleInstancesOf(Account.class));

    return  response;
    }

    @GetMapping("/accountStatement/{accountId}")
    public CompletableFuture<AccountStatementDTO> getAccountById(@PathVariable String accountId) {

        CompletableFuture<AccountStatementDTO> response = queryGateway.query(new GetAccountStatementQuery(accountId), ResponseTypes.instanceOf(AccountStatementDTO.class));
        return response;
    }

    @GetMapping(value = "/watch/{accountId}",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<AccountOperation> watch(@PathVariable String accountId) {

        SubscriptionQueryResult<AccountOperation,AccountOperation> result = queryGateway
                .subscriptionQuery(new WatchEventQuery(accountId),
                ResponseTypes.instanceOf(AccountOperation.class),
                ResponseTypes.instanceOf(AccountOperation.class));
        return result.initialResult().concatWith(result.updates());
    }




    @ExceptionHandler
    public String  handleException(Exception e){
        return e.getMessage();
    }
}

