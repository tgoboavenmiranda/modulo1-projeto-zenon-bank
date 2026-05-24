package br.com.zenon.fraud.port.out;

import java.util.List;

public interface DataReaderOutPort<T> {

	List<T> read();

	List<T> read(int limit);
}
