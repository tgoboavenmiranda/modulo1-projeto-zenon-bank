package br.com.zenon.fraud.usecase;

import br.com.zenon.fraud.port.in.TransactionFindInPort;
import br.com.zenon.fraud.port.out.TransactionOutRepository;

public class TransactionFind implements TransactionFindInPort {

	private final TransactionOutRepository repository;

	public TransactionFind(TransactionOutRepository repository) {
		this.repository = repository;
	}

	@Override
	public void benchmarkTransactionByCustomerName(String name) {
		IO.println("Starting Benchmark (findByCustomerName)");
		long startTime = System.nanoTime();
		repository.findByCustomerName(name).ifPresentOrElse(IO::println,
				() -> IO.println(String.format("Transação não encontrada para o cliente %s", name)));
		long estimatedTime = System.nanoTime() - startTime;
		IO.println(String.format("Benchmark (findByCustomerName) %.2fms", estimatedTime / 1_000_000.0));
	}
}
