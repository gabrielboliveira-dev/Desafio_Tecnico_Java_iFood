package br.com.ifood.delivery.domain.records;

import java.math.BigDecimal;

public record RouteData(
        BigDecimal distanceKm,
        Integer travelTimeMinutes
) {}