package br.com.zenon.fraud.adapter.model;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.zenon.fraud.domain.model.Customer;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.model.TransactionTypeEnum;

public record TransactionRow(Integer step, TransactionTypeEnum type, BigDecimal amount, Customer origin,
		Customer destination, Boolean isFraud, Boolean isFlaggedFraud) {

	public static TransactionRow from(ResultSet rs) throws SQLException {
		Integer step = rs.getInt("STEP");
		TransactionTypeEnum type = TransactionTypeEnum.valueOf(rs.getString("TRANSACTION_TYPE"));
		BigDecimal amount = rs.getBigDecimal("AMOUNT");

		Customer origin = new Customer(rs.getString("NAME_ORIG"), rs.getBigDecimal("OLD_BALANCE_ORG"),
				rs.getBigDecimal("NEW_BALANCE_ORIG"));

		Customer destination = new Customer(rs.getString("NAME_DEST"), rs.getBigDecimal("OLD_BALANCE_DEST"),
				rs.getBigDecimal("NEW_BALANCE_DEST"));

		Boolean isFraud = rs.getBoolean("IS_FRAUD");
		Boolean isFlaggedFraud = rs.getBoolean("IS_FLAGGED_FRAUD");

		return new TransactionRow(step, type, amount, origin, destination, isFraud, isFlaggedFraud);
	}

	public Transaction toTransaction() {
		return new Transaction(step, type, amount, origin, destination, isFraud, isFlaggedFraud);
	}
}
