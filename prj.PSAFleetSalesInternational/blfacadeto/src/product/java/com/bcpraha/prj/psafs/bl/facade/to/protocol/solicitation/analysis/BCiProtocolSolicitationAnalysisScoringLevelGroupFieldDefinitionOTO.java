package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: The protocol solicitation analysis scoring level group field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.11.2023 23:38
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO extends BCiOutputDataObject {

	/**
	 * @return the scoring level
	 */
	Integer getScoringLevel();

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO> getGroupFieldDefinitionList();


}
