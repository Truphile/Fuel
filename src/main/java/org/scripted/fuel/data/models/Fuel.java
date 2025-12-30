package org.scripted.fuel.data.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collation = "fuels")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Fuel {

    @Id
    private String id;

    @NotBlank(message = "fuel type is required")
    private String fuelType;

    @NotNull(message = "price must have an amount")
    @Min(value = 0, message = "price must be positive")
    private double price;

    @NotNull(message = "quantity must be added, should not be empty")
    @Min(value = 0, message = "quantity must be positive")
    private int quantity;


}
