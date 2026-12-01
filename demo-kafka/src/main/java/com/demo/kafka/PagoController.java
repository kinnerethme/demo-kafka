package com.demo.kafka;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final KafkaProducerService producerService;

    public PagoController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public ResponseEntity<String> registrarPago(@RequestBody String datosPago) {
        producerService.enviarEventoPago(datosPago);
        return ResponseEntity.ok("Pago recibido y enviado a Kafka.");
    }
}