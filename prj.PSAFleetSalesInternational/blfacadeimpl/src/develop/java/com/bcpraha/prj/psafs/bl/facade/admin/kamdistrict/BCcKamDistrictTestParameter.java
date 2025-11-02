package com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcKamDistrictTestParameter}
 * </p>
 * <p>
 * Description: KAM district test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23/12/2020 19:51
 */
public class BCcKamDistrictTestParameter extends BCcCommonTestParameter implements BCiKamDistrictTestParameter {
	private final BCcDataId kamDistrictId;
	private final String kamDistrictName;
	private final BCcDataId marketId;
	private final BCcDataId responsibleUserId;
	private final Integer expectedKamDistrictCount;
	private final int expectedAvailableResponsibleUserCount;
	private final String userSearchPattern;
	private final BCiKamDistrictExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcKamDistrictTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aKamDistrictId KAM district id
	 * @param aKamDistrictName KAM district name
	 * @param aMarketId market id
	 * @param aResponsibleUserId responsible user id
	 * @param aExpectedKamDistrictCount expected KAM district count
	 * @param aExpectedAvailableResponsibleUserCount expected available responsible user count (for the given market)
	 * @param aUserSearchPattern pattern to search by
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcKamDistrictTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aKamDistrictId,
			String aKamDistrictName,
			BCcDataId aMarketId,
			BCcDataId aResponsibleUserId,
			int aExpectedKamDistrictCount,
			int aExpectedAvailableResponsibleUserCount,
			String aUserSearchPattern,
			BCiKamDistrictExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		kamDistrictId = aKamDistrictId;
		kamDistrictName = aKamDistrictName;
		marketId = aMarketId;
		responsibleUserId = aResponsibleUserId;
		expectedKamDistrictCount = aExpectedKamDistrictCount;
		expectedAvailableResponsibleUserCount = aExpectedAvailableResponsibleUserCount;
		userSearchPattern = aUserSearchPattern;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getKamDistrictId() {
		return kamDistrictId;
	}

	@Override
	public String getKamDistrictName() {
		return kamDistrictName;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	@Override
	public int getExpectedKamDistrictCount() {
		return expectedKamDistrictCount;
	}

	@Override
	public int getExpectedAvailableResponsibleUserCount() {
		return expectedAvailableResponsibleUserCount;
	}

	@Override
	public String getUserSearchPattern() {
		return userSearchPattern;
	}

	@Override
	public BCiKamDistrictExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
