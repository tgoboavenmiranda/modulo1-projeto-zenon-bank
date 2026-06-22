package br.com.zenon.fraud.adapter.handler;

import java.util.logging.Logger;

import br.com.zenon.fraud.domain.exception.InvalidTransactionException;
import br.com.zenon.fraud.domain.exception.MappingException;
import br.com.zenon.fraud.port.out.ErrorHandlerOutPort;

public class StdErrErrorHandler implements ErrorHandlerOutPort<String[]> {

	private static final Logger LOG = Logger.getLogger(StdErrErrorHandler.class.getName());

	@Override
	public void handle(String[] object, Exception e) {
		String type = resolveType(e);
		LOG.severe("Erro (" + type + "): " + String.join(",", object) + " | " + e.getClass().getSimpleName() + ": "
				+ e.getMessage() + (e.getCause() != null ? " | cause: " + e.getCause() : ""));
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
