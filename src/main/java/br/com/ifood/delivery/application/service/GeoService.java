package br.com.ifood.delivery.application.service;

import br.com.ifood.delivery.domain.records.Coordinate;
import br.com.ifood.delivery.domain.records.RouteData;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

@Service
public class GeoService {

    private final Random random = new Random();

    public RouteData calculateRoute(Coordinate origin, Coordinate destination) {

        double latDiff = origin.latitude().subtract(destination.latitude()).abs().doubleValue();
        double lonDiff = origin.longitude().subtract(destination.longitude()).abs().doubleValue();
        double baseDistanceKm = Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 100;
        int baseTravelTimeMinutes = (int) (baseDistanceKm * 3);
        int randomVariance = random.nextInt(10);
        int finalTravelTime = baseTravelTimeMinutes + randomVariance;

        return new RouteData(
                BigDecimal.valueOf(baseDistanceKm).setScale(2, RoundingMode.HALF_UP),
                finalTravelTime
        );
    }
}