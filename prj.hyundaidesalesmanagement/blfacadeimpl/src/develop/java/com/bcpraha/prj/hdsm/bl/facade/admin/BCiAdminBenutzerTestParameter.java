package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionITO;

/**
 * <p>
 * Title: {@link BCiAdminBenutzerTestParameter}
 * </p>
 * <p>
 * Description: Admin user test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/17/2019 5:22 PM
 */
public interface BCiAdminBenutzerTestParameter {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	Long getIdBenutzer();

	/**
	 * Gets list of user role for internal users
	 *
	 * @return List of internal user roles
	 */
	List<BCnBenutzerRolle> getBenutzerRollen();

	/**
	 * Gets list of user role for internal users
	 *
	 * @return List of internal user roles
	 */
	List<BCiDistriktITO> getDistriktList();

	/**
	 * Gets list of user role for internal users
	 *
	 * @return List of internal user roles
	 */
	List<BCiRegionITO> getRegionList();

	/**
	 * Gets expected user count
	 *
	 * @return user count
	 */
	int getExpectedUserCount();
}
