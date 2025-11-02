package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyTestParameter}
 * </p>
 * <p>
 * Description: profitability study test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:51 AM
 */
public class BCcProfitabilityStudyTestParameter implements BCiProfitabilityStudyTestParameter {

	private final BCcDataId protocolId;
	private final BCcDataId protocolRequestId;
	private final BCcDataId profitabilityStudyId;
	private final BCiProfitabilityStudyExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolId protocol ID
	 * @param aProtocolRequestId protocol request ID
	 * @param aProfitabilityStudyId profitability study id
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProfitabilityStudyTestParameter(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCiProfitabilityStudyExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		protocolRequestId = aProtocolRequestId;
		profitabilityStudyId = aProfitabilityStudyId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getProfitabilityStudyId() {
		return profitabilityStudyId;
	}

	@Override
	public BCiProfitabilityStudyExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
