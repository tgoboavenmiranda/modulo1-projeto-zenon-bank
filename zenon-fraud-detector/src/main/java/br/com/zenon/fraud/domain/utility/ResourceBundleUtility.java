package br.com.zenon.fraud.domain.utility;

import java.util.Locale;
import java.util.ResourceBundle;

public final class ResourceBundleUtility {

	private static final String BASE_NAME = "report";

	public static String getMessage(String key, Locale locale) {
		ResourceBundle bundle = ResourceBundle.getBundle(BASE_NAME, locale);
		return bundle.getString(key);
	}

	private ResourceBundleUtility() {
	}
}
