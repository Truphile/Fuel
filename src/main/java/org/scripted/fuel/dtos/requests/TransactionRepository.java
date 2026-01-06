package org.scripted.fuel.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionRepository {

    @NotBlank(message = "fuel type is required so it must be stated")
    private String fuelType;

    @NotBlank(message = "correct transaction type is requires, it should not be left blank")
    @NotNull(message = "transaction cannot be left empty")
    private String transactionType;

    private LocalDateTime date;
}
