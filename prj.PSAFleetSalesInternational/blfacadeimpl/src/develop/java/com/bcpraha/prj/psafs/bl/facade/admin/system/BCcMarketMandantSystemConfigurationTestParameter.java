package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcMarketMandantSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCcMarketMandantSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:26
 */
public class BCcMarketMandantSystemConfigurationTestParameter implements BCiMarketMandantSystemConfigurationTestParameter{

	private final BCcDataId marketId;
	private final BCcDataId systemConfigurationId;
	private final int expectedMarketMandantSystemConfigurationCount;
	private final BCiMarketMandantSystemConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcMarketMandantSystemConfigurationTestParameter}.
	 * @param aMarketId market id
	 * @param aSystemConfigurationId system configuration id
	 * @param aExpectedMarketMandantSystemConfigurationCount expected market mandant system configuration count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcMarketMandantSystemConfigurationTestParameter(
			BCcDataId aMarketId,
			BCcDataId aSystemConfigurationId,
			int aExpectedMarketMandantSystemConfigurationCount,
			BCiMarketMandantSystemConfigurationExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		systemConfigurationId = aSystemConfigurationId;
		expectedMarketMandantSystemConfigurationCount = aExpectedMarketMandantSystemConfigurationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	public BCcDataId getSystemConfigurationId() {
		return systemConfigurationId;
	}

	@Override
	public int getExpectedMarketMandantSystemConfigurationCount() {
		return expectedMarketMandantSystemConfigurationCount;
	}

	@Override
	public BCiMarketMandantSystemConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
