package br.com.ifood.delivery.application.dto;

import java.math.BigDecimal;

public record EstimateResponse(
        String message,
        Integer minTimeMinutes,
        Integer maxTimeMinutes,
        BigDecimal distanceKm
) {}