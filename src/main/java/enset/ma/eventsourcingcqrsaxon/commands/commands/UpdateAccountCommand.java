package enset.ma.eventsourcingcqrsaxon.commands.commands;

import enset.ma.eventsourcingcqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class UpdateAccountCommand {
    @TargetAggregateIdentifier
    private  String id ;
    private AccountStatus status;

}
