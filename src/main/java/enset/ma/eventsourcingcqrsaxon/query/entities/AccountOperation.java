package enset.ma.eventsourcingcqrsaxon.query.entities;

import enset.ma.eventsourcingcqrsaxon.enums.TypeOperation;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.Date;

@Entity
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AccountOperation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long Id;
    private Instant dateOperation;
    private double amountOperation;
    @Enumerated(EnumType.STRING)
    private TypeOperation typeOperation;
    private String currency;
    @ManyToOne
    private Account account;

}
