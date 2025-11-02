package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;

/**
 * <p>
 * Title: {@link BCcVbMonitorBenutzerTestParameter}
 * </p>
 * <p>
 * Description: Admin user test parameter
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
public class BCcVbMonitorBenutzerTestParameter implements BCiVbMonitorBenutzerTestParameter {

	private final Long idBenutzer;
	private final Long idHaendler;
	private final List<BCnBenutzerRolle> userRoles;
	private final Integer expectedUserCount;

	/**
	 * VB-Monitor benutzer test parameter
	 *
	 * @param aIdBenutzer id benutzer
	 * @param aIdHaendler id haendler
	 * @param aUserRoles user roles
	 * @param aExpectedUserCount expected user count
	 */
	public BCcVbMonitorBenutzerTestParameter(Long aIdBenutzer, Long aIdHaendler, List<BCnBenutzerRolle> aUserRoles, Integer aExpectedUserCount) {
		idBenutzer = aIdBenutzer;
		userRoles = aUserRoles;
		expectedUserCount = aExpectedUserCount;
		idHaendler = aIdHaendler;
	}

	@Override
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	@Override
	public List<BCnBenutzerRolle> getBenutzerRollen() {
		return userRoles;
	}

	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}

	@Override
	public int getExpectedBenutzerCount() {
		return expectedUserCount;
	}

}
