package br.com.zenon.fraud.domain.utility;

import java.math.BigDecimal;

public class BigDecimalUtility {

	public static boolean isNegative(BigDecimal value) {
		return value.compareTo(BigDecimal.ZERO) < 0;
	}

	private BigDecimalUtility() {
	}
}
