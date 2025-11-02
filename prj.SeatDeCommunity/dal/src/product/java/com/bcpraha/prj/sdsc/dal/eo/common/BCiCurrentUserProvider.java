package com.bcpraha.prj.sdsc.dal.eo.common;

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
 * @author marketa.jarkovska
 * @date 11/28/2018 9:13 AM
 */
public interface BCiCurrentUserProvider {

	/**
	 * @return the identifier of the currently logged user
	 */
	BCcDataId getCurrentUserId();

}
