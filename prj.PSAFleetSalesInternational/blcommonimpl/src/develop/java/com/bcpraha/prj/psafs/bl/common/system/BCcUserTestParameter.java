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

	private final String username;
	private final BCnUserRole userRole;
	private final String marketCode;
	private final BCnMandant mandant;
	private final Locale locale;
	private final TimeZone timeZone;

	/**
	 * Constructs {@link BCcUserTestParameter}
	 *
	 * @param aUsername username
	 * @param aUserRole User role
	 * @param aMarketCode market code
	 * @param aMandant Mandant
	 * @param aLocale User locale
	 * @param aTimeZone Time zone
	 */
	public BCcUserTestParameter(
			String aUsername,
			BCnUserRole aUserRole,
			String aMarketCode, BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {
		super();
		marketCode = aMarketCode;
		username = aUsername;
		userRole = aUserRole;
		mandant = aMandant;
		locale = aLocale;
		timeZone = aTimeZone;
	}

	/**
	 * Constructs {@link BCcUserTestParameter} with default locale and default time zone
	 *
	 * @param aUsername username
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aMarketCode market code
	 */
	public BCcUserTestParameter(String aUsername, BCnUserRole aUserRole, BCnMandant aMandant, String aMarketCode) {
		this(aUsername, aUserRole, aMarketCode, aMandant, BCsCommonConsts.DEFAULT_LOCALE, BCsCommonConsts.DEFAULT_TIME_ZONE);
	}

	@Override
	public String getUsername() {
		return username;
	}

	@Override
	public BCnUserRole getUserRole() {
		return userRole;
	}

	@Override
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the marketCode
	 */
	@Override
	public String getMarketCode() {
		return marketCode;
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

		String sb = "loginName = \"" + this.username + "\""
				+ ", userRole = \"" + this.userRole + "\""
				+ ", marketCode = \"" + this.marketCode + "\""
				+ ", mandant = \"" + this.mandant + "\""
				+ ", locale = \"" + this.locale + "\""
				+ ", timeZone = \"" + this.timeZone.getDisplayName() + "\"";

		return sb;
	}
}
