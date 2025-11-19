package br.com.ifood.delivery.presentation.controller;

import br.com.ifood.delivery.application.dto.DeliveryRequest;
import br.com.ifood.delivery.application.dto.EstimateResponse;
import br.com.ifood.delivery.application.service.DeliveryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping("/estimate")
    public ResponseEntity<EstimateResponse> getEstimate(@Valid @RequestBody DeliveryRequest request) {
        EstimateResponse response = deliveryService.calculateEstimate(request);
        return ResponseEntity.ok(response);
    }
}