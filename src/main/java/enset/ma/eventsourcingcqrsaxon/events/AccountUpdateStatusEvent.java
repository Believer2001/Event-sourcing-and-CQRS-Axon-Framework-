package enset.ma.eventsourcingcqrsaxon.events;

import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountUpdateStatusEvent {
    private String accountId;
    private AccountStatus status;
}
