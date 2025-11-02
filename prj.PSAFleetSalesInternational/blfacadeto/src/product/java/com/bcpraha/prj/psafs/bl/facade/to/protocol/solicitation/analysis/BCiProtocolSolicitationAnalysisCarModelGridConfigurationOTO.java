package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO}
 * </p>
 * <p>
 * Description: The protocol solicitation analysis car model grid configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.11.2023 23:35
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO extends BCiGridConfigurationOTO {

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO> getScoringLevelGroupFieldDefinitionList();

}
