package com.bcpraha.prj.psafs.bl.facade.protocol.common.parser;

import java.io.InputStream;
import java.util.List;
import java.util.function.Consumer;

/**
 * <p>
 * Title: {@link BCiProtocolCodeParser}
 * </p>
 * <p>
 * Description: BCiProtocolCodeParser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 31.01.2023 11:26
 */
public interface BCiProtocolCodeParser {

	/**
	 * Parses the excel file with the protocol code column and returns the parsed protocol codes
	 *
	 * @param aInputStream the stream representing the excel file
	 * @param aPromoCodeListConsumer the callback with parsed protocol codes
	 * @param aBufferSize the size of the buffer
	 */
	void parse(InputStream aInputStream, Consumer<List<String>> aPromoCodeListConsumer, int aBufferSize);
}
