package com.bcpraha.prj.hdsm.bl.core.session;

import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcSessionBenutzerContext}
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
 * @date 30.8.2013 10:17:39
 * @version $Rev: 3567 $
 */
public class BCcSessionBenutzerContext implements BCiSessionBenutzerContext, Serializable {

	private final BCnBenutzerRolle userRole;
	private final Long mandantId;
	private final BCnMandant mandant;
	private final Long dealerId;
	private final Long[] mainAndSubsidiaryDealerIds;
	private final Locale locale;
	private final TimeZone timeZone;
	private final BCiSecurityManager securityManager;

	/**
	 * Constructs {@link BCcSessionBenutzerContext}
	 * 
	 * @param aUserRole User role
	 * @param aMandantId Identifier of the mandant
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the haendler
	 * @param aMainAndSubsidiaryDealerIds Array of the haendler identifiers
	 * @param aLocale Locale for given context
	 * @param aTimeZone Time zone for given context
	 * @param aSecurityManager Security manager
	 */
	public BCcSessionBenutzerContext(
			BCnBenutzerRolle aUserRole,
			Long aMandantId,
			BCnMandant aMandant,
			Long aDealerId,
			Long[] aMainAndSubsidiaryDealerIds,
			Locale aLocale,
			TimeZone aTimeZone,
			BCiSecurityManager aSecurityManager) {
		super();
		userRole = aUserRole;
		mandantId = aMandantId;
		mandant = aMandant;
		dealerId = aDealerId;
		mainAndSubsidiaryDealerIds = aMainAndSubsidiaryDealerIds;
		locale = aLocale;
		timeZone = aTimeZone;
		securityManager = aSecurityManager;
	}

	@Override
	public final BCnBenutzerRolle getBenutzerRolle() {
		return userRole;
	}

	@Override
	public final Long getMandantId() {
		return mandantId;
	}

	@Override
	public final BCnMandant getMandant() {
		return mandant;
	}

	@Override
	public final Long getIdHaendler() {
		return dealerId;
	}

	@Override
	public final Long[] getMainAndSubsidiaryHaendlerIds() {
		return mainAndSubsidiaryDealerIds;
	}

	@Override
	public final Locale getLocale() {
		return locale;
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
	static final long serialVersionUID = 1L;

}
