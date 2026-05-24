package br.com.zenon.fraud.port.out;

import java.util.List;

import br.com.zenon.fraud.domain.exception.DataReaderException;

public interface DataReaderOutPort<R> {

	List<R> read() throws DataReaderException;

	List<R> read(int limit) throws DataReaderException;
}
