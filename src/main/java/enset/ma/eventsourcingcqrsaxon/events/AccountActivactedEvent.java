package enset.ma.eventsourcingcqrsaxon.events;

import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountActivactedEvent {
    private String accountId;
    private AccountStatus status;
}
