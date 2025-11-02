package com.bcpraha.prj.sdbp.bl.core.session;

import java.io.Serializable;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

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
 * @date 17.03.2022 11:49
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
	public final String getUserDisplayName() {
		return sessionUser.getUserDisplayName();
	}

	@Override
	public final BCnUserRole getCurrentUserRole() {
		return sessionUser.getCurrentUserRole();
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
	public final Locale getCurrentLocale() {
		return sessionUser.getCurrentLocale();
	}

	@Override
	public Locale getCurrentFormattingLocale() {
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
	public final Map<BCnMandant, BCiSessionUserContext> getUserContextMap() {
		return sessionUser.getUserContextMap();
	}

	@Override
	public Date getSessionUserExpiresAt() {
		return sessionUser.getSessionUserExpiresAt();
	}

	@Override
	public final void changeUserContext(String aContextCode) {
		sessionUser.changeUserContext(aContextCode);
	}

	@Override
	public final void changeUserContext(BCnMandant aMandant) {
		sessionUser.changeUserContext(aMandant);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
