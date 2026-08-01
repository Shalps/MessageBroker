package ru.netology.creditapplicationservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "credit_applications")
@AllArgsConstructor
@NoArgsConstructor
public class CreditApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "term_months")
    private Integer termMonths;

    @Column(name = "income")
    private BigDecimal income;

    @Column(name = "current_credit_burden")
    private BigDecimal currentCreditBurden;

    @Column(name = "credit_rating")
    private Integer creditRating;

    @Column(name = "status", length = Integer.MAX_VALUE)
    private String status;

}