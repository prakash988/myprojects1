package com.bcpraha.prj.sdbp.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;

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
	private final BCnMandant mandant;
	private final Locale locale;
	private final TimeZone timeZone;

	/**
	 * Constructs {@link BCcUserTestParameter}
	 *
	 * @param aSsoSessionId Identifier of the SSO com.bcpraha.prj.sdbp.bl.facade.session
	 * @param aLoginName the login name
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aLocale User locale
	 * @param aTimeZone Time zone
	 */
	public BCcUserTestParameter(
			String aSsoSessionId, String aLoginName,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {
		super();
		ssoSessionId = aSsoSessionId;
		loginName = aLoginName;
		userRole = aUserRole;
		mandant = aMandant;
		locale = aLocale;
		timeZone = aTimeZone;
	}

	/**
	 * Constructs {@link BCcUserTestParameter} with default locale and default time zone
	 *
	 * @param aSsoSessionId Identification of the SSO com.bcpraha.prj.sdbp.bl.facade.session
	 * @param aLoginName login name
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 */
	public BCcUserTestParameter(String aSsoSessionId, String aLoginName, BCnUserRole aUserRole, BCnMandant aMandant) {
		this(aSsoSessionId, aLoginName, aUserRole, aMandant, BCsCommonConsts.DEFAULT_LOCALE, BCsCommonConsts.DEFAULT_TIME_ZONE);
	}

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

		String sb = "ssoSessionId = \"" + this.ssoSessionId + "\""
				+ "loginName = \"" + this.loginName + "\""
				+ ", userRole = \"" + this.userRole + "\""
				+ ", mandant = \"" + this.mandant + "\""
				+ ", locale = \"" + this.locale + "\""
				+ ", timeZone = \"" + this.timeZone.getDisplayName() + "\"";

		return sb;
	}
}
