package com.bcpraha.prj.hdsm.dal.common;

/**
 * <p>
 * Title: {@link BCiCurrentBenutzerProvider}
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
 * @date 11/28/2018 1:06 PM
 */
public interface BCiCurrentBenutzerProvider {

	/**
	 * @return the identifier of the currently logged user
	 */
	Long getCurrentIdBenutzer();

}
