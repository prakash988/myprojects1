package com.bcpraha.prj.psafs.bl.core.extsys.common.splitter;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCcExternalCommonDataSplitter}
 * </p>
 * <p>
 * Description: Data splitter that keeps the order of process lines
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.08.2021 16:45
 */
public abstract class BCcExternalCommonDataSplitter<T extends BCiExternalDataType> implements BCiExternalDataSplitter<T> {

	private int bufferSize = 100;

	/**
	 * @return the bufferSize
	 */
	@Override
	public int getBufferSize() {
		return bufferSize;
	}

	/**
	 * @param aBufferSize the bufferSize
	 */
	@Override
	public void setBufferSize(int aBufferSize) {
		bufferSize = aBufferSize;
	}

	protected static class BCcExternalInputData {

		private ByteArrayOutputStream stream;
		private BufferedWriter writer;
		private int lineCount;
		private final String charsetName;
		private final int maxLineCount;

		/**
		 * @param aCharsetName the name of the char set
		 * @param aMaxLineCount the maximal number of lines
		 * @throws Exception the exception
		 */
		BCcExternalInputData(String aCharsetName, int aMaxLineCount) throws Exception {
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

}
