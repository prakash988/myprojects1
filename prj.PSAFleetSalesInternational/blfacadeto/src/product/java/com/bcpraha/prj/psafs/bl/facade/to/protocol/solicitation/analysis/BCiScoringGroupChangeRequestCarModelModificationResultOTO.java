package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupChangeRequestCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: Scoring group change request car model modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 11:16
 */
@PlTO
public interface BCiScoringGroupChangeRequestCarModelModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return current item
	 */
	@ValidTO
	BCiProtocolSolicitationAnalysisCarModelItemOTO getCurrentItem();

	/**
	 * @return scoring group change request execution permission level
	 */
	BCnPermissionLevel getScoringGroupChangeRequestExecutionPermissionLevel();
}
