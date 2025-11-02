package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: The protocol solicitation analysis group field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 08.11.2023 11:24
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO extends BCiOutputDataObject {

	/**
	 * @return the name of the group
	 */
	String getGroupName();

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO> getFieldDefinitionList();

}
