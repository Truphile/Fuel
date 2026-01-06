package org.scripted.fuel.dtos.requests;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
public class TransactionRepository {

    private String fuelType;
    private String transactionType;
    private LocalDateTime date;
}
