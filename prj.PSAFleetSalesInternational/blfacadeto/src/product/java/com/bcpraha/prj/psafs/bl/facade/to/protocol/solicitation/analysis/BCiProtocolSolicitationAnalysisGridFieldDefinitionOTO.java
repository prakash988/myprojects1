package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis grid field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 08.11.2023 15:20
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO extends BCiGridFieldDefinitionOTO {

	/**
	 * @return the field type
	 */
	BCnProtocolSolicitationAnalysisFieldType getFieldType();
}
