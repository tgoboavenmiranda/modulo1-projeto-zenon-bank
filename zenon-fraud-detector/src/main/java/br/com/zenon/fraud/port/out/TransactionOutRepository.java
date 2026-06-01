package br.com.zenon.fraud.port.out;

import java.util.Optional;

import br.com.zenon.fraud.domain.model.Transaction;

public interface TransactionOutRepository {

	Optional<Transaction> findByCustomerName(String name);
}
