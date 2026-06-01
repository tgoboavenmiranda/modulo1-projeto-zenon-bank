package br.com.zenon.fraud.usecase;

import java.util.stream.Stream;

import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.ReportResult;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.model.TransactionMetrics;
import br.com.zenon.fraud.port.in.TransactionReportInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class TransactionReport implements TransactionReportInPort {

	private final DataReaderOutPort<String[]> reader;
	private final Mapper<String[], Transaction> mapper;

	public TransactionReport(DataReaderOutPort<String[]> reader, Mapper<String[], Transaction> mapper) {
		this.reader = reader;
		this.mapper = mapper;
	}

	@Override
	public ReportResult generate(int limit) {
		TransactionMetrics metrics = new TransactionMetrics();

		Stream<String[]> stream = reader.read();

		if (limit > 0) {
			stream = stream.limit(limit);
		}

		stream.map(mapper::map).forEach(metrics::accumulate);

		return metrics.toReport();
	}
}
