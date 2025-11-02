package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisTestParameter}
 * </p>
 * <p>
 * Description: protocol solicitation analysis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:16
 */
public interface BCiProtocolSolicitationAnalysisTestParameter extends
		BCiExpectedExceptionsProvider<BCiProtocolSolicitationAnalysisExpectedExceptions> {

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	BCcDataId getMarketId();

	/**
	 * Gets mandant id.
	 *
	 * @return the mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * Gets the scoring group id
	 *
	 * @return the scoring group change id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * Gets the scoring group change request id
	 *
	 * @return the scoring group change request id
	 */
	BCcDataId getScoringGroupChangeRequestId();

	/**
	 * Gets expected protocol solicitation analysis car model count.
	 *
	 * @return expected count of protocol solicitation analysis car model
	 */
	Integer getExpectedProtocolSolicitationAnalysisCarModelCount();
}
