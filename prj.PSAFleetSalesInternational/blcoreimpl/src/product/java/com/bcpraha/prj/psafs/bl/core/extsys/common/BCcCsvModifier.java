package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.InputStream;
import java.io.OutputStream;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;

/**
 * <p>
 * Title: {@link BCcCsvModifier}
 * </p>
 * <p>
 * Description: External Common CSV Modifier
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28.12.2021 13:04
 */
public abstract class BCcCsvModifier<T, S extends T> implements BCiCsvModifier {

	@Override
	public void processCsvData(InputStream aInputStream, OutputStream aOutputStream) {
		BCiCsvSerializer<T> csvSerializer = createCsvSerializer();
		BCiCsvParser<T, S> csvParser = createCsvParser();

		int bufferSize = getBufferSize();
		csvParser.parse(aInputStream, bufferSize, aBuffer -> {
			try {
				csvSerializer.serialize(aOutputStream, aBuffer, aRecord -> {
					S record = getDataClass().cast(aRecord);
					modifyData(record);
					return record;
				});
			}
			catch (Exception aException) {
				throw new IllegalStateException(aException);
			}
		});

	}

	protected abstract BCiCsvSerializer<T> createCsvSerializer();

	protected abstract BCiCsvParser<T, S> createCsvParser();

	protected abstract void modifyData(S aData);

	protected abstract Class<T> getMetadataClass();

	protected abstract Class<S> getDataClass();

	protected int getBufferSize() {
		return 500;
	}
}
