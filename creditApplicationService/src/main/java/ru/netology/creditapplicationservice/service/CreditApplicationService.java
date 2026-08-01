package ru.netology.creditapplicationservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.netology.creditapplicationservice.DTO.CreditApplicationDto;
import ru.netology.creditapplicationservice.DTO.event.CreditApplicationEvent;
import ru.netology.creditapplicationservice.entity.CreditApplication;
import ru.netology.creditapplicationservice.repository.CreditApplicationRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CreditApplicationService {
    private final CreditApplicationRepository repository;

    private final KafkaTemplate<String, CreditApplicationEvent> kafkaTemplate;

    @Value("${credit.kafka.topic}")
   private String topic;

    public Long createApplicationEntity(CreditApplicationDto dto){
        CreditApplication creditApplication = new CreditApplication();
        creditApplication.setAmount(dto.amount());
        creditApplication.setTermMonths(dto.termMonths());
        creditApplication.setIncome(dto.income());
        creditApplication.setCurrentCreditBurden(dto.currentCreditBurden());
        creditApplication.setCreditRating(dto.creditRating());
        creditApplication.setStatus("В обработке");
        CreditApplication saved = repository.save(creditApplication);

        CreditApplicationEvent kafka = new CreditApplicationEvent(saved.getId(),saved.getAmount(),saved.getTermMonths(),saved.getIncome(),saved.getCurrentCreditBurden(),saved.getCreditRating());

        kafkaTemplate.send(topic,kafka);

        return saved.getId();
    }

    public String getStatus(Long id){
        Optional<CreditApplication> status = repository.findById(id);
        if (status.isEmpty()){
            return "Заявка не найдена";
        }return status.get().getStatus();
    }

    public void updateStatus(Long id, String status){
        Optional<CreditApplication> byId = repository.findById(id);
        if (byId.isPresent()){
            CreditApplication creditApplication = byId.get();
            creditApplication.setStatus(status);
            repository.save(creditApplication);
        }
    }
}
