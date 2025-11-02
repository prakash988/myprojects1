package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisFilterITO}
 * </p>
 * <p>
 * Description: The protocol solicitation analysis filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.11.2023 23:20
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisFilterITO extends BCiInputDataObject {

	/**
	 * @return the market id
	 */
	@NotNull
	BCcDataId getMarketId();

	/**
	 * @return the mandant id
	 */
	@NotNull
	BCcDataId getMandantId();

	/**
	 * @return the scoring group id
	 */
	@NotNull
	BCcDataId getScoringGroupId();

	/**
	 * @return scoring group change request id
	 */
	BCcDataId getScoringGroupChangeRequestId();

}
