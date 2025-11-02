package com.bcpraha.prj.hdsm.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcBenutzerTestParameter}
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
 * @version $Rev: 3880 $
 * @date 6.2.2013 23:03:44
 */
public class BCcBenutzerTestParameter implements BCiBenutzerTestParameter {

	private Long idBenutzer;
	private final String loginName;
	private final String password;
	private final BCnBenutzerRolle userRole;
	private final BCnMandant mandant;
	private final Locale locale;
	private final TimeZone timeZone;

	/**
	 * Constructs {@link BCcBenutzerTestParameter}
	 *
	 * @param aLoginName User's login name
	 * @param aPassword User's password
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aLocale User locale
	 * @param aTimeZone Time zone
	 */
	public BCcBenutzerTestParameter(
			Long aIdBenutzer,
			String aLoginName,
			String aPassword,
			BCnBenutzerRolle aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {
		super();
		idBenutzer = aIdBenutzer;
		loginName = aLoginName;
		password = aPassword;
		userRole = aUserRole;
		mandant = aMandant;
		locale = aLocale;
		timeZone = aTimeZone;
	}

	/**
	 * Constructs {@link BCcBenutzerTestParameter} with default locale and default time zone
	 *
	 * @param aIdBenutzer id benutzer
	 * @param aLoginName User's login name
	 * @param aPassword User's password
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 */
	public BCcBenutzerTestParameter(Long aIdBenutzer, String aLoginName, String aPassword, BCnBenutzerRolle aUserRole, BCnMandant aMandant) {
		this(aIdBenutzer, aLoginName, aPassword, aUserRole, aMandant, BCsCommonConsts.DEFAULT_LOCALE, BCsCommonConsts.DEFAULT_TIME_ZONE);
	}

	@Override
	public Long getIdBenutzer() {
		return idBenutzer;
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
	public BCnBenutzerRolle getBenutzerRolle() {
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
