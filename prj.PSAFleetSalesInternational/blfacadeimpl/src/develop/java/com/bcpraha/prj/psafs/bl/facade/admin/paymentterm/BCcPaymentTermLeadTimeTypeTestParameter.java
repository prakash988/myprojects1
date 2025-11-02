package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeTestParameter}
 * </p>
 * <p>
 * Description: Payment term lead time type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 17:16
 */
public class BCcPaymentTermLeadTimeTypeTestParameter implements BCiPaymentTermLeadTimeTypeTestParameter {

	private final BCcDataId paymentTermLeadTimeTypeId;
	private final String paymentTermLeadTimeTypeCode;
	private final String paymentTermLeadTimeTypeName;
	private final boolean active;
	private final List<BCcDataId> activeMarketIdList;
	private final int expectedPaymentTermLeadTimeTypeCount;
	private final BCiPaymentTermLeadTimeTypeExpectedExceptions expectedExceptions;

	/**
	 * @param aPaymentTermLeadTimeTypeId ...
	 * @param aPaymentTermLeadTimeTypeCode ...
	 * @param aPaymentTermLeadTimeTypeName ...
	 * @param aActive ...
	 * @param aActiveMarketIdList ...
	 * @param aExpectedPaymentTermLeadTimeTypeCount ...
	 * @param aExpectedExceptions ...
	 */
	public BCcPaymentTermLeadTimeTypeTestParameter(
			BCcDataId aPaymentTermLeadTimeTypeId,
			String aPaymentTermLeadTimeTypeCode,
			String aPaymentTermLeadTimeTypeName,
			boolean aActive,
			List<BCcDataId> aActiveMarketIdList,
			int aExpectedPaymentTermLeadTimeTypeCount,
			BCiPaymentTermLeadTimeTypeExpectedExceptions aExpectedExceptions) {
		paymentTermLeadTimeTypeId = aPaymentTermLeadTimeTypeId;
		paymentTermLeadTimeTypeCode = aPaymentTermLeadTimeTypeCode;
		paymentTermLeadTimeTypeName = aPaymentTermLeadTimeTypeName;
		active = aActive;
		activeMarketIdList = aActiveMarketIdList;
		expectedPaymentTermLeadTimeTypeCount = aExpectedPaymentTermLeadTimeTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the paymentTermLeadTimeTypeId
	 */
	@Override
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	@Override
	public String getPaymentTermLeadTimeTypeCode() {
		return paymentTermLeadTimeTypeCode;
	}

	@Override
	public String getPaymentTermLeadTimeTypeName() {
		return paymentTermLeadTimeTypeName;
	}

	@Override
	public boolean isActive() {
		return active;
	}

	@Override
	public List<BCcDataId> getActiveMarketIdList() {
		return activeMarketIdList;
	}

	@Override
	public int getExpectedPaymentTermLeadTimeTypeCount() {
		return expectedPaymentTermLeadTimeTypeCount;
	}

	@Override
	public BCiPaymentTermLeadTimeTypeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
