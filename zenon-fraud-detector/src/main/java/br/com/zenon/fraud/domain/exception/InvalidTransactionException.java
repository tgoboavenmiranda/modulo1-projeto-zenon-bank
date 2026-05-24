package br.com.zenon.fraud.domain.exception;

public class InvalidTransactionException extends RuntimeException {

	public InvalidTransactionException(String message, Object... args) {
		super(String.format(message, args));
	}
}
