package br.com.zenon.fraud.adapter.mapper;

import java.math.BigDecimal;

import br.com.zenon.fraud.domain.exception.MappingException;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.Customer;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.model.TransactionTypeEnum;

public class TransactionMapper implements Mapper<String[], Transaction> {

	private static Boolean parseBinaryFlag(String value) {
		return "1".equals(value);
	}

	@Override
	public Transaction map(String[] input) throws MappingException {
		try {

			Integer step = Integer.parseInt(input[0]);
			TransactionTypeEnum type = TransactionTypeEnum.valueOf(input[1]);
			BigDecimal amount = new BigDecimal(input[2]);

			Customer origin = new Customer(input[3], new BigDecimal(input[4]), new BigDecimal(input[5]));

			Customer destination = new Customer(input[6], new BigDecimal(input[7]), new BigDecimal(input[8]));

			Boolean isFraud = parseBinaryFlag(input[9]);
			Boolean isFlaggedFraud = parseBinaryFlag(input[10]);

			return new Transaction(step, type, amount, origin, destination, isFraud, isFlaggedFraud);

		} catch (Exception e) {
			throw new MappingException("Error mapping transaction: " + String.join(",", input), e);
		}
	}
}
