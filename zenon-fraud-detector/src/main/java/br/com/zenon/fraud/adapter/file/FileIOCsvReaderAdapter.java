package br.com.zenon.fraud.adapter.file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.port.out.DataReaderOutPort;

public class FileIOCsvReaderAdapter<T> implements DataReaderOutPort<T> {

	private final Mapper<String[], T> parser;
	private final String delimiter;
	private final String filePath;
	private final boolean skipFirstLine;

	public FileIOCsvReaderAdapter(String filePath, Mapper<String[], T> parser) {
		this(filePath, parser, ",", true);
	}

	public FileIOCsvReaderAdapter(String filePath, Mapper<String[], T> parser, String delimiter,
			boolean skipFirstLine) {
		this.filePath = filePath;
		this.parser = parser;
		this.delimiter = delimiter;
		this.skipFirstLine = skipFirstLine;
	}

	@Override
	public List<T> read() {
		return read(Integer.MAX_VALUE);
	}

	@Override
	public List<T> read(int limit) {

		List<T> result = new ArrayList<>();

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

				String[] columns = line.split(delimiter);

				result.add(parser.map(columns));

				firstLine = false;
			}

		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		return result;
	}
}
