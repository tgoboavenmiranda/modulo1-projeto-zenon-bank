package br.com.zenon.fraud.adapter.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import javax.sql.DataSource;

import br.com.zenon.fraud.adapter.model.TransactionParams;
import br.com.zenon.fraud.adapter.model.TransactionRow;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.port.out.TransactionOutRepository;

public class TransactionSQLRepository implements TransactionOutRepository {

	private static final Logger LOG = Logger.getLogger(TransactionSQLRepository.class.getName());

	private static final String INSERT_QUERY = """
			INSERT INTO TRANSACTIONS (STEP, TRANSACTION_TYPE, AMOUNT, NAME_ORIG, OLD_BALANCE_ORG, NEW_BALANCE_ORIG,
				NAME_DEST, OLD_BALANCE_DEST, NEW_BALANCE_DEST, IS_FRAUD, IS_FLAGGED_FRAUD)
			VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			""";

	private static final String FIND_BY_NAME_QUERY = """
			SELECT STEP, TRANSACTION_TYPE, AMOUNT, NAME_ORIG, OLD_BALANCE_ORG, NEW_BALANCE_ORIG,
				NAME_DEST, OLD_BALANCE_DEST, NEW_BALANCE_DEST, IS_FRAUD, IS_FLAGGED_FRAUD
			FROM TRANSACTIONS
			WHERE NAME_ORIG = ?
			""";

	private final DataSource dataSource;

	public TransactionSQLRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	@Override
	public Optional<Transaction> findByCustomerName(String name) throws RuntimeException {
		LOG.fine("Buscando transação para: " + name);
		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(FIND_BY_NAME_QUERY)) {

			stmt.setString(1, name);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					Transaction transaction = TransactionRow.from(rs).toTransaction();
					LOG.fine("Transação encontrada: " + name);
					return Optional.of(transaction);
				}
			}
		} catch (SQLException e) {
			LOG.severe("Erro ao buscar transação: " + e.getMessage());
			throw new RuntimeException("Erro ao buscar transação: " + e.getMessage(), e);
		}
		LOG.fine("Nenhuma transação encontrada para: " + name);
		return Optional.empty();
	}

	@Override
	public void save(Transaction transaction) throws RuntimeException {
		LOG.fine("Salvando transação: " + transaction.origin().name());
		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(INSERT_QUERY)) {

			TransactionParams.from(transaction).bindTo(stmt);
			stmt.executeUpdate();

			LOG.fine("Transação salva com sucesso: " + transaction.origin().name());
		} catch (SQLException e) {
			LOG.severe("Erro ao salvar transação: " + e.getMessage());
			throw new RuntimeException("Erro ao salvar transação: " + e.getMessage(), e);
		}
	}

	@Override
	public int saveBatch(List<Transaction> transactions) throws RuntimeException {
		LOG.info("Iniciando inserção em batch de " + transactions.size() + " transações");

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(INSERT_QUERY)) {

			conn.setAutoCommit(false);

			for (Transaction transaction : transactions) {
				TransactionParams.from(transaction).bindTo(stmt);
				stmt.addBatch();
			}

			int[] batchResults = stmt.executeBatch();
			conn.commit();

			LOG.info("Batch executado com sucesso: " + batchResults.length + " transações inseridas");
			return batchResults.length;
		} catch (SQLException e) {
			LOG.severe("Erro ao executar batch: " + e.getMessage());
			throw new RuntimeException("Erro ao executar batch: " + e.getMessage(), e);
		}
	}
}
