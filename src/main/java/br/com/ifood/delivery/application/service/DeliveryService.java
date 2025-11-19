package br.com.ifood.delivery.application.service;

import br.com.ifood.delivery.application.dto.DeliveryRequest;
import br.com.ifood.delivery.application.dto.EstimateResponse;
import br.com.ifood.delivery.domain.records.RouteData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final GeoService geoService;
    private static final int MAX_TRAFFIC_DELAY = 15;
    private static final int MIN_TRAFFIC_DELAY = 5;

    public EstimateResponse calculateEstimate(DeliveryRequest request) {

        RouteData route = geoService.calculateRoute(request.origin(), request.destination());

        int baseTravelTime = route.travelTimeMinutes();
        int preparationTime = request.preparationTimeMinutes();
        int minTime = preparationTime + baseTravelTime + MIN_TRAFFIC_DELAY;
        int maxTime = preparationTime + baseTravelTime + MAX_TRAFFIC_DELAY;
        return new EstimateResponse(
                "Estimativa calculada com sucesso",
                minTime,
                maxTime,
                route.distanceKm()
        );
    }
}