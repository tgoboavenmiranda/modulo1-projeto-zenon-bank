package br.com.zenon.fraud.adapter.config;

public final class EnvConfig {

	public static int getInt(String key) {
		String value = getString(key);
		try {
			return Integer.parseInt(value);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid integer for property: " + key + " = " + value, e);
		}
	}

	public static String getString(String key) {
		String value = System.getenv(key);
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException("Missing property: " + key);
		}
		return value;
	}

	private EnvConfig() {
	}
}
