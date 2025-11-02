package com.bcpraha.prj.hdsm.bl.facade.system;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSystemTestParameter}
 * </p>
 * <p>
 * Description: System test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: $
 * @date 6.2.2013 23:32:26
 */
public interface BCiSystemTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets search pattern
	 *
	 * @return search pattern
	 */
	String getSearchPattern();

	/**
	 * Gets expected number of found users
	 *
	 * @return expected number of found users
	 */
	Integer getExpectedUserCount();

	/**
	 * Gets an old password of the user
	 *
	 * @return old password of the user
	 */
	String getOldPassword();

	/**
	 * Gets a new password of the user
	 *
	 * @return new password of the user
	 */
	String getNewPassword();

	/**
	 * Gets the identifier of the system message
	 *
	 * @return the identifier of the system message
	 */
	Long getSystemMessageId();

	/**
	 * Gets expected exceptions
	 *
	 * @return expected exceptions
	 */
	BCiSystemExpectedExceptions getExpectedExceptions();

}
