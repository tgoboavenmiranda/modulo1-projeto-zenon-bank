package br.com.zenon.fraud.adapter.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import br.com.zenon.fraud.domain.exception.DataReaderException;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class FileNIOReaderAdapter implements DataReaderOutPort<String[]> {

	private final Path filePath;
	private final String delimiter;
	private final boolean skipFirstLine;

	public FileNIOReaderAdapter(Path filePath, String delimiter, boolean skipFirstLine) {
		this.filePath = filePath;
		this.delimiter = delimiter;
		this.skipFirstLine = skipFirstLine;
	}

	public FileNIOReaderAdapter(String filePath) {
		this(Path.of(filePath), ",", true);
	}

	@Override
	public Stream<String[]> read() throws DataReaderException {
		try {
			Stream<String> lines = Files.lines(filePath);
			return lines.skip(skipFirstLine ? 1 : 0).filter(line -> !line.trim().isEmpty())
					.map(line -> line.split(delimiter)).onClose(lines::close);
		} catch (IOException e) {
			throw new DataReaderException("Error reading file using NIO", e);
		}
	}
}
