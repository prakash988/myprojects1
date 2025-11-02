package com.bcpraha.prj.sdbp.bl.core.session;

import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSessionUserContext}
 * </p>
 * <p>
 * Description: Session user context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 671 $
 * @date 30.8.2013 10:17:39
 */
public class BCcSessionUserContext implements BCiSessionUserContext, Serializable {

	private final BCnUserRole userRole;
	private final BCcDataId mandantId;
	private final BCnMandant mandant;
	private final Locale locale;
	private final Locale formattingLocale;
	private final TimeZone timeZone;
	private final BCiSecurityManager securityManager;

	/**
	 * Constructs {@link BCcSessionUserContext}
	 *
	 * @param aUserRole User role
	 * @param aMandantId Identifier of the mandant
	 * @param aMandant Mandant
	 * @param aLocale Locale for given context
	 * @param aFormattingLocale Formatting locale for given context
	 * @param aTimeZone Time zone for given context
	 * @param aSecurityManager Security manager
	 */
	public BCcSessionUserContext(
			BCnUserRole aUserRole,
			BCcDataId aMandantId,
			BCnMandant aMandant,
			Locale aLocale,
			Locale aFormattingLocale, TimeZone aTimeZone,
			BCiSecurityManager aSecurityManager) {
		super();
		userRole = aUserRole;
		mandantId = aMandantId;
		mandant = aMandant;
		locale = aLocale;
		formattingLocale = aFormattingLocale;
		timeZone = aTimeZone;
		securityManager = aSecurityManager;
	}

	@Override
	public final BCnUserRole getUserRole() {
		return userRole;
	}

	@Override
	public final BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public final BCnMandant getMandant() {
		return mandant;
	}

	@Override
	public final Locale getLocale() {
		return locale;
	}

	@Override
	public final Locale getFormattingLocale() {
		return formattingLocale;
	}

	@Override
	public final TimeZone getTimeZone() {
		return timeZone;
	}

	@Override
	public final BCiSecurityManager getSecurityManager() {
		return securityManager;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
