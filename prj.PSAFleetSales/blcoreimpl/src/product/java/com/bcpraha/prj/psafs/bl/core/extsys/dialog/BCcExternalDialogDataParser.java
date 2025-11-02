package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * <p>
 * Title: {@link BCcExternalDialogDataParser}
 * </p>
 * <p>
 * Description: The external Dialog data parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 11. 2015 21:48:58
 */
public class BCcExternalDialogDataParser {

	private static final int BUFFER_THRESHOLD = 200;

	/**
	 * Parses the input stream
	 *
	 * @param aInputStream the input stream
	 * @param aCharsetName the char set
	 * @param aDataProcessorCommand the data processor command
	 * @throws Exception the exception
	 */
	public void parse(InputStream aInputStream, String aCharsetName, BCiExternalDialogDataProcessorCommand aDataProcessorCommand)
			throws Exception {
		BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, aCharsetName));

		Map<BCnExternalDialogDataType, BCcExternalDialogData> externalDialogDataMap = new HashMap<>();

		String line = reader.readLine();
		while (line != null) {

			BCnExternalDialogDataType externalDialogDataType = resolveExternalDialogDataType(line);
			BCcExternalDialogData externalDialogData = externalDialogDataMap.get(externalDialogDataType);
			if (externalDialogData == null) {
				externalDialogData = new BCcExternalDialogData(aCharsetName, BUFFER_THRESHOLD);
				externalDialogDataMap.put(externalDialogDataType, externalDialogData);
			}
			boolean processData = externalDialogData.append(line);
			if (processData) {
				processData(externalDialogDataType, externalDialogData, aDataProcessorCommand);
			}

			line = reader.readLine();
		}

		for (Entry<BCnExternalDialogDataType, BCcExternalDialogData> externalDialogDataEntry : externalDialogDataMap.entrySet()) {
			processData(externalDialogDataEntry.getKey(), externalDialogDataEntry.getValue(), aDataProcessorCommand);
		}
	}

	/**
	 * Resolves the type of the external Dialog data
	 *
	 * @param aLine the line in the data file
	 * @return the type of the external Dialog data
	 */
	private BCnExternalDialogDataType resolveExternalDialogDataType(String aLine) {
		for (BCnExternalDialogDataType dataType : BCnExternalDialogDataType.values()) {
			if (aLine.startsWith(dataType.getItemCode())) {
				return dataType;
			}
		}

		throw new IllegalStateException("Unknown external Dialog data type [" + aLine.substring(0, 7) + "]!");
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
			BCnExternalDialogDataType aDataType,
			BCcExternalDialogData aData,
			BCiExternalDialogDataProcessorCommand aDataProcessorCommand) throws Exception {
		if (aDataProcessorCommand != null) {
			InputStream inputStream = aData.getInputStream();
			aDataProcessorCommand.processData(aDataType, inputStream);
		}
		aData.clear();
	}

	private static class BCcExternalDialogData {

		private ByteArrayOutputStream stream;
		private BufferedWriter writer;
		private int lineCount;
		private final String charsetName;
		private final int maxLineCount;

		/**
		 * Constructs {@link BCcExternalDialogData}
		 *
		 * @param aCharsetName the name of the char set
		 * @param aMaxLineCount the maximal number of lines
		 * @throws Exception the exception
		 */
		BCcExternalDialogData(String aCharsetName, int aMaxLineCount) throws Exception {
			lineCount = 0;
			maxLineCount = aMaxLineCount;
			charsetName = aCharsetName;
			createStream();
		}

		/**
		 * Appends new line
		 *
		 * @param aLine the data
		 * @return <code>true</code> if the buffer is full
		 * @throws IOException the exception
		 */
		public boolean append(String aLine) throws IOException {
			writer.write(aLine);
			writer.newLine();
			lineCount++;

			return lineCount >= maxLineCount;
		}

		/**
		 * Clear the data buffer
		 *
		 * @throws Exception the exception
		 */
		public void clear() throws Exception {
			lineCount = 0;
			createStream();
		}

		/**
		 * Gets the input stream
		 *
		 * @return the input stream
		 * @throws IOException the exception
		 */
		public InputStream getInputStream() throws IOException {
			writer.flush();
			return new ByteArrayInputStream(stream.toByteArray());
		}

		private void createStream() throws Exception {
			stream = new ByteArrayOutputStream();
			writer = new BufferedWriter(new OutputStreamWriter(stream, charsetName));
		}

	}

	public interface BCiExternalDialogDataProcessorCommand {

		/**
		 * @param aDataType the type of the external data
		 * @param aInputStream the input stream
		 */
		void processData(BCnExternalDialogDataType aDataType, InputStream aInputStream);

	}

}
