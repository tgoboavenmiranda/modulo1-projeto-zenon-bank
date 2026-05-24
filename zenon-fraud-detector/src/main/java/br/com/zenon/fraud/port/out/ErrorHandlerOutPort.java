package br.com.zenon.fraud.port.out;

public interface ErrorHandlerOutPort<O> {

	void handle(O object, Exception e);
}
