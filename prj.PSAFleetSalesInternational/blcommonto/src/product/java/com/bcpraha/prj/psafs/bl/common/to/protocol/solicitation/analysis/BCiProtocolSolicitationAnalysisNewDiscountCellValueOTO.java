package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis new discount cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.11.2023 9:17
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO extends BCiProtocolSolicitationAnalysisCellValueOTO {

	/**
	 * @return the identifier of the scoring group protocol type
	 */
	BCcDataId getScoringGroupProtocolTypeId();
}
