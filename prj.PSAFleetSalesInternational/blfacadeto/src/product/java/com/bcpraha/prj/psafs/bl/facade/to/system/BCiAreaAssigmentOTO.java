package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAreaAssigmentOTO}
 * </p>
 * <p>
 * Description: Common area assigment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 8.12.2020 14:04:00
 */
@PlTO
public interface BCiAreaAssigmentOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return responsible user id
	 */
	BCcDataId getResponsibleUserId();

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();
}
