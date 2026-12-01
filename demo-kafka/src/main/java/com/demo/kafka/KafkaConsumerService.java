package com.demo.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "pagos-topic", groupId = "grupo-notificaciones")
    public void escucharEventoPago(String mensaje) {
        System.out.println("[CONSUMER] Evento recibido: " + mensaje);
    }
}