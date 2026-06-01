package br.com.zenon;

import br.com.zenon.fraud.adapter.file.FileNIOReaderAdapter;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.ReportResult;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionReportInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.usecase.TransactionReport;

public class ReportMain {

	private static final int UNLIMITED = -1;

	static void main() {
		TransactionReportInPort report = createTransactionIngestor();
		ReportResult reportResult = report.generate(UNLIMITED);
		IO.println("""
				    Total de linhas: %d
				    Total de fraudes: %d
				    Valor total transacionado: %.2f
				""".formatted(reportResult.lines(), reportResult.frauds(), reportResult.total()));
	}

	private static TransactionReportInPort createTransactionIngestor() {
		final Mapper<String[], Transaction> mapper = new TransactionMapper();
		final DataReaderOutPort<String[]> reader = new FileNIOReaderAdapter(
				"data/PS_20174392719_1491204439457_log.csv");
		return new TransactionReport(reader, mapper);
	}
}
