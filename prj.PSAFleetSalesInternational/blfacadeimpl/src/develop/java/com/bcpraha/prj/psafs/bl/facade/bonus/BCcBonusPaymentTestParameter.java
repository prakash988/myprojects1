package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentTestParameter}
 * </p>
 * <p>
 * Description: bonus payment test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/12/2022 2:18 PM
 */
public class BCcBonusPaymentTestParameter implements BCiBonusPaymentTestParameter{

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId bonusId;
	private final BCiDataFilterITO<?> dataFilter;
	private final Integer expectedBonusPaymentCount;
	private final BCiBonusPaymentExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcBonusPaymentTestParameter}.
	 *
	 * @param aCustomerId customer identifier
	 * @param aProtocolId protocol identifier
	 * @param aBonusId bonus identifier
	 * @param aDataFilter data filter
	 * @param aExpectedBonusPaymentCount count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBonusPaymentTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter,
			Integer aExpectedBonusPaymentCount,
			BCiBonusPaymentExpectedExceptions aExpectedExceptions) {
		customerId = aCustomerId;
		protocolId = aProtocolId;
		bonusId = aBonusId;
		dataFilter = aDataFilter;
		expectedBonusPaymentCount = aExpectedBonusPaymentCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiBonusPaymentExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getBonusId() {
		return bonusId;
	}

	@Override
	public BCiDataFilterITO<?> getDataFilter() {
		return dataFilter;
	}

	@Override
	public Integer getExpectedBonusPaymentCount() {
		return expectedBonusPaymentCount;
	}
}
