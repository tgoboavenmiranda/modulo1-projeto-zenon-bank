package br.com.zenon.fraud.adapter.model;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.zenon.fraud.domain.model.Transaction;

public record TransactionParams(Integer step, String type, BigDecimal amount, String originName,
		BigDecimal originOldBalance, BigDecimal originNewBalance, String destinationName,
		BigDecimal destinationOldBalance, BigDecimal destinationNewBalance, Boolean isFraud, Boolean isFlaggedFraud) {

	public static TransactionParams from(Transaction transaction) {
		return new TransactionParams(transaction.step(), transaction.type().name(), transaction.amount(),
				transaction.origin().name(), transaction.origin().oldBalance(), transaction.origin().newBalance(),
				transaction.destination().name(), transaction.destination().oldBalance(),
				transaction.destination().newBalance(), transaction.isFraud(), transaction.isFlaggedFraud());
	}

	public void bindTo(PreparedStatement stmt) throws SQLException {
		stmt.setInt(1, step);
		stmt.setString(2, type);
		stmt.setBigDecimal(3, amount);
		stmt.setString(4, originName);
		stmt.setBigDecimal(5, originOldBalance);
		stmt.setBigDecimal(6, originNewBalance);
		stmt.setString(7, destinationName);
		stmt.setBigDecimal(8, destinationOldBalance);
		stmt.setBigDecimal(9, destinationNewBalance);
		stmt.setBoolean(10, isFraud);
		stmt.setBoolean(11, isFlaggedFraud);
	}
}
