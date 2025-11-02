package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;

/**
 * <p>
 * Title: {@link BCiVbMonitorBenutzerTestParameter}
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
 * @date 7/16/2019 8:00 AM
 */
public interface BCiVbMonitorBenutzerTestParameter {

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
