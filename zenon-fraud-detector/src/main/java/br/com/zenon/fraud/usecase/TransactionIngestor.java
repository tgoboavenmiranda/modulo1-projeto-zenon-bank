package br.com.zenon.fraud.usecase;

import java.util.List;

import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.in.TransactionLoadInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class TransactionIngestor implements TransactionLoadInPort {

	private final DataReaderOutPort<Transaction> fileReaderOutPort;

	public TransactionIngestor(DataReaderOutPort<Transaction> fileReaderOutPort) {
		this.fileReaderOutPort = fileReaderOutPort;
	}

	@Override
	public List<Transaction> ingest(Integer limit) {
		return fileReaderOutPort.read(limit);
	}
}
