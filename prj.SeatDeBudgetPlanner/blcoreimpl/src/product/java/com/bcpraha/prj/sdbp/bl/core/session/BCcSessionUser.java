package com.bcpraha.prj.sdbp.bl.core.session;

import java.io.Serializable;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSessionUser}
 * </p>
 * <p>
 * Description: Core com.bcpraha.prj.sdbp.bl.facade.session user.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 295 $
 * @date 2.2.2013 13:38:00
 */
public class BCcSessionUser implements BCiSessionUser, Serializable {

	private final BCcDataId userId;
	private final BCcDataId userSessionId;
	private final String userDisplayName;
	private final Map<BCnMandant, BCiSessionUserContext> userContextMap;
	private final BCiSessionUserContext primaryUserContext;
	private final Date sessionUserExpiresAt;
	private BCiSessionUserContext currentUserContext;

	/**
	 * Constructs {@link BCcSessionUser}
	 *
	 * @param aUserId Identifier of the user
	 * @param aUserSessionId Identifier of the user com.bcpraha.prj.sdbp.bl.facade.session
	 * @param aUserDisplayName User display name
	 * @param aUserContextMap User context map
	 * @param aPrimaryUserContext Primary user context
	 * @param aSessionUserExpiresAt expires at
	 */
	public BCcSessionUser(
			BCcDataId aUserId,
			BCcDataId aUserSessionId,
			String aUserDisplayName,
			Map<BCnMandant, BCiSessionUserContext> aUserContextMap,
			BCiSessionUserContext aPrimaryUserContext,
			Date aSessionUserExpiresAt) {
		super();
		if (aUserId == null) {
			throw new IllegalArgumentException("The identifier of the user is not specified!");
		}
		if (aUserDisplayName == null) {
			throw new IllegalArgumentException("The display name of the user is not specified!");
		}
		if (aUserContextMap == null) {
			throw new IllegalArgumentException("The user context mapis not specified!");
		}
		if (aPrimaryUserContext == null) {
			throw new IllegalArgumentException("The primary contex is not specified!");
		}
		if (aSessionUserExpiresAt == null) {
			throw new IllegalArgumentException("The user data expiration is not specified!");
		}

		userId = aUserId;
		userSessionId = aUserSessionId;
		userDisplayName = aUserDisplayName;
		userContextMap = Collections.unmodifiableMap(aUserContextMap);
		primaryUserContext = aPrimaryUserContext;
		sessionUserExpiresAt = aSessionUserExpiresAt;

		changeUserContext(aPrimaryUserContext.getMandant());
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
		return userId;
	}

	@Override
	public BCcDataId getUserSessionId() {
		return userSessionId;
	}

	@Override
	public final String getUserDisplayName() {
		return userDisplayName;
	}

	@Override
	public final BCnUserRole getCurrentUserRole() {
		return currentUserContext.getUserRole();
	}

	@Override
	public final BCcDataId getCurrentMandantId() {
		return currentUserContext.getMandantId();
	}

	@Override
	public final BCnMandant getCurrentMandant() {
		return currentUserContext.getMandant();
	}

	@Override
	public final Locale getCurrentLocale() {
		return currentUserContext.getLocale();
	}

	@Override
	public final Locale getCurrentFormattingLocale() {
		return currentUserContext.getFormattingLocale();
	}

	@Override
	public final TimeZone getCurrentTimeZone() {
		return currentUserContext.getTimeZone();
	}

	@Override
	public final BCiSecurityManager getCurrentSecurityManager() {
		return currentUserContext.getSecurityManager();
	}

	@Override
	public final BCiSessionUserContext getPrimaryUserContext() {
		return primaryUserContext;
	}

	@Override
	public final Map<BCnMandant, BCiSessionUserContext> getUserContextMap() {
		return userContextMap;
	}

	@Override
	public final Date getSessionUserExpiresAt() {
		return sessionUserExpiresAt;
	}

	@Override
	public final void changeUserContext(String aContextCode) {
		BCnMandant mandant;
		if (aContextCode == null) {
			mandant = null;
		}
		else {
			mandant = BCnMandant.findItem(aContextCode);
			if (mandant == null) {
				throw new IllegalArgumentException("Unknown mandant for the code [" + aContextCode + "]!");
			}
		}

		changeUserContext(mandant);
	}

	@Override
	public final void changeUserContext(BCnMandant aMandant) {

		if (aMandant == null) {
			currentUserContext = primaryUserContext;
		}
		else {
			BCiSessionUserContext userContext = userContextMap.get(aMandant);
			if (userContext == null) {
				throw new IllegalArgumentException("There is no user context for the mandant [" + aMandant + "]");
			}

			currentUserContext = userContext;
		}

		BCsLocaleContextHolder.setLocaleContext(
				currentUserContext.getLocale(),
				currentUserContext.getFormattingLocale(),
				currentUserContext.getTimeZone());
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
