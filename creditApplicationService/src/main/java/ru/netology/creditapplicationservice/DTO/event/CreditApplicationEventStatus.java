package ru.netology.creditapplicationservice.DTO.event;

/**
 * DTO for {@link ru.netology.creditapplicationservice.entity.CreditApplication}
 */
public record CreditApplicationEventStatus(Long id, String status) {
}