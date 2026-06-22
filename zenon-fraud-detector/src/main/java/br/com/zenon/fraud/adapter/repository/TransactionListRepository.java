package br.com.zenon.fraud.adapter.repository;

import java.util.List;
import java.util.Optional;

import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.out.TransactionOutRepository;

public class TransactionListRepository implements TransactionOutRepository {

	private final List<Transaction> transactions;

	public TransactionListRepository(List<Transaction> transactions) {
		this.transactions = transactions;
	}

	@Override
	public Optional<Transaction> findByCustomerName(String name) {
		return transactions.stream().filter(transaction -> transaction.origin().name().equals(name)).findFirst();
	}

	@Override
	public void save(Transaction transaction) {
		transactions.add(transaction);
	}

	@Override
	public int saveBatch(List<Transaction> transactions) {
		return 0;
	}
}
