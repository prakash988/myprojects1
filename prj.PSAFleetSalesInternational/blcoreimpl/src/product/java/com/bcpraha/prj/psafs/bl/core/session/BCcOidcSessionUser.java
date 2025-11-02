package com.bcpraha.prj.psafs.bl.core.session;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;

/**
 * <p>
 * Title: {@link BCcOidcSessionUser}
 * </p>
 * <p>
 * Description: OpenID Connect Session user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.07.2020 8:43
 */
public class BCcOidcSessionUser extends DefaultOidcUser implements BCiSessionUser, Serializable {

	private final BCiSessionUser sessionUser;

	/**
	 * Constructs {@link BCcSessionUser}
	 *
	 * @param aOidcUser Open ID Connect User
	 * @param aSessionUser session user
	 */
	public BCcOidcSessionUser(OidcUser aOidcUser, BCiSessionUser aSessionUser) {
		super(aOidcUser.getAuthorities(), aOidcUser.getIdToken(), aOidcUser.getUserInfo());
		sessionUser = aSessionUser;
	}

	@Override
	public Object clone() {
		try {
			Object clone = super.clone();
			return clone;
		}
		catch (CloneNotSupportedException ex) {
			throw new InternalError("Clone has failed!");
		}
	}

	@Override
	public final BCcDataId getUserId() {
		return sessionUser.getUserId();
	}

	@Override
	public final BCcDataId getUserSessionId() {
		return sessionUser.getUserSessionId();
	}

	@Override
	public final String getUserIdent() {
		return sessionUser.getUserIdent();
	}

	@Override
	public final String getUserDisplayName() {
		return sessionUser.getUserDisplayName();
	}

	@Override
	public final BCnUserRole getCurrentUserRole() {
		return sessionUser.getCurrentUserRole();
	}

	@Override
	public final BCnUserRoleGroup getCurrentUserRoleGroup() {
		return getCurrentUserRole().getUserRoleGroup();
	}

	@Override
	public final BCcDataId getCurrentMarketId() {
		return sessionUser.getCurrentMarketId();
	}

	@Override
	public final boolean isCurrentMarketInternational() {
		return sessionUser.isCurrentMarketInternational();
	}

	@Override
	public final BCcDataId getCurrentMandantId() {
		return sessionUser.getCurrentMandantId();
	}

	@Override
	public final BCnMandant getCurrentMandant() {
		return sessionUser.getCurrentMandant();
	}

	@Override
	public final Map<BCcDataId, Set<BCcDataId>> getCurrentMarketMandantRestrictionMap() {
		return sessionUser.getCurrentMarketMandantRestrictionMap();
	}

	@Override
	public final BCcDataId getCurrentDealerId() {
		return sessionUser.getCurrentDealerId();
	}

	@Override
	public List<BCcDataId> getCurrentMainAndSubsidiaryDealerIdList() {
		return sessionUser.getCurrentMainAndSubsidiaryDealerIdList();
	}

	@Override
	public final BCcDataId getCurrentCustomerId() {
		return sessionUser.getCurrentCustomerId();
	}

	@Override
	public final boolean isCurrentConsentToPersonalDataProcessingGiven() {
		return sessionUser.isCurrentConsentToPersonalDataProcessingGiven();
	}

	@Override
	public boolean isCurrentConfidentialDataAccessible() {
		return sessionUser.isCurrentConfidentialDataAccessible();
	}

	@Override
	public final BCcDataId getCurrentLocaleId() {
		return sessionUser.getCurrentLocaleId();
	}

	@Override
	public final Locale getCurrentLocale() {
		return sessionUser.getCurrentLocale();
	}

	@Override
	public final BCcDataId getCurrentFormattingLocaleId() {
		return sessionUser.getCurrentFormattingLocaleId();
	}

	@Override
	public final Locale getCurrentFormattingLocale() {
		return sessionUser.getCurrentFormattingLocale();
	}

	@Override
	public final TimeZone getCurrentTimeZone() {
		return sessionUser.getCurrentTimeZone();
	}

	@Override
	public final BCiSecurityManager getCurrentSecurityManager() {
		return sessionUser.getCurrentSecurityManager();
	}

	@Override
	public final BCiSessionUserContext getPrimaryUserContext() {
		return sessionUser.getPrimaryUserContext();
	}

	@Override
	public final Map<BCcDataId, BCiSessionUserContext> getUserContextMap() {
		return sessionUser.getUserContextMap();
	}

	@Override
	public final Date getSessionUserExpiresAt() {
		return sessionUser.getSessionUserExpiresAt();
	}

	@Override
	public final void changeUserContext(String aContextCode) {
		sessionUser.changeUserContext(aContextCode);
	}

	@Override
	public final void changeUserContext(BCcDataId aMarketId) {
		sessionUser.changeUserContext(aMarketId);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
