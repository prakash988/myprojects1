package com.bcpraha.prj.hdsm.common.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.system.BCnSsoBenutzerRolle;

/**
 * <p>Title: {@link BCiBenutzerRolleOTO}</p>
 * <p>Description: User role OTO</p>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @version $Rev$
 * @date 28.01.2019 13:38
 */
public interface BCiSsoBenutzerRolleOTO extends BCiOutputDataObject {

	/**
	 * Gets SSO Benutzer Rolle
	 *
	 * @return user role
	 */
	BCnSsoBenutzerRolle getSsoBenutzerRolle();

}
