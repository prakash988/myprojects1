package com.bcpraha.prj.psafs.bl.core.extsys.common.splitter;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCcExternalDataSplitter}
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
 * @date 02.10.2020 12:18
 */
public class BCcExternalDataSplitter<T extends BCiExternalDataType> extends BCcExternalCommonDataSplitter<T>
		implements BCiExternalDataSplitter<T> {

	@Override
	public void parse(
			Function<String, T> aDataTypeResolver,
			InputStream aInputStream,
			String aCharsetName,
			BCiExternalDataProcessorCommand<T> aDataProcessorCommand) throws Exception {

		BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, aCharsetName));
		Map<T, BCcExternalInputData> externalDataMap = new HashMap<>();
		int bufferSize = getBufferSize();

		String line = reader.readLine();
		while (line != null) {
			T externalDataType = aDataTypeResolver.apply(line);
			if (externalDataType == null) {
				throw new IllegalStateException("Data type can not be null! +[" + line + "]");
			}
			if (externalDataType.isSupported()) {
				BCcExternalInputData externalData = externalDataMap.get(externalDataType);
				if (externalData == null) {
					externalData = new BCcExternalInputData(aCharsetName, bufferSize);
					externalDataMap.put(externalDataType, externalData);
				}
				boolean processData = externalData.append(line);
				if (processData) {
					processData(externalDataType, externalData, aDataProcessorCommand);
				}
			}

			line = reader.readLine();
		}

		for (Map.Entry<T, BCcExternalInputData> externalDataEntry : externalDataMap.entrySet()) {
			processData(externalDataEntry.getKey(), externalDataEntry.getValue(), aDataProcessorCommand);
		}
	}

	/**
	 * Processes the data for the certain data type
	 *
	 * @param aDataType the data type
	 * @param aData the data for processing
	 * @param aDataProcessorCommand the command
	 * @throws Exception the exception
	 */
	private void processData(
			T aDataType,
			BCcExternalInputData aData,
			BCiExternalDataProcessorCommand<T> aDataProcessorCommand) throws Exception {
		if (aDataProcessorCommand != null) {
			InputStream inputStream = aData.getInputStream();
			aDataProcessorCommand.processData(aDataType, inputStream);
		}
		aData.clear();
	}

}
