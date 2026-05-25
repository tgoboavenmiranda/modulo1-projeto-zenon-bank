package br.com.zenon.fraud.port.in;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import br.com.zenon.fraud.domain.model.TransactionTypeEnum;

public interface FraudAnalyzeInPort {

	long countFraudTransactions();

	List<Map.Entry<TransactionTypeEnum, Long>> fraudsByTypeSorted();

	List<String> topFraudOriginCustomers(int limit);

	List<BigDecimal> topFraudTransactions(int limit);

	BigDecimal totalFraudAmount();
}
