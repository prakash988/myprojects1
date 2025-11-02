package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalActionKeyValueOTO}
 * </p>
 * <p>
 * Description: External action key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.07.2020 14:47
 */
@PlTO
public interface BCiExternalActionKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return is external action definition created
	 */
	boolean isExternalActionDefinitionCreated();

}
