package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.bcpraha.common.util.datamng.parser.BCiDataReader;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCiCsvReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCiCsvMappingStrategy;

/**
 * <p>
 * Title: {@link BCcPsafsCsvParser}
 * </p>
 * <p>
 * Description: PSAFS CSV parser. This functionality should be moved to lib, after that the class can be removed
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.01.2023 9:36
 */
public class BCcPsafsCsvParser<S, T extends S> extends BCcCsvParser<S, T> {

	private final Map<Class<?>, BCiCsvReaderCreator<?>> csvReaderCreatorMap = new HashMap<>();

	/**
	 * @param aMapper mapper
	 */
	public BCcPsafsCsvParser(BCiCsvMappingStrategy<T> aMapper) {
		super(aMapper);
	}

	@Override
	protected Supplier<BCiDataReader<String>> getReaderCreator(InputStream aInputStream) {
		return super.getReaderCreator(aInputStream);
	}

	/**
	 * @param aClass class
	 * @param aCsvReaderCreator csv reader creator
	 * @param <T> csv reader type
	 */
	public <T extends BCiCsvReader> void registerCsvReaderCreator(Class<T> aClass, BCiCsvReaderCreator<T> aCsvReaderCreator) {
		csvReaderCreatorMap.put(aClass, aCsvReaderCreator);
	}

	@Override
	protected BCiCsvReader createReader(
			InputStream aInputStream,
			Charset aCharset,
			Character aDelimiter,
			Class<? extends BCiCsvReader> aReaderClass) {

		if (csvReaderCreatorMap != null) {
			BCiCsvReaderCreator<?> csvReaderCreator = csvReaderCreatorMap.get(aReaderClass);
			if (csvReaderCreator != null) {
				BCiCsvReader reader = csvReaderCreator.createReader(aInputStream, aCharset, aDelimiter);
				return reader;
			}
		}

		return super.createReader(aInputStream, aCharset, aDelimiter, aReaderClass);
	}

	public interface BCiCsvReaderCreator<T extends BCiCsvReader> {

		/**
		 * @param aInputStream input stream
		 * @param aCharset charset
		 * @param aDelimiter delimiter
		 * @return reader
		 */
		T createReader(InputStream aInputStream, Charset aCharset, Character aDelimiter);

	}

}
