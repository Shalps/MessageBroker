package ru.netology.creditapplicationservice.DTO.event;

import java.math.BigDecimal;

/**
 * DTO for {@link ru.netology.creditapplicationservice.entity.CreditApplication}
 */
public record CreditApplicationEvent(Long applicationId,BigDecimal amount, Integer termMonths, BigDecimal income,
                                     BigDecimal currentCreditBurden, Integer creditRating) {
}