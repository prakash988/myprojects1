package com.bcpraha.prj.sdbp.dal.eo.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCurrentUserProvider}
 * </p>
 * <p>
 * Description: The current user provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.11.2018 21:54
 */
public interface BCiCurrentUserProvider {

	/**
	 * @return the identifier of the currently logged user
	 */
	BCcDataId getCurrentUserId();

}
