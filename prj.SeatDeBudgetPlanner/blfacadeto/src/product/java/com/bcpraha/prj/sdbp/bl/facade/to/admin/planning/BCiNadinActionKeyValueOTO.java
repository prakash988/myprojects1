package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNadinActionKeyValueOTO}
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
public interface BCiNadinActionKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return is external action definition created
	 */
	boolean isExternalActionDefinitionCreated();

}
