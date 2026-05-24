package br.com.zenon.fraud.domain.model;

import java.math.BigDecimal;

public record Transaction(Integer step, TransactionTypeEnum type, BigDecimal amount, Customer origin,
		Customer destination, Boolean isFraud, Boolean isFlaggedFraud) {
}
