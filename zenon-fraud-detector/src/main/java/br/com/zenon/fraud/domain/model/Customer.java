package br.com.zenon.fraud.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

import br.com.zenon.fraud.domain.exception.InvalidTransactionException;
import br.com.zenon.fraud.domain.utility.BigDecimalUtility;

public record Customer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

	public Customer {

		if (Objects.isNull(name) || name.isBlank()) {
			throw new InvalidTransactionException("name should not be empty");
		}

		if (Objects.isNull(oldBalance)) {
			throw new InvalidTransactionException("oldBalance cannot be null");
		}

		if (Objects.isNull(newBalance)) {
			throw new InvalidTransactionException("newBalance cannot be null");
		}

		if (BigDecimalUtility.isNegative(oldBalance)) {
			throw new InvalidTransactionException("oldBalance should not be negative: %.2f", oldBalance);
		}

		if (BigDecimalUtility.isNegative(newBalance)) {
			throw new InvalidTransactionException("newBalance should not be negative: %.2f", newBalance);
		}
	}
}
