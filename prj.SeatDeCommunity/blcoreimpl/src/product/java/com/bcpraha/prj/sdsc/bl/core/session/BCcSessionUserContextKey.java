package com.bcpraha.prj.sdsc.bl.core.session;

import java.util.Objects;

import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCcSessionUserContextKey}
 * </p>
 * <p>
 * Description: Session user context key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.09.2020 13:36
 */
public class BCcSessionUserContextKey implements BCiSessionUserContextKey {

	private final BCnDepartment department;
	private final BCnApplicationModule applicationModule;

	/**
	 * @param aDepartment department
	 * @param aApplicationModule application module
	 */
	BCcSessionUserContextKey(
			BCnDepartment aDepartment,
			BCnApplicationModule aApplicationModule) {
		department = aDepartment;
		applicationModule = aApplicationModule;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCnDepartment getDepartment() {
		return department;
	}

	/**
	 * @return the applicationModule
	 */
	@Override
	public BCnApplicationModule getApplicationModule() {
		return applicationModule;
	}

	@Override
	public String toString() {
		return "{" + "department=" + department + ", applicationModule=" + applicationModule + '}';
	}

	@Override
	public boolean equals(Object aOther) {
		if (this == aOther) {
			return true;
		}
		if (aOther == null || getClass() != aOther.getClass()) {
			return false;
		}
		BCcSessionUserContextKey that = (BCcSessionUserContextKey) aOther;
		return department == that.department && applicationModule == that.applicationModule;
	}

	@Override
	public int hashCode() {
		return Objects.hash(department, applicationModule);
	}
}