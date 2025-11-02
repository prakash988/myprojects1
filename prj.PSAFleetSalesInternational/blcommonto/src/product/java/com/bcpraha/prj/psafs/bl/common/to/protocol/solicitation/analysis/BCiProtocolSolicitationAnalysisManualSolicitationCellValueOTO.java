package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis manual solicitation cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.11.2023 9:14
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO extends BCiProtocolSolicitationAnalysisCellValueOTO {

	/**
	 * @return protocol solicitation count
	 */
	Integer getProtocolSolicitationCount();

	/**
	 * @return manual protocol solicitation count
	 */
	Integer getManualProtocolSolicitationCount();
}
