package br.com.zenon.fraud.adapter.handler;

import br.com.zenon.fraud.domain.exception.InvalidTransactionException;
import br.com.zenon.fraud.domain.exception.MappingException;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;

public class StdErrErrorHandler implements ErrorHandlerOutPort<String[]> {

	@Override
	public void handle(String[] object, Exception e) {
		String type = resolveType(e);
		System.err.println("Erro (" + type + "): " + String.join(",", object) + " | " + e.getClass().getSimpleName()
				+ ": " + e.getMessage() + (e.getCause() != null ? " | cause: " + e.getCause() : ""));
	}

	private String resolveType(Exception e) {
		if (e instanceof MappingException) {
			return "MAPPING";
		}
		if (e instanceof InvalidTransactionException) {
			return "DOMAIN";
		}
		return "UNEXPECTED";
	}
}
