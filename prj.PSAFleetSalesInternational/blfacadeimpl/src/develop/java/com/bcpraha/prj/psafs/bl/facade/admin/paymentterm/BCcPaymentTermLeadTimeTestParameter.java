package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTestParameter}
 * </p>
 * <p>
 * Description: Payment term lead time test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 17:22
 */
public class BCcPaymentTermLeadTimeTestParameter implements BCiPaymentTermLeadTimeTestParameter {

	private final BCcDataId paymentTermLeadTimeId;
	private final String paymentTermLeadTimeCode;
	private final Integer leadTimeInDays;
	private final boolean active;
	private final List<BCcDataId> activeMarketIdList;
	private final int expectedPaymentTermLeadTimeCount;
	private final BCiPaymentTermLeadTimeExpectedExceptions expectedExceptions;

	/**
	 * @param aPaymentTermLeadTimeId ...
	 * @param aPaymentTermLeadTimeCode ...
	 * @param aLeadTimeInDays ...
	 * @param aActive ...
	 * @param aActiveMarketIdList ...
	 * @param aExpectedPaymentTermLeadTimeCount ...
	 * @param aExpectedExceptions ...
	 */
	public BCcPaymentTermLeadTimeTestParameter(
			BCcDataId aPaymentTermLeadTimeId,
			String aPaymentTermLeadTimeCode,
			Integer aLeadTimeInDays,
			boolean aActive,
			List<BCcDataId> aActiveMarketIdList,
			int aExpectedPaymentTermLeadTimeCount,
			BCiPaymentTermLeadTimeExpectedExceptions aExpectedExceptions) {
		paymentTermLeadTimeId = aPaymentTermLeadTimeId;
		paymentTermLeadTimeCode = aPaymentTermLeadTimeCode;
		leadTimeInDays = aLeadTimeInDays;
		active = aActive;
		activeMarketIdList = aActiveMarketIdList;
		expectedPaymentTermLeadTimeCount = aExpectedPaymentTermLeadTimeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getPaymentTermLeadTimeId() {
		return paymentTermLeadTimeId;
	}

	@Override
	public String getPaymentTermLeadTimeCode() {
		return paymentTermLeadTimeCode;
	}

	@Override
	public Integer getLeadTimeInDays() {
		return leadTimeInDays;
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
	public int getExpectedPaymentTermLeadTimeCount() {
		return expectedPaymentTermLeadTimeCount;
	}

	@Override
	public BCiPaymentTermLeadTimeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
