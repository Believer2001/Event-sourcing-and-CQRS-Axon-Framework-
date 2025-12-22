package enset.ma.eventsourcingcqrsaxon.query.dtos;

import enset.ma.eventsourcingcqrsaxon.query.entities.Account;
import enset.ma.eventsourcingcqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementDTO(Account account,
                                  List<AccountOperation> accountOperations) {
}
