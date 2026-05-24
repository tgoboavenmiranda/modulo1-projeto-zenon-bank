package br.com.zenon.fraud.domain.model;

import java.math.BigDecimal;

import br.com.zenon.fraud.domain.exception.InvalidTransactionException;
import br.com.zenon.fraud.domain.utility.BigDecimalUtility;

public record Transaction(Integer step, TransactionTypeEnum type, BigDecimal amount, Customer origin,
		Customer destination, Boolean isFraud, Boolean isFlaggedFraud) {

	public Transaction {

		if (step == null || step <= 0) {
			throw new InvalidTransactionException("step should be positive: %d", step);
		}

		if (amount == null || BigDecimalUtility.isNegative(amount)) {
			throw new InvalidTransactionException("amount should not be negative: %.2f", amount);
		}

		if (type == null) {
			throw new InvalidTransactionException("type cannot be null");
		}
	}
}
