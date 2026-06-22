package br.com.zenon.fraud.adapter.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.out.TransactionOutRepository;

public class TransactionMapRepository implements TransactionOutRepository {

	private final Map<String, Transaction> transactions;

	public TransactionMapRepository(List<Transaction> transactions) {
		this.transactions = transactions.stream()
				.collect(Collectors.toMap(transaction -> transaction.origin().name(), Function.identity()));
	}

	@Override
	public Optional<Transaction> findByCustomerName(String name) {
		return Optional.ofNullable(transactions.get(name));
	}

	@Override
	public void save(Transaction transaction) {
		transactions.put(transaction.origin().name(), transaction);
	}

	@Override
	public int saveBatch(List<Transaction> transactions) {
		return 0;
	}
}
