package com.bcpraha.prj.psafs.bl.facade.admin.salesarea;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;

/**
 * <p>
 * Title: {@link BCcSalesAreaTestParameter}
 * </p>
 * <p>
 * Description: Sales Area Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 20:06
 */
public class BCcSalesAreaTestParameter extends BCcCommonTestParameter implements BCiSalesAreaTestParameter {
	private final BCcDataId salesAreaId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCnSalesAreaType salesAreaType;
	private final BCcDataId responsibleUserId;
	private final boolean isDefault;
	private final Integer expectedSalesAreaCount;
	private final int expectedAvailableResponsibleUserCount;
	private final int expectedAvailableDealerSalesAreaCount;
	private final String userSearchPattern;
	private final boolean isAvailableMandantListEmpty;
	private final BCiSalesAreaExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSalesAreaTestParameter}.
	 *  @param aUserTestParameter user test parameter
	 * @param aSalesAreaId sales area id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aSalesAreaType sales area type
	 * @param aResponsibleUserId responsible user id
	 * @param aIsDefault is default
	 * @param aExpectedSalesAreaCount expected Sales Area count
	 * @param aExpectedAvailableResponsibleUserCount expected available responsible user count (for the given market)
	 * @param aExpectedAvailableDealerSalesAreaCount expected available dealer (slave) sales area count
	 * @param aUserSearchPattern pattern to search by
	 * @param aIsAvailableMandantListEmpty available mandant list empty boolean
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSalesAreaTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aSalesAreaId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			BCcDataId aResponsibleUserId,
			boolean aIsDefault,
			int aExpectedSalesAreaCount,
			int aExpectedAvailableResponsibleUserCount,
			int aExpectedAvailableDealerSalesAreaCount,
			String aUserSearchPattern,
			boolean aIsAvailableMandantListEmpty, BCiSalesAreaExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		salesAreaId = aSalesAreaId;
		marketId = aMarketId;
		mandantId = aMandantId;
		responsibleUserId = aResponsibleUserId;
		isDefault = aIsDefault;
		salesAreaType = aSalesAreaType;
		expectedSalesAreaCount = aExpectedSalesAreaCount;
		expectedAvailableResponsibleUserCount = aExpectedAvailableResponsibleUserCount;
		expectedAvailableDealerSalesAreaCount = aExpectedAvailableDealerSalesAreaCount;
		userSearchPattern = aUserSearchPattern;
		isAvailableMandantListEmpty = aIsAvailableMandantListEmpty;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getSalesAreaId() {
		return salesAreaId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCnSalesAreaType getSalesAreaType() {
		return salesAreaType;
	}

	@Override
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	@Override
	public Boolean getIsDefault() {
		return isDefault;
	}

	@Override
	public int getExpectedSalesAreaCount() {
		return expectedSalesAreaCount;
	}

	@Override
	public int getExpectedAvailableResponsibleUserCount() {
		return expectedAvailableResponsibleUserCount;
	}

	@Override
	public int getExpectedAvailableDealerSalesAreaCount() {
		return expectedAvailableDealerSalesAreaCount;
	}

	@Override
	public String getUserSearchPattern() {
		return userSearchPattern;
	}

	@Override
	public boolean isAvailableMandantListEmpty() {
		return isAvailableMandantListEmpty;
	}

	@Override
	public BCiSalesAreaExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
