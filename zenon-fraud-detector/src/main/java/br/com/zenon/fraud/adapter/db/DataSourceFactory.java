package br.com.zenon.fraud.adapter.db;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import br.com.zenon.fraud.adapter.config.EnvConfig;

public class DataSourceFactory {

	private static final HikariDataSource dataSource = create();

	public static DataSource getDataSource() {
		return dataSource;
	}

	private static HikariDataSource create() {
		HikariConfig config = new HikariConfig();

		String host = EnvConfig.getString("DB_HOST");
		String port = EnvConfig.getString("DB_PORT");
		String db = EnvConfig.getString("MYSQL_DATABASE");
		String user = EnvConfig.getString("DB_USER");
		String pass = EnvConfig.getString("DB_PASSWORD");

		String url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC", host, port, db);

		config.setJdbcUrl(url);
		config.setUsername(user);
		config.setPassword(pass);

		config.setMaximumPoolSize(EnvConfig.getInt("POOL_MAX_SIZE"));
		config.setMinimumIdle(EnvConfig.getInt("POOL_MIN_IDLE"));
		config.setIdleTimeout(EnvConfig.getInt("POOL_IDLE_TIMEOUT"));
		config.setConnectionTimeout(EnvConfig.getInt("POOL_CONNECTION_TIMEOUT"));
		config.setMaxLifetime(EnvConfig.getInt("POOL_MAX_LIFETIME"));

		config.setPoolName("zenon-fraud-detector-pool");
		return new HikariDataSource(config);
	}

	private DataSourceFactory() {
	}
}
