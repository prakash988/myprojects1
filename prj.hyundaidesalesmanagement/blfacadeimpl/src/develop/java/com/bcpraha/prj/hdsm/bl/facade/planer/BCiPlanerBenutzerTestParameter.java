package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;

/**
 * <p>
 * Title: {@link BCiPlanerBenutzerTestParameter}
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
public interface BCiPlanerBenutzerTestParameter {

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
	 * Gets ID Haendler
	 *
	 * @return ID Haendler
	 */
	Long getIdHaendler();

	/**
	 * Gets expected user count
	 *
	 * @return number of user
	 */
	int getExpectedBenutzerCount();
}
