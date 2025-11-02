package com.bcpraha.prj.sdbp.bl.facade.car.parser;

import java.io.InputStream;
import java.util.List;
import java.util.function.Consumer;

/**
 * <p>
 * Title: {@link BCiCarCommissionNumberAndYearParser}
 * </p>
 * <p>
 * Description: Car Commission Number and Year Parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24/01/2022 7:16 PM
 */
public interface BCiCarCommissionNumberAndYearParser {

	/**
	 * @param aInputStream input stream
	 * @param aCommissionNumberAndYearPairConsumer consumer of the commission number and year pair
	 * @param aBufferSize buffer size
	 */
	void parse(
			InputStream aInputStream,
			Consumer<List<BCiCommissionNumberAndYearPair>> aCommissionNumberAndYearPairConsumer,
			int aBufferSize);

	interface BCiCommissionNumberAndYearPair {

		/**
		 * @return the commissionNumber
		 */
		String getCommissionNumber();

		/**
		 * @return the commissionYear
		 */
		Integer getCommissionYear();
	}
}
