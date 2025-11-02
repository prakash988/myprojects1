package com.bcpraha.prj.sdsc.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcUserTestParameter}
 * </p>
 * <p>
 * Description: User test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 396 $
 * @date 6.2.2013 23:03:44
 */
public class BCcUserTestParameter implements BCiUserTestParameter {

	private final String ssoSessionId;
	private final String loginName;
	private final BCnUserRole userRole;
	private final BCnDepartment department;
	private final BCnMandant mandant;
	private final BCnApplicationModule module;
	private final Locale locale;
	private final TimeZone timeZone;

	/**
	 * Constructs {@link BCcUserTestParameter}
	 *
	 * @param aSsoSessionId Identifier of the SSO session
	 * @param aLoginName User's login name
	 * @param aUserRole User role
	 * @param aDepartment department
	 * @param aMandant Mandant
	 * @param aModule The application module
	 * @param aLocale User locale
	 * @param aTimeZone Time zone
	 */
	public BCcUserTestParameter(
			String aSsoSessionId,
			String aLoginName,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnMandant aMandant,
			BCnApplicationModule aModule,
			Locale aLocale,
			TimeZone aTimeZone) {
		super();
		ssoSessionId = aSsoSessionId;
		loginName = aLoginName;
		userRole = aUserRole;
		department = aDepartment;
		mandant = aMandant;
		module = aModule;
		locale = aLocale;
		timeZone = aTimeZone;
	}

	/**
	 * Constructs {@link BCcUserTestParameter} with default locale and default time zone
	 *
	 * @param aSsoSessionId Identification of the SSO session
	 * @param aLoginName User's login name
	 * @param aUserRole User role
	 * @param aDepartment department
	 * @param aMandant Mandant
	 * @param aModule The application module
	 */
	public BCcUserTestParameter(
			String aSsoSessionId,
			String aLoginName,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnMandant aMandant,
			BCnApplicationModule aModule) {
		this(
				aSsoSessionId,
				aLoginName,
				aUserRole,
				aDepartment,
				aMandant,
				aModule,
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE);
	}

	/**
	 * @return the ssoSessionId
	 */
	@Override
	public String getSsoSessionId() {
		return ssoSessionId;
	}

	@Override
	public String getLoginName() {
		return loginName;
	}

	@Override
	public BCnUserRole getUserRole() {
		return userRole;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCnDepartment getDepartment() {
		return department;
	}

	@Override
	public BCnMandant getMandant() {
		return mandant;
	}

	@Override
	public BCnApplicationModule getModule() {
		return module;
	}

	@Override
	public Locale getLocale() {
		return locale;
	}

	@Override
	public TimeZone getTimeZone() {
		return timeZone;
	}

	@Override
	public String toString() {

		String sb =
				"ssoSessionId = \"" + this.ssoSessionId + "\""
						+ ", loginName = \"" + this.loginName + "\""
						+ ", userRole = \"" + this.userRole + "\""
						+ ", mandant = \"" + this.mandant + "\""
						+ ", module = \"" + this.module + "\""
						+ ", locale = \"" + this.locale + "\""
						+ ", timeZone = \"" + this.timeZone.getDisplayName() + "\"";

		return sb;
	}
}
