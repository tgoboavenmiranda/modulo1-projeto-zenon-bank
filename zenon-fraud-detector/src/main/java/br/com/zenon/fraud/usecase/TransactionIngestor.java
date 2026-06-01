package br.com.zenon.fraud.usecase;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;

public class TransactionIngestor implements TransactionLoadInPort {

	private final DataReaderOutPort<String[]> fileReaderOutPort;
	private final Mapper<String[], Transaction> mapper;
	private final ErrorHandlerOutPort<String[]> errorHandler;

	public TransactionIngestor(DataReaderOutPort<String[]> fileReaderOutPort, Mapper<String[], Transaction> mapper,
			ErrorHandlerOutPort<String[]> errorHandler) {
		this.fileReaderOutPort = fileReaderOutPort;
		this.mapper = mapper;
		this.errorHandler = errorHandler;
	}

	@Override
	public List<Transaction> ingest(int limit) {

		Stream<String[]> stream = fileReaderOutPort.read();

		if (limit > 0) {
			stream = stream.limit(limit);
		}

		return stream.map(line -> {
			try {
				return mapper.map(line);
			} catch (Exception e) {
				errorHandler.handle(line, e);
				return null;
			}
		}).filter(Objects::nonNull).toList();
	}
}
