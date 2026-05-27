package com.learning.expensesservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RequestDto {
    @Schema(description = "Name of the item", example = "Laptop")
    @NotEmpty(message = "Name can not be Empty")
    private String name;
    @NotNull(message = "Quantity can not be null")
    @Schema(description = "Quantity of the item", example = "2")
    private Integer quantity;
    @Schema(description = "Price of the item", example = "1500.00")
    private Double price;
}
