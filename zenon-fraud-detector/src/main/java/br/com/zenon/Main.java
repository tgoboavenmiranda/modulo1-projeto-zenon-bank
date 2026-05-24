package br.com.zenon;

import java.util.List;

import br.com.zenon.fraud.adapter.file.FileIOCsvReaderAdapter;
import br.com.zenon.fraud.adapter.handler.StdErrErrorHandler;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;
import br.com.zenon.fraud.usecase.TransactionIngestor;

public class Main {

	private static final int LOAD_TRANSACTION_LIMIT = 1000;

	static void main() {

		Mapper<String[], Transaction> mapper = new TransactionMapper();

		DataReaderOutPort<String[]> reader = new FileIOCsvReaderAdapter("data/paysim_with_bad_data.csv");
		ErrorHandlerOutPort<String[]> errorHandler = new StdErrErrorHandler();
		var ingestor = new TransactionIngestor(reader, mapper, errorHandler);

		List<Transaction> transactions = ingestor.ingest(LOAD_TRANSACTION_LIMIT);
		IO.println(transactions.size());
		transactions.forEach(IO::println);
	}
}
