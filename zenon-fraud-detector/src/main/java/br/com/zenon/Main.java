package br.com.zenon;

import br.com.zenon.fraud.adapter.file.FileIOCsvReaderAdapter;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.usecase.TransactionIngestor;

public class Main {

	private static final int LOAD_TRANSACTION_LIMIT = 1000;

	static void main() {

		Mapper<String[], Transaction> transactionMapper = new TransactionMapper();
		DataReaderOutPort<Transaction> fileIOCsvReader = new FileIOCsvReaderAdapter<>(
				"data/PS_20174392719_1491204439457_log.csv", transactionMapper);
		TransactionLoadInPort transactionIngestor = new TransactionIngestor(fileIOCsvReader);

		var transactions = transactionIngestor.ingest(LOAD_TRANSACTION_LIMIT);

		transactions.stream().limit(10).forEach(IO::println);
	}
}
