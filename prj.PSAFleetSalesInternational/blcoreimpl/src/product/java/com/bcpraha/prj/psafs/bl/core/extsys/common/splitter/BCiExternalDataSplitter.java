package com.bcpraha.prj.psafs.bl.core.extsys.common.splitter;

import java.io.InputStream;
import java.util.function.Function;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCiExternalDataSplitter}
 * </p>
 * <p>
 * Description: External data splitter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.10.2020 12:14
 */
public interface BCiExternalDataSplitter<T extends BCiExternalDataType> {

	/**
	 * Parses the input stream
	 *
	 * @param aDataTypeResolver supported data types
	 * @param aInputStream the input stream
	 * @param aCharsetName the char set
	 * @param aDataProcessorCommand the data processor command
	 * @throws Exception the exception
	 */
	void parse(
			Function<String, T> aDataTypeResolver,
			InputStream aInputStream,
			String aCharsetName,
			BCiExternalDataProcessorCommand<T> aDataProcessorCommand) throws Exception;

	/**
	 * @return buffer size
	 */
	int getBufferSize();

	/**
	 * @param aBufferSize buffer size
	 */
	void setBufferSize(int aBufferSize);

	interface BCiExternalDataProcessorCommand<T extends BCiExternalDataType> {

		/**
		 * @param aDataType the type of the external data
		 * @param aInputStream the input stream
		 */
		void processData(T aDataType, InputStream aInputStream);

	}

}
