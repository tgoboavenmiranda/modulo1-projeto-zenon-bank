package br.com.zenon.fraud.usecase;

import java.util.ArrayList;
import java.util.List;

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
	public List<Transaction> ingest(Integer limit) {

		List<Transaction> result = new ArrayList<>();

		List<String[]> lines = fileReaderOutPort.read(limit);

		lines.forEach(line -> {
			try {
				Transaction tx = mapper.map(line);
				result.add(tx);
			} catch (Exception e) {
				errorHandler.handle(line, e);
			}
		});
		return result;
	}
}
