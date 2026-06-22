package br.com.zenon.fraud.port.out;

import java.util.List;
import java.util.Optional;

import br.com.zenon.fraud.domain.model.Transaction;

public interface TransactionOutRepository {

	Optional<Transaction> findByCustomerName(String name);

	void save(Transaction transaction);

	int saveBatch(List<Transaction> transactions);
}
