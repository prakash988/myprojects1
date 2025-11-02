package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;

/**
 * <p>
 * Title: {@link BCcCustomerReportTestParameter}
 * </p>
 * <p>
 * Description: customer report test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2021 10:27
 */
public class BCcCustomerReportTestParameter implements BCiCustomerReportTestParameter {

	private final List<BCnCustomerReportPart> customerReportPartList;
	private final BCnCustomerReportType customerReportType;
	private final BCcDataId leaserCustomerId;
	private final BCcDataId languageId;
	private final List<BCcDataId> protocolIdList;
	private final List<BCcDataId> bonusIdList;
	private final BCiCustomerReportExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerReportPartList report part list
	 * @param aCustomerReportType report type
	 * @param aLeaserCustomerId leaser customer
	 * @param aLanguageId language id
	 * @param aProtocolIdList protocol id list
	 * @param aBonusIdList bonus id list
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerReportTestParameter(
			List<BCnCustomerReportPart> aCustomerReportPartList,
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			BCcDataId aLanguageId,
			List<BCcDataId> aProtocolIdList,
			List<BCcDataId> aBonusIdList,
			BCiCustomerReportExpectedExceptions aExpectedExceptions) {
		customerReportPartList = aCustomerReportPartList;
		customerReportType = aCustomerReportType;
		leaserCustomerId = aLeaserCustomerId;
		languageId = aLanguageId;
		protocolIdList = aProtocolIdList;
		bonusIdList = aBonusIdList;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public List<BCnCustomerReportPart> getCustomerReportPartList() {
		return customerReportPartList;
	}

	@Override
	public BCnCustomerReportType getCustomerReportType() {
		return customerReportType;
	}

	@Override
	public BCcDataId getLeaserCustomerId() {
		return leaserCustomerId;
	}

	@Override
	public BCcDataId getLanguageId() {
		return languageId;
	}

	@Override
	public List<BCcDataId> getProtocolIdList() {
		return protocolIdList;
	}

	@Override
	public List<BCcDataId> getBonusIdList() {
		return bonusIdList;
	}

	@Override
	public BCiCustomerReportExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
