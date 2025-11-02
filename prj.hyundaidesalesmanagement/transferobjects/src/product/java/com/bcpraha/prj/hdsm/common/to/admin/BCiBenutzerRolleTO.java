package com.bcpraha.prj.hdsm.common.to.admin;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;

/**
 * <p>Title: {@link BCiBenutzerRolleTO}</p>
 * <p>Description: User role TO</p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 15.01.2019 13:14
 */
public interface BCiBenutzerRolleTO extends BCiSmartDataObject {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnBenutzerRolle getBenutzerRolle();

}
