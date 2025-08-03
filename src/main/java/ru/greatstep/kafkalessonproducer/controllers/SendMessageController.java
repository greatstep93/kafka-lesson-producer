package ru.greatstep.kafkalessonproducer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.greatstep.kafkalessonproducer.models.dto.MessageDto;
import ru.greatstep.kafkalessonproducer.service.KafkaService;

@RestController
@RequiredArgsConstructor
public class SendMessageController {

    private final KafkaService kafkaService;

    @PostMapping("/send")
    public void sendMessage(@RequestBody MessageDto message) {
        kafkaService.sendMessage(message);
    }
}
