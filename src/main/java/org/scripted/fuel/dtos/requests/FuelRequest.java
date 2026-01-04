package org.scripted.fuel.dtos.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FuelRequest {

    @NotBlank(message = "fuel type is required")
    private String fuelType;

    @NotNull(message = "price must have an amount")
    @Min(value = 0, message = "price must be positive")
    private double price;

    @NotNull(message = "quantity must be added, should not be empty")
    @Min(value = 0, message = "quantity must be positive")
    private int quantity;
}
