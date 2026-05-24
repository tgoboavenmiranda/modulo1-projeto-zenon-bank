package br.com.zenon.fraud.adapter.file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import br.com.zenon.fraud.domain.exception.DataReaderException;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class FileIOCsvReaderAdapter implements DataReaderOutPort<String[]> {

	private final String delimiter;
	private final String filePath;
	private final boolean skipFirstLine;

	public FileIOCsvReaderAdapter(String filePath) {
		this(filePath, ",", true);
	}

	public FileIOCsvReaderAdapter(String filePath, String delimiter, boolean skipFirstLine) {
		this.filePath = filePath;
		this.delimiter = delimiter;
		this.skipFirstLine = skipFirstLine;
	}

	@Override
	public List<String[]> read() throws DataReaderException {
		return read(Integer.MAX_VALUE);
	}

	@Override
	public List<String[]> read(int limit) throws DataReaderException {
		List<String[]> result = new ArrayList<>();

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

			String line;
			boolean firstLine = true;

			while ((line = reader.readLine()) != null && result.size() < limit) {

				if (firstLine && skipFirstLine) {
					firstLine = false;
					continue;
				}

				if (line.trim().isEmpty()) {
					continue;
				}

				result.add(line.split(delimiter));
				firstLine = false;
			}

		} catch (IOException ex) {
			throw new DataReaderException("Error reading file", ex);
		}
		return result;
	}
}
