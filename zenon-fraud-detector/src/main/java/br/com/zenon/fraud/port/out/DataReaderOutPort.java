package br.com.zenon.fraud.port.out;

import java.util.stream.Stream;

import br.com.zenon.fraud.domain.exception.DataReaderException;

public interface DataReaderOutPort<R> {

	Stream<String[]> read() throws DataReaderException;
}
