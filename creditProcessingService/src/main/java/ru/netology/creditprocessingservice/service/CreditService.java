package ru.netology.creditprocessingservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.netology.creditprocessingservice.event.CreditApplicationEvent;
import ru.netology.creditprocessingservice.event.CreditApplicationEventStatus;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreditService {

    private final RabbitTemplate rabbitTemplate;

    @Value("${credit.rabbitmq.exchange}")
    private String exchangeName;
    @Value("${credit.rabbitmq.routing-key}")
    private String routingKey;

    public void processApplication(CreditApplicationEvent event) {
        BigDecimal monthlyPayment = event.amount().divide(BigDecimal.valueOf(event.termMonths()), 2, RoundingMode.HALF_UP);

        boolean isApproved = event.currentCreditBurden().add(monthlyPayment).compareTo(event.income().multiply(BigDecimal.valueOf(0.5))) <= 0;

        String answer = isApproved ? "Одобрено" : "Отказано";

        rabbitTemplate.convertAndSend(exchangeName,routingKey,new CreditApplicationEventStatus(event.applicationId(),answer));

        log.info("Заявка {}: {}", event.applicationId(), answer);
    }
}
