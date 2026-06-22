package br.com.zenon.fraud.usecase;

import java.util.logging.Logger;

import br.com.zenon.fraud.port.in.TransactionFindInPort;
import br.com.zenon.fraud.port.out.TransactionOutRepository;

public class TransactionFind implements TransactionFindInPort {

	private static final Logger LOG = Logger.getLogger(TransactionFind.class.getName());
	private final TransactionOutRepository repository;

	public TransactionFind(TransactionOutRepository repository) {
		this.repository = repository;
	}

	@Override
	public void benchmarkTransactionByCustomerName(String name) {
		LOG.info("Starting Benchmark (findByCustomerName)");
		long startTime = System.nanoTime();
		repository.findByCustomerName(name).ifPresentOrElse(transaction -> LOG.info("Encontrado " + transaction),
				() -> LOG.info(String.format("Transação não encontrada para o cliente %s", name)));
		long estimatedTime = System.nanoTime() - startTime;
		LOG.info(String.format("Benchmark (findByCustomerName) %.2fms", estimatedTime / 1_000_000.0));
	}
}
