package br.com.zenon.fraud.usecase;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.model.TransactionComparators;
import br.com.zenon.fraud.domain.model.TransactionTypeEnum;
import br.com.zenon.fraud.port.in.FraudAnalyzeInPort;

public class FraudAnalyzer implements FraudAnalyzeInPort {

	private final List<Transaction> transactions;

	public FraudAnalyzer(List<Transaction> transactions) {
		this.transactions = transactions;
	}

	@Override
	public long countFraudTransactions() {
		return frauds().count();
	}

	@Override
	public List<Map.Entry<TransactionTypeEnum, Long>> fraudsByTypeSorted() {
		return fraudsByType().entrySet().stream()
				.sorted(Map.Entry.<TransactionTypeEnum, Long>comparingByValue().reversed()).toList();
	}

	@Override
	public List<String> topFraudOriginCustomers(int limit) {
		return topFrauds(limit, t -> t.origin().name());
	}

	@Override
	public List<BigDecimal> topFraudTransactions(int limit) {
		return topFrauds(limit, Transaction::amount);
	}

	@Override
	public BigDecimal totalFraudAmount() {
		return frauds().map(Transaction::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	private Stream<Transaction> all() {
		return transactions.stream();
	}

	private Stream<Transaction> frauds() {
		return all().filter(Transaction::isFraud);
	}

	private Map<TransactionTypeEnum, Long> fraudsByType() {
		return frauds().collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
	}

	private Stream<Transaction> fraudsSortedByAmountDesc() {
		return frauds().sorted(TransactionComparators.BY_AMOUNT_DESC);
	}

	private <T> List<T> topFrauds(int limit, Function<Transaction, T> mapper) {
		return fraudsSortedByAmountDesc().limit(limit).map(mapper).toList();
	}
}
