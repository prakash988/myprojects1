package com.bcpraha.prj.sdbp.bl.facade.car.parser;

import java.io.InputStream;
import java.util.List;
import java.util.function.Consumer;

/**
 * <p>
 * Title: {@link BCiCarVinParser}
 * </p>
 * <p>
 * Description: car vin parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/24/2021 2:37 PM
 */
public interface BCiCarVinParser {

	/**
	 * Parses the excel file with the VIN code column and returns the parsed VIN codes
	 *
	 * @param aInputStream the stream representing the excel file
	 * @param aVinListConsumer the callback with parsed VIN codes
	 * @param aBufferSize the size of the buffer
	 */
	void parse(InputStream aInputStream, Consumer<List<String>> aVinListConsumer, int aBufferSize);

}
