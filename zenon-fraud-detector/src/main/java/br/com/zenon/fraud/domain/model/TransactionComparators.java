package br.com.zenon.fraud.domain.model;

import java.util.Comparator;

public final class TransactionComparators {

	public static final Comparator<Transaction> BY_AMOUNT_DESC = Comparator.comparing(Transaction::amount).reversed();
}
