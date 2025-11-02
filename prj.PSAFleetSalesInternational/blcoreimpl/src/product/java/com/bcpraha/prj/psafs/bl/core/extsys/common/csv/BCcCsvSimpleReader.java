package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datamng.parser.csv.io.BCiCsvReader;

/**
 * <p>
 * Title: {@link BCcCsvSimpleReader}
 * </p>
 * <p>
 * Description: Simple reader, usable for simple data without any quotes etc.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.01.2023 10:07
 */
public class BCcCsvSimpleReader implements BCiCsvReader, Closeable {

	private final BufferedReader br;
	private final char delimiter;
	private int currentLine = 0;

	/**
	 * @param aReader reader
	 * @param aDelimiter delimiter
	 */
	public BCcCsvSimpleReader(Reader aReader, char aDelimiter) {
		br = new BufferedReader(aReader);
		delimiter = aDelimiter;
	}

	@Override
	public List<List<String>> readAll() throws IOException {
		List<List<String>> result = new ArrayList<>();
		List<String> line;
		while ((line = readNext()) != null) {
			result.add(line);
		}
		return result;
	}

	@Override
	public List<String> readNext() throws IOException {

		String line = br.readLine();
		if (line == null) {
			return null;
		}

		String[] values = StringUtils.splitPreserveAllTokens(line, this.delimiter);
		List<String> valueList = Arrays.asList(values);
		currentLine++;

		return valueList;
	}

	@Override
	public List<String> readHeader() throws IOException {
		if (currentLine != 0) {
			throw new IllegalStateException("Method for reading header has to be used on the header row located in the first row of the file");
		}
		return readNext();
	}

	@Override
	public void close() throws IOException {
		BCsStreamUtils.closeStream(br);
	}
}
