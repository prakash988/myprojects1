package com.bcpraha.prj.psafs.bl.core.extsys.common.splitter;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.function.Function;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCcExternalOrderedDataSplitter}
 * </p>
 * <p>
 * Description: Data splitter that keeps the order of processed lines
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.07.2021 10:48
 */
public class BCcExternalOrderedDataSplitter<T extends BCiExternalDataType> extends BCcExternalCommonDataSplitter<T>
		implements BCiExternalDataSplitter<T> {

	@Override
	public void parse(
			Function<String, T> aDataTypeResolver,
			InputStream aInputStream,
			String aCharsetName,
			BCiExternalDataProcessorCommand<T> aDataProcessorCommand) throws Exception {

		BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, aCharsetName));
		T processedDataType = null;
		BCcExternalInputData data = null;

		String line = reader.readLine();
		while (line != null) {
			T currentDataType = aDataTypeResolver.apply(line);
			if (currentDataType == null) {
				throw new IllegalStateException("Data type can not be null! +[" + line + "]");
			}
			if (currentDataType.isSupported()) {
				if (currentDataType.equals(processedDataType)) {
					boolean processData = data.append(line);
					if (processData) {
						processData(currentDataType, data, aDataProcessorCommand);
					}
				}
				else {
					if (data != null) {
						processData(processedDataType, data, aDataProcessorCommand);
					}
					data = new BCcExternalInputData(aCharsetName, getBufferSize());
					processedDataType = currentDataType;
					data.append(line);
				}
			}

			line = reader.readLine();
		}
		processData(processedDataType, data, aDataProcessorCommand);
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
