package ru.netology.creditapplicationservice.DTO;

import ru.netology.creditapplicationservice.entity.CreditApplication;

import java.math.BigDecimal;

/**
 * DTO for {@link CreditApplication}
 */
public record CreditApplicationDto(BigDecimal amount, Integer termMonths, BigDecimal income,
                                   BigDecimal currentCreditBurden, Integer creditRating) {
}