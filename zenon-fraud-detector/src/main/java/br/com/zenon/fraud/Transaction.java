package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(Integer step, TransactionTypeEnum type, BigDecimal amoDunt, Customer origin,
		Customer destination, Boolean isFraud, Boolean isFlaggedFraud) {
}
