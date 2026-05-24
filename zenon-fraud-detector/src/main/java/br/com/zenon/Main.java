package br.com.zenon;

import java.math.BigDecimal;

import br.com.zenon.fraud.Customer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionTypeEnum;

public class Main {
	static void main() {

		Transaction t1 = new Transaction(1, TransactionTypeEnum.PAYMENT, BigDecimal.valueOf(9839.64),
				new Customer("C1231006815", BigDecimal.valueOf(170136.0), BigDecimal.valueOf(160296.36)),
				new Customer("M1979787155", BigDecimal.ZERO, BigDecimal.ZERO), Boolean.FALSE, Boolean.FALSE);

		Transaction t2 = new Transaction(743, TransactionTypeEnum.CASH_OUT, BigDecimal.valueOf(850002.52),
				new Customer("C1280323807", BigDecimal.valueOf(850002.52), BigDecimal.ZERO),
				new Customer("C873221189", BigDecimal.valueOf(6510099.11), BigDecimal.valueOf(7360101.63)),
				Boolean.TRUE, Boolean.FALSE);

		IO.println(t1);
		IO.println(t2);
	}
}
