package ru.greatstep.kafkalessonproducer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.greatstep.kafkalessonproducer.models.dto.MessageDto;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class KafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(MessageDto messageDto) {
        var key = messageDto.username() + "-" + UUID.randomUUID();
        kafkaTemplate.send("user-notification", key, messageDto.message());
    }
}
