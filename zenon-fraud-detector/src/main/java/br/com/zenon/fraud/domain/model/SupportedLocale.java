package br.com.zenon.fraud.domain.model;

import java.util.Locale;

public enum SupportedLocale {
	PT_BR(Locale.of("pt", "BR")), EN_US(Locale.US);

	private final Locale locale;

	SupportedLocale(Locale locale) {
		this.locale = locale;
	}

	public Locale getLocale() {
		return locale;
	}

	public static SupportedLocale from(String value) {
		if (value == null || value.isBlank()) {
			return PT_BR;
		}

		return switch (value.toLowerCase()) {
			case "pt", "pt-br" -> PT_BR;
			case "en", "en-us" -> EN_US;
			default -> throw new IllegalArgumentException("Locale inválido. Use: pt-BR ou en-US");
		};
	}
}
