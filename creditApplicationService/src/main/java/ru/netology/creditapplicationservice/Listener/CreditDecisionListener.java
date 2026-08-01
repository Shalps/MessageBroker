package ru.netology.creditapplicationservice.Listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ru.netology.creditapplicationservice.DTO.event.CreditApplicationEvent;
import ru.netology.creditapplicationservice.DTO.event.CreditApplicationEventStatus;
import ru.netology.creditapplicationservice.service.CreditApplicationService;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreditDecisionListener {

    private final CreditApplicationService service;


    @RabbitListener(queues = "credit-decisions-queue")
    public void handle(CreditApplicationEventStatus event) {
        log.info("Получено решение по заявке {}: {}", event.id(), event.status());
        try {
            service.updateStatus(event.id(), event.status());
            log.info("Статус заявки {} обновлён на '{}'", event.id(), event.status());
        } catch (Exception e) {
            log.info("Ошибка при разборе сообщения RabbitMQ: {}", e.getMessage());

        }
    }
}
