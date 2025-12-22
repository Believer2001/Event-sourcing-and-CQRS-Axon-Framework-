package enset.ma.eventsourcingcqrsaxon.commands.dtos;

public record CreditAccountRequestDTO (String accountId, double amount,String currency) {
}
