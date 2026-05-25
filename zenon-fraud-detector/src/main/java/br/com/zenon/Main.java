package br.com.zenon;

import java.util.List;
import java.util.Map;

import br.com.zenon.fraud.adapter.file.FileIOCsvReaderAdapter;
import br.com.zenon.fraud.adapter.handler.StdErrErrorHandler;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.model.TransactionTypeEnum;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;
import br.com.zenon.fraud.usecase.FraudAnalyzer;
import br.com.zenon.fraud.usecase.TransactionIngestor;

public class Main {

	private static final int LOAD_TRANSACTION_LIMIT = 50000;

	static void main() {
		Mapper<String[], Transaction> mapper = new TransactionMapper();
		DataReaderOutPort<String[]> reader = new FileIOCsvReaderAdapter("data/PS_20174392719_1491204439457_log.csv");
		ErrorHandlerOutPort<String[]> errorHandler = new StdErrErrorHandler();
		TransactionLoadInPort ingestor = new TransactionIngestor(reader, mapper, errorHandler);

		List<Transaction> transactions = ingestor.ingest(LOAD_TRANSACTION_LIMIT);
		FraudAnalyzer analyzer = new FraudAnalyzer(transactions);

		long countFrauds = analyzer.countFraudTransactions();
		IO.println(String.format("1. Total de Fraudes: %d", countFrauds));

		var topThreeFrauds = analyzer.topFraudTransactions(3);
		IO.println("2. Top 3 Fraudes de Maior Valor:");
		topThreeFrauds.forEach(value -> IO.print(String.format("%.2f%n", value)));

		var topFiveFraudCustomers = analyzer.topFraudOriginCustomers(5);
		IO.println("3. Clientes Suspeitos:");
		topFiveFraudCustomers.forEach(IO::println);

		var totalFraudAmount = analyzer.totalFraudAmount();
		IO.println("4. Prejuízo Total: " + totalFraudAmount);

		List<Map.Entry<TransactionTypeEnum, Long>> fraudsByType = analyzer.fraudsByTypeSorted();
		IO.println("5. Fraudes por Tipo:");
		fraudsByType.forEach(entry -> IO.println(String.format("- %s: %d", entry.getKey(), entry.getValue())));
	}
}
