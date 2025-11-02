package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcMarketSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCcMarketSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.11.2022 12:24
 */
public class BCcMarketSystemConfigurationTestParameter implements BCiMarketSystemConfigurationTestParameter{

	private final BCcDataId marketId;
	private final int expectedMarketSystemConfigurationCount;
	private final BCiMarketSystemConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcMarketSystemConfigurationTestParameter}.
	 * @param aMarketId market id
	 * @param aExpectedMarketSystemConfigurationCount expected market system configuration count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcMarketSystemConfigurationTestParameter(
			BCcDataId aMarketId,
			int aExpectedMarketSystemConfigurationCount,
			BCiMarketSystemConfigurationExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		expectedMarketSystemConfigurationCount = aExpectedMarketSystemConfigurationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public int getExpectedMarketSystemConfigurationCount() {
		return expectedMarketSystemConfigurationCount;
	}

	@Override
	public BCiMarketSystemConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
