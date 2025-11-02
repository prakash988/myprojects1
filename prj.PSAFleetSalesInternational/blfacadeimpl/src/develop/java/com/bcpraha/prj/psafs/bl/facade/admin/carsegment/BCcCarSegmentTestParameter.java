package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarSegmentTestParameter}
 * </p>
 * <p>
 * Description: Car segment test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:40
 */
public class BCcCarSegmentTestParameter implements BCiCarSegmentTestParameter {

	private final BCcDataId carSegmentId;
	private final BCcDataId marketId;
	private final String carSegmentName;
	private final String carSegmentNewName;
	private final String carSegmentCode;
	private final String carSegmentNewCode;
	private final int expectedAvailableCarSegmentCount;
	private final BCiCarSegmentExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarSegmentTestParameter}.
	 *
	 * @param aCarSegmentId car segment ID
	 * @param aMarketId the identifier of the market
	 * @param aCarSegmentName car segment name
	 * @param aCarSegmentNewName new car segment name
	 * @param aCarSegmentCode car segment code
	 * @param aCarSegmentNewCode new car segment code
	 * @param aExpectedAvailableCarSegmentCount expected available car segment count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarSegmentTestParameter(
			BCcDataId aCarSegmentId,
			BCcDataId aMarketId,
			String aCarSegmentName,
			String aCarSegmentNewName,
			String aCarSegmentCode,
			String aCarSegmentNewCode,
			int aExpectedAvailableCarSegmentCount,
			BCiCarSegmentExpectedExceptions aExpectedExceptions) {
		carSegmentId = aCarSegmentId;
		marketId = aMarketId;
		carSegmentName = aCarSegmentName;
		carSegmentNewName = aCarSegmentNewName;
		carSegmentCode = aCarSegmentCode;
		carSegmentNewCode = aCarSegmentNewCode;
		expectedAvailableCarSegmentCount = aExpectedAvailableCarSegmentCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarSegmentExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCarSegmentId() {
		return carSegmentId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public String getCarSegmentName() {
		return carSegmentName;
	}

	@Override
	public String getCarSegmentNewName() {
		return carSegmentNewName;
	}

	@Override
	public String getCarSegmentCode() {
		return carSegmentCode;
	}

	@Override
	public String getCarSegmentNewCode() {
		return carSegmentNewCode;
	}

	@Override
	public int getExpectedAvailableCarSegmentCount() {
		return expectedAvailableCarSegmentCount;
	}
}
