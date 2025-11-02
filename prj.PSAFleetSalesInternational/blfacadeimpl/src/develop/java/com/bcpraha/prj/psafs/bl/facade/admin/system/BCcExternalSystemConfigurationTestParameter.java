package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcExternalSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCcExternalSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 9:38
 */
public class BCcExternalSystemConfigurationTestParameter implements BCiExternalSystemConfigurationTestParameter{

	private final BCcDataId marketId;
	private final BCcDataId externalSystemConfigurationId;
	private final int expectedExternalSystemConfigurationCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcExternalSystemConfigurationTestParameter}.
	 * @param aMarketId market id
	 * @param aExternalSystemConfigurationId external system configuration id
	 * @param aExpectedExternalSystemConfigurationCount expected external system configuration count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcExternalSystemConfigurationTestParameter(
			BCcDataId aMarketId,
			BCcDataId aExternalSystemConfigurationId,
			int aExpectedExternalSystemConfigurationCount,
			BCiExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		externalSystemConfigurationId = aExternalSystemConfigurationId;
		expectedExternalSystemConfigurationCount = aExpectedExternalSystemConfigurationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	public BCcDataId getExternalSystemConfigurationId() {
		return externalSystemConfigurationId;
	}

	@Override
	public int getExpectedExternalSystemConfigurationCount() {
		return expectedExternalSystemConfigurationCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
