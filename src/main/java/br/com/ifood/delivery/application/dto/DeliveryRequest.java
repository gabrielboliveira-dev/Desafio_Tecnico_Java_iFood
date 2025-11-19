package br.com.ifood.delivery.application.dto;

import br.com.ifood.delivery.domain.records.Coordinate;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record DeliveryRequest(
        @NotNull Coordinate origin,
        @NotNull Coordinate destination,
        @Min(value = 1, message = "O tempo de preparo deve ser maior que zero")
        @NotNull Integer preparationTimeMinutes
) {}