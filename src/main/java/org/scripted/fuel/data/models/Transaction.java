package org.scripted.fuel.data.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collation = "fuel transactions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

    @Id
    private String id;

    @NotNull(message = "fuel type must be stated")
    private String fuelType;

    @NotNull(message = "amount must be added")
    @Min(value = 1, message = "amount must be positive")
    private Double amount;

    @NotNull(message = "price per liter must be stated")
    @Min(value = 0, message = "price per liter must be positive")
    private Double pricePerLiter;

    @NotNull(message = "liter must have a valid value")
    @Min(value = 0, message = "liter must be positive")
    private Double liters;

    private LocalDateTime date;

}
