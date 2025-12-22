package enset.ma.eventsourcingcqrsaxon.commands.dtos;

import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;

public record UpdateStatusRequestDTO(String accountId, AccountStatus status) {
}
