package br.com.zenon.fraud.port.in;

import java.util.List;

import br.com.zenon.fraud.domain.model.Transaction;

public interface TransactionLoadInPort {

	List<Transaction> ingest(Integer limit);
}
