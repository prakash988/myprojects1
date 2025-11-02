package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalCarBrandTestParameter}
 * </p>
 * <p>
 * Description: External Car brand test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 26-10-2023 08:38
 */
public class BCcExternalCarBrandTestParameter implements BCiExternalCarBrandTestParameter {

	private final BCcDataId carBrandId;
	private final BCcDataId marketId;
	private final String externalCarPoolCarBrandCode;
	private final BCiExternalCarBrandExpectedExceptions expectedExceptions;

	/**
	 * @param aCarBrandId car brand Id
	 * @param aMarketId market ID
	 * @param aExternalCarPoolCarBrandCode External CarPool Car Brand Code
	 * @param aExpectedExceptions ExpectedExceptions for external car brand data
	 */
	public BCcExternalCarBrandTestParameter(
			BCcDataId aCarBrandId, BCcDataId aMarketId,
			String aExternalCarPoolCarBrandCode,
			BCiExternalCarBrandExpectedExceptions aExpectedExceptions) {
		carBrandId = aCarBrandId;
		marketId = aMarketId;
		externalCarPoolCarBrandCode = aExternalCarPoolCarBrandCode;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCarBrandId() {
		return carBrandId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public String getExternalCarPoolCarBrandCode() {
		return externalCarPoolCarBrandCode;
	}

	@Override
	public BCiExternalCarBrandExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
