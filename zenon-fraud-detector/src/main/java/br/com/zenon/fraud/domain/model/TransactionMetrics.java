package br.com.zenon.fraud.domain.model;

import java.math.BigDecimal;

public class TransactionMetrics {

	private long totalLines;
	private long totalFrauds;
	private BigDecimal totalAmount = BigDecimal.ZERO;

	public void accumulate(Transaction tx) {
		totalLines++;

		totalAmount = totalAmount.add(tx.amount());

		if (tx.isFraud()) {
			totalFrauds++;
		}
	}

	public ReportResult toReport() {
		return new ReportResult(totalLines, totalFrauds, totalAmount.doubleValue());
	}
}
