package br.com.zenon;

import java.util.List;
import java.util.function.Function;
import java.util.logging.Logger;

import br.com.zenon.fraud.adapter.file.FileIOReaderAdapter;
import br.com.zenon.fraud.adapter.handler.StdErrErrorHandler;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.adapter.repository.TransactionListRepository;
import br.com.zenon.fraud.adapter.repository.TransactionMapRepository;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionFindInPort;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;
import br.com.zenon.fraud.port.out.TransactionOutRepository;
import br.com.zenon.fraud.usecase.TransactionFind;
import br.com.zenon.fraud.usecase.TransactionIngestor;

public class Main {

	private static final int LOAD_TRANSACTION_LIMIT = 100_000;
	private static final Logger LOG = Logger.getLogger(Main.class.getName());

	static void main() {
		TransactionLoadInPort ingestor = createTransactionIngestor();
		List<Transaction> transactions = ingestor.ingest(LOAD_TRANSACTION_LIMIT);

		List<Runnable> benchmarks = List.of(benchmark("LIST", transactions, TransactionListRepository::new),
				benchmark("MAP", transactions, TransactionMapRepository::new));

		benchmarks.forEach(Runnable::run);
	}

	private static Runnable benchmark(String label, List<Transaction> transactions,
			Function<List<Transaction>, TransactionOutRepository> repositoryFactory) {
		return () -> {
			LOG.info("\n=== " + label + " ===");

			TransactionFindInPort finder = new TransactionFind(repositoryFactory.apply(transactions));

			finder.benchmarkTransactionByCustomerName("C12345");
			finder.benchmarkTransactionByCustomerName("C1231006815");
		};
	}

	private static TransactionLoadInPort createTransactionIngestor() {
		final Mapper<String[], Transaction> mapper = new TransactionMapper();
		final DataReaderOutPort<String[]> reader = new FileIOReaderAdapter("data/PS_20174392719_1491204439457_log.csv");
		final ErrorHandlerOutPort<String[]> errorHandler = new StdErrErrorHandler();
		return new TransactionIngestor(reader, mapper, errorHandler);
	}
}
