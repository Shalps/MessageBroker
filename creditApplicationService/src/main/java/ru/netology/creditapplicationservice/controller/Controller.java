package ru.netology.creditapplicationservice.controller;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.netology.creditapplicationservice.DTO.CreditApplicationDto;
import ru.netology.creditapplicationservice.DTO.CreditApplicationStatus;
import ru.netology.creditapplicationservice.entity.CreditApplication;
import ru.netology.creditapplicationservice.repository.CreditApplicationRepository;
import ru.netology.creditapplicationservice.service.CreditApplicationService;

import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class Controller {

    private final CreditApplicationService service;

    @PostMapping
    public ResponseEntity<Long> createApplication(@RequestBody CreditApplicationDto creditApplicationDto){
        Long applicationEntityID = service.createApplicationEntity(creditApplicationDto);
        return ResponseEntity.ok(applicationEntityID);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditApplicationStatus> getStatus(@PathVariable Long id ){
        String status = service.getStatus(id);
        return ResponseEntity.ok(new CreditApplicationStatus(id,status));
    }


}

