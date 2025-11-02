package com.bcpraha.prj.psafs.bl.common.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserItemOTO}
 * </p>
 * <p>
 * Description: User item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 11.6.2013 10:08:31
 */

@PlTO(idProperty = "userId")
@BlTO
public interface BCiUserItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * @return active
	 */
	Boolean getActive();

	/**
	 * Gets login name of the user
	 *
	 * @return login name of the user
	 */
	String getLoginName();

	/**
	 * Gets the external identification of the user
	 *
	 * @return the external identification of the user
	 */
	String getExternalUserIdent();

	/**
	 * Gets first name
	 *
	 * @return user's first name
	 */
	String getFirstName();

	/**
	 * Gets last name
	 *
	 * @return user's last name
	 */
	String getLastName();

	/**
	 * Gets email
	 *
	 * @return user's email
	 */
	String getEmail();

	/**
	 * Gets user roles
	 *
	 * @return user roles
	 */
	String getUserRoles();

	/**
	 * @return is confidential data access allowed
	 */
	boolean isConfidentialDataAccessible();

}
