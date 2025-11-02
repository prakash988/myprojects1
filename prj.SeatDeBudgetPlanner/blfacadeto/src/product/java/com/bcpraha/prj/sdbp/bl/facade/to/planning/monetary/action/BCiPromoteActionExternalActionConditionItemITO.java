package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionExternalActionConditionItemITO}
 * </p>
 * <p>
 * Description: Promote action external action condition item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.05.2020 13:58
 */
@PlTO
public interface BCiPromoteActionExternalActionConditionItemITO extends BCiInputDataObject {

	/**
	 * @return external action definition id
	 */
	BCcDataId getExternalActionDefinitionId();

	/**
	 * @return external action code
	 */
	String getExternalActionCode();
}
