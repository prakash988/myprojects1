package com.bcpraha.prj.psafs.bl.core.session;

import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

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
 * @version $Rev$
 * @date 30.8.2013 10:17:39
 */
public class BCcSessionUserContext implements BCiSessionUserContext, Serializable {

	private final BCnUserRole userRole;
	private final BCcDataId marketId;
	private final boolean isInternationalMarket;
	private final BCcDataId mandantId;
	private final BCnMandant mandant;
	private final Map<BCcDataId, Set<BCcDataId>> marketMandantRestrictionMap;
	private final BCcDataId dealerId;
	private final List<BCcDataId> mainAndSubsidiaryDealerIdList;
	private final BCcDataId customerId;
	private final boolean isConsentToPersonalDataProcessingGiven;
	private final boolean isConfidentialDataAccessible;
	private final BCcDataId localeId;
	private final Locale locale;
	private final BCcDataId formattingLocaleId;
	private final Locale formattingLocale;
	private final TimeZone timeZone;
	private final BCiSecurityManager securityManager;

	/**
	 * Constructs {@link BCcSessionUserContext}
	 *
	 * @param aUserRole User role
	 * @param aMarketId Identifier of the market
	 * @param aIsInternationalMarket Indicates whether the market is international
	 * @param aMandantId Identifier of the mandant
	 * @param aMandant Mandant
	 * @param aMarketMandantRestrictionMap market mandant restriction map
	 * @param aDealerId Identifier of the dealer
	 * @param aMainAndSubsidiaryDealerIdList Array of the dealer identifiers
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConsentToPersonalDataProcessingGiven the consent flag
	 * @param aIsConfidentialDataAccessible the confidential data accessible flag
	 * @param aLocaleId locale id
	 * @param aLocale Locale for given context
	 * @param aFormattingLocaleId formatting locale
	 * @param aFormattingLocale Formatting locale for given context
	 * @param aTimeZone Time zone for given context
	 * @param aSecurityManager Security manager
	 */
	public BCcSessionUserContext(
			BCnUserRole aUserRole,
			BCcDataId aMarketId,
			boolean aIsInternationalMarket,
			BCcDataId aMandantId,
			BCnMandant aMandant,
			Map<BCcDataId, Set<BCcDataId>> aMarketMandantRestrictionMap,
			BCcDataId aDealerId,
			List<BCcDataId> aMainAndSubsidiaryDealerIdList,
			BCcDataId aCustomerId,
			boolean aIsConsentToPersonalDataProcessingGiven,
			boolean aIsConfidentialDataAccessible,
			BCcDataId aLocaleId, Locale aLocale,
			BCcDataId aFormattingLocaleId, Locale aFormattingLocale,
			TimeZone aTimeZone,
			BCiSecurityManager aSecurityManager) {
		super();
		userRole = aUserRole;
		marketId = aMarketId;
		isInternationalMarket = aIsInternationalMarket;
		mandantId = aMandantId;
		mandant = aMandant;
		marketMandantRestrictionMap = aMarketMandantRestrictionMap;
		dealerId = aDealerId;
		mainAndSubsidiaryDealerIdList = aMainAndSubsidiaryDealerIdList;
		customerId = aCustomerId;
		isConsentToPersonalDataProcessingGiven = aIsConsentToPersonalDataProcessingGiven;
		isConfidentialDataAccessible = aIsConfidentialDataAccessible;
		localeId = aLocaleId;
		locale = aLocale;
		formattingLocaleId = aFormattingLocaleId;
		formattingLocale = aFormattingLocale;
		timeZone = aTimeZone;
		securityManager = aSecurityManager;
	}

	@Override
	public final BCnUserRole getUserRole() {
		return userRole;
	}

	@Override
	public final BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public boolean isInternationalMarket() {
		return isInternationalMarket;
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
	public Map<BCcDataId, Set<BCcDataId>> getMarketMandantRestrictionMap() {
		return marketMandantRestrictionMap;
	}

	@Override
	public final BCcDataId getDealerId() {
		return dealerId;
	}

	@Override
	public List<BCcDataId> getMainAndSubsidiaryDealerIdList() {
		return mainAndSubsidiaryDealerIdList;
	}

	@Override
	public final BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public final boolean isConsentToPersonalDataProcessingGiven() {
		return isConsentToPersonalDataProcessingGiven;
	}

	@Override
	public boolean isConfidentialDataAccessible() {
		return isConfidentialDataAccessible;
	}

	@Override
	public final BCcDataId getLocaleId() {
		return localeId;
	}

	@Override
	public final Locale getLocale() {
		return locale;
	}

	@Override
	public final BCcDataId getFormattingLocaleId() {
		return formattingLocaleId;
	}

	@Override
	public Locale getFormattingLocale() {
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
