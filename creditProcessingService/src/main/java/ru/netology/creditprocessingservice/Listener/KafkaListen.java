package ru.netology.creditprocessingservice.Listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.netology.creditprocessingservice.event.CreditApplicationEvent;
import ru.netology.creditprocessingservice.service.CreditService;
import tools.jackson.databind.ObjectMapper;

@RequiredArgsConstructor
@Component
@Slf4j
public class KafkaListen {

    private final CreditService creditService;



    @KafkaListener(topics = "credit-applications", groupId = "credit-processing-group-1")
    public void listen(CreditApplicationEvent event) {
        try {

            log.info("Получена заявка из Kafka: {}", event.applicationId());
            creditService.processApplication(event);

        } catch (Exception e) {
            System.err.println("Ошибка при разборе сообщения Kafka: " + e.getMessage());
        }
    }
}
