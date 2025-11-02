package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentExportSelectionTestParameter}
 * </p>
 * <p>
 * Description: bonus payment selection test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2022 5:51 PM
 */
public class BCcBonusPaymentExportSelectionTestParameter implements BCiBonusPaymentExportSelectionTestParameter {

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId bonusId;
	private final BCiDataFilterITO<?> dataFilter;
	private final Integer expectedBonusPaymentExportSelectionCount;
	private final BCiBonusPaymentExportSelectionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcBonusPaymentExportSelectionTestParameter}.
	 *
	 * @param aCustomerId customer identifier
	 * @param aProtocolId protocol identifier
	 * @param aBonusId bonus identifier
	 * @param aDataFilter data filter
	 * @param aExpectedBonusPaymentExportSelectionCount count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBonusPaymentExportSelectionTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter,
			Integer aExpectedBonusPaymentExportSelectionCount,
			BCiBonusPaymentExportSelectionExpectedExceptions aExpectedExceptions) {
		customerId = aCustomerId;
		protocolId = aProtocolId;
		bonusId = aBonusId;
		dataFilter = aDataFilter;
		expectedBonusPaymentExportSelectionCount = aExpectedBonusPaymentExportSelectionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiBonusPaymentExportSelectionExpectedExceptions getExpectedExceptions() {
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
	public Integer getExpectedBonusPaymentExportSelectionCount() {
		return expectedBonusPaymentExportSelectionCount;
	}
}
