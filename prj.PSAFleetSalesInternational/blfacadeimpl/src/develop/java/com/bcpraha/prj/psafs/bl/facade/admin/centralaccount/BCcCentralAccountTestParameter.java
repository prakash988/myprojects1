package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCentralAccountTestParameter}
 * </p>
 * <p>
 * Description: Central account test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:10
 */
public class BCcCentralAccountTestParameter extends BCcCommonTestParameter implements BCiCentralAccountTestParameter {

	private final BCcDataId centralAccountId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final String rrdiNumber;
	private final String searchPattern;
	private final List<BCnProtocolSalesType> protocolSalesTypeList;
	private final Integer expectedAvailableMarketCount;
	private final Integer expectedAvailableMandantCount;
	private final Integer expectedFilterMarketNameCount;
	private final Integer expectedFilterMandantCount;
	private final Integer expectedAvailableFilterProtocolSalesTypeCount;
	private final Integer expectedRrdiNumberCount;
	private final Integer expectedCentralAccountBrowseViewItemCount;
	private final BCiCentralAccountExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aCentralAccountId central account id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aRrdiNumber rrdi Number
	 * @param aSearchPattern search pattern
	 * @param aProtocolSalesTypeList protocol sales type list
	 * @param aExpectedAvailableMarketCount expected count
	 * @param aExpectedAvailableMandantCount expected count
	 * @param aExpectedFilterMarketNameCount expected count
	 * @param aExpectedFilterMandantCount expected count
	 * @param aExpectedAvailableFilterProtocolSalesTypeCount expected count
	 * @param aExpectedRrdiNumberCount expected count
	 * @param aExpectedCentralAccountBrowseViewItemCount item count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCentralAccountTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCentralAccountId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			String aRrdiNumber,
			String aSearchPattern,
			List<BCnProtocolSalesType> aProtocolSalesTypeList,
			Integer aExpectedAvailableMarketCount,
			Integer aExpectedAvailableMandantCount,
			Integer aExpectedFilterMarketNameCount,
			Integer aExpectedFilterMandantCount,
			Integer aExpectedAvailableFilterProtocolSalesTypeCount,
			Integer aExpectedRrdiNumberCount,
			Integer aExpectedCentralAccountBrowseViewItemCount,
			BCiCentralAccountExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		centralAccountId = aCentralAccountId;
		marketId = aMarketId;
		mandantId = aMandantId;
		rrdiNumber = aRrdiNumber;
		searchPattern = aSearchPattern;
		protocolSalesTypeList = aProtocolSalesTypeList;
		expectedAvailableMarketCount = aExpectedAvailableMarketCount;
		expectedAvailableMandantCount = aExpectedAvailableMandantCount;
		expectedFilterMarketNameCount = aExpectedFilterMarketNameCount;
		expectedFilterMandantCount = aExpectedFilterMandantCount;
		expectedAvailableFilterProtocolSalesTypeCount = aExpectedAvailableFilterProtocolSalesTypeCount;
		expectedRrdiNumberCount = aExpectedRrdiNumberCount;
		expectedCentralAccountBrowseViewItemCount = aExpectedCentralAccountBrowseViewItemCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCentralAccountId() {
		return centralAccountId;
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
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public List<BCnProtocolSalesType> getProtocolSalesTypeList() {
		return protocolSalesTypeList;
	}

	@Override
	public Integer getExpectedAvailableMarketCount() {
		return expectedAvailableMarketCount;
	}

	@Override
	public Integer getExpectedAvailableMandantCount() {
		return expectedAvailableMandantCount;
	}

	@Override
	public Integer getExpectedAvailableFilterMarketNameCount() {
		return expectedFilterMarketNameCount;
	}

	@Override
	public Integer getExpectedAvailableFilterMandantCount() {
		return expectedFilterMandantCount;
	}

	@Override
	public Integer getExpectedAvailableFilterProtocolSalesTypeCount() {
		return expectedAvailableFilterProtocolSalesTypeCount;
	}

	@Override
	public Integer getExpectedRrdiNumberCount() {
		return expectedRrdiNumberCount;
	}

	@Override
	public Integer getExpectedCentralAccountBrowseViewItemCount() {
		return expectedCentralAccountBrowseViewItemCount;
	}

	@Override
	public BCiCentralAccountExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
