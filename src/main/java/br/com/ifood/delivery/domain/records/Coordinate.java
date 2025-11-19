package br.com.ifood.delivery.domain.records;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record Coordinate(
        @NotNull BigDecimal latitude,
        @NotNull BigDecimal longitude
) {}