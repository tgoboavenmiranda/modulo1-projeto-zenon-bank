package br.com.zenon;

import java.util.List;
import java.util.logging.Logger;
import javax.sql.DataSource;

import br.com.zenon.fraud.adapter.db.DataSourceFactory;
import br.com.zenon.fraud.adapter.file.FileIOReaderAdapter;
import br.com.zenon.fraud.adapter.handler.StdErrErrorHandler;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.adapter.repository.TransactionSQLRepository;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionFindInPort;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;
import br.com.zenon.fraud.port.out.TransactionOutRepository;
import br.com.zenon.fraud.usecase.TransactionFind;
import br.com.zenon.fraud.usecase.TransactionIngestor;

public class DBMain {

	private static final int LOAD_TRANSACTION_LIMIT = 10_000;
	private static final Logger LOG = Logger.getLogger(DBMain.class.getName());

	static void main() {
		try {
			LOG.info("Iniciando ingestão de transações no banco de dados");

			DataSource ds = DataSourceFactory.getDataSource();
			TransactionLoadInPort ingestor = createTransactionIngestor();
			TransactionOutRepository sqlRepository = new TransactionSQLRepository(ds);
			TransactionFindInPort finder = new TransactionFind(sqlRepository);

			long startTime = System.currentTimeMillis();

			List<Transaction> transactions = ingestor.ingest(LOAD_TRANSACTION_LIMIT);
			LOG.info(formatLog("Transações lidas=%d", transactions.size()));
			int savedCount = sqlRepository.saveBatch(transactions);

			long duration = System.currentTimeMillis() - startTime;

			LOG.info("=== RESULTADO DA INGESTÃO ===");
			LOG.info(formatLog("transações_salvas={%d}", savedCount));
			LOG.info(formatLog("tempo_ms={%d}", duration));
			LOG.info(formatLog("tempo_s={%.2f}", duration / 1000.0));
			LOG.info(formatLog("taxa_tps={%.2f}", (savedCount * 1000.0 / duration)));

			finder.benchmarkTransactionByCustomerName("C1231006815");
			finder.benchmarkTransactionByCustomerName("C12345");
		} catch (Exception e) {
			LOG.severe("Erro crítico no processamento de ingestão" + e);
		}
	}

	private static TransactionLoadInPort createTransactionIngestor() {
		final Mapper<String[], Transaction> mapper = new TransactionMapper();
		final DataReaderOutPort<String[]> reader = new FileIOReaderAdapter("data/PS_20174392719_1491204439457_log.csv");
		final ErrorHandlerOutPort<String[]> errorHandler = new StdErrErrorHandler();
		return new TransactionIngestor(reader, mapper, errorHandler);
	}

	private static String formatLog(String message, Object... args) {
		return String.format(message, args);
	}
}
