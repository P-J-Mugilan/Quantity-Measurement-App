package com.app.quantitymeasurement.model;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuantityInputDTO {

    @Valid
    @NotNull(message = "First quantity (thisQuantity) cannot be null")
    private QuantityDTO thisQuantity;

    @Valid
    private QuantityDTO thatQuantity;

    private String targetUnit;
}
