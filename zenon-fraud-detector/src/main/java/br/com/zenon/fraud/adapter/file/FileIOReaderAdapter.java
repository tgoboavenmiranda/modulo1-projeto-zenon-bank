package br.com.zenon.fraud.adapter.file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.stream.Stream;

import br.com.zenon.fraud.domain.exception.DataReaderException;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class FileIOReaderAdapter implements DataReaderOutPort<String[]> {

	private final String delimiter;
	private final String filePath;
	private final boolean skipFirstLine;

	public FileIOReaderAdapter(String filePath) {
		this(filePath, ",", true);
	}

	public FileIOReaderAdapter(String filePath, String delimiter, boolean skipFirstLine) {
		this.filePath = filePath;
		this.delimiter = delimiter;
		this.skipFirstLine = skipFirstLine;
	}

	@Override
	public Stream<String[]> read() throws DataReaderException {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(filePath));

			return reader.lines().skip(skipFirstLine ? 1 : 0).filter(line -> !line.trim().isEmpty())
					.map(line -> line.split(delimiter)).onClose(() -> {
						try {
							reader.close();
						} catch (IOException e) {
							throw new RuntimeException(e);
						}
					});
		} catch (IOException ex) {
			throw new DataReaderException("Error reading file", ex);
		}
	}
}
