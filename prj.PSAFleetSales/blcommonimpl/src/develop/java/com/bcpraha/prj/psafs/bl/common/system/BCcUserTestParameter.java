package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;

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
 * @version $Rev$
 * @date 6.2.2013 23:03:44
 */
public class BCcUserTestParameter implements BCiUserTestParameter {

	private final String loginName;
	private final String password;
	private final BCnUserRole userRole;
	private final BCnMandant mandant;
	private final Locale locale;
	private final TimeZone timeZone;

	/**
	 * Constructs {@link BCcUserTestParameter}
	 *
	 * @param aLoginName User's login name
	 * @param aPassword User's password
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aLocale User locale
	 * @param aTimeZone Time zone
	 */
	public BCcUserTestParameter(
			String aLoginName,
			String aPassword,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {
		super();
		loginName = aLoginName;
		password = aPassword;
		userRole = aUserRole;
		mandant = aMandant;
		locale = aLocale;
		timeZone = aTimeZone;
	}

	/**
	 * Constructs {@link BCcUserTestParameter} with default locale and default time zone
	 *
	 * @param aLoginName User's login name
	 * @param aPassword User's password
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 */
	public BCcUserTestParameter(String aLoginName, String aPassword, BCnUserRole aUserRole, BCnMandant aMandant) {
		this(aLoginName, aPassword, aUserRole, aMandant, BCsCommonConsts.DEFAULT_LOCALE, BCsCommonConsts.DEFAULT_TIME_ZONE);
	}

	@Override
	public String getLoginName() {
		return loginName;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public BCnUserRole getUserRole() {
		return userRole;
	}

	@Override
	public BCnMandant getMandant() {
		return mandant;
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

		String sb = "loginName = \"" + this.loginName + "\""
				+ ", password = \"" + this.password + "\""
				+ ", userRole = \"" + this.userRole + "\""
				+ ", mandant = \"" + this.mandant + "\""
				+ ", locale = \"" + this.locale + "\""
				+ ", timeZone = \"" + this.timeZone.getDisplayName() + "\"";

		return sb;
	}
}
