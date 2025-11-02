package com.bcpraha.prj.psafs.bl.core.session;

import java.io.Serializable;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSessionUser}
 * </p>
 * <p>
 * Description: Core session user.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 2.2.2013 13:38:00
 * @version $Rev: 295 $
 */
public class BCcSessionUser implements BCiSessionUser, Serializable {

	public static final BCiSessionUser NOT_LOGGED_USER = new BCcSessionUser();

	private final BCcDataId userId;
	private final BCcDataId userSessionId;
	private final String userDisplayName;
	private final Map<BCnMandant, BCiSessionUserContext> userContextMap;
	private final BCiSessionUserContext primaryUserContext;
	private BCiSessionUserContext currentUserContext;

	/**
	 * Constructs {@link BCcSessionUser}
	 */
	private BCcSessionUser() {
		super();

		userId = null;
		userSessionId = null;
		userDisplayName = null;
		userContextMap = null;
		primaryUserContext = null;
	}

	/**
	 * Constructs {@link BCcSessionUser}
	 * 
	 * @param aUserId Identifier of the user
	 * @param aUserSessionId Identifier of the user session
	 * @param aUserDisplayName User display name
	 * @param aUserContextMap User context map
	 * @param aPrimaryUserContext Primary user context
	 */
	public BCcSessionUser(
			BCcDataId aUserId,
			BCcDataId aUserSessionId,
			String aUserDisplayName,
			Map<BCnMandant, BCiSessionUserContext> aUserContextMap,
			BCiSessionUserContext aPrimaryUserContext) {
		super();
		if (aUserId == null) {
			throw new IllegalArgumentException("The identifier of the user is not specified!");
		}
		if (aUserSessionId == null) {
			throw new IllegalArgumentException("The identifier of the user session is not specified!");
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

		userId = aUserId;
		userSessionId = aUserSessionId;
		userDisplayName = aUserDisplayName;
		userContextMap = Collections.unmodifiableMap(aUserContextMap);
		primaryUserContext = aPrimaryUserContext;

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
	public final boolean isLogged() {
		return userId != null;
	}

	@Override
	public final BCcDataId getUserId() {
		checkAccess();
		return userId;
	}

	@Override
	public BCcDataId getUserSessionId() {
		checkAccess();
		return userSessionId;
	}

	@Override
	public final String getUserDisplayName() {
		checkAccess();
		return userDisplayName;
	}

	@Override
	public final BCnUserRole getCurrentUserRole() {
		checkAccess();
		return currentUserContext.getUserRole();
	}

	@Override
	public final BCcDataId getCurrentMandantId() {
		checkAccess();
		return currentUserContext.getMandantId();
	}

	@Override
	public final BCnMandant getCurrentMandant() {
		checkAccess();
		return currentUserContext.getMandant();
	}

	@Override
	public final BCcDataId getCurrentDealerId() {
		checkAccess();
		return currentUserContext.getDealerId();
	}

	@Override
	public BCcDataId[] getCurrentMainAndSubsidiaryDealerIds() {
		checkAccess();
		return currentUserContext.getMainAndSubsidiaryDealerIds();
	}

	@Override
	public BCcDataId getCurrentCustomerId() {
		checkAccess();
		return currentUserContext.getCustomerId();
	}

	@Override
	public boolean isCurrentConsentToPersonalDataProcessingGiven() {
		checkAccess();
		return currentUserContext.isConsentToPersonalDataProcessingGiven();
	}

	@Override
	public final Locale getCurrentLocale() {
		checkAccess();
		return currentUserContext.getLocale();
	}

	@Override
	public final TimeZone getCurrentTimeZone() {
		checkAccess();
		return currentUserContext.getTimeZone();
	}

	@Override
	public final BCiSecurityManager getCurrentSecurityManager() {
		checkAccess();
		return currentUserContext.getSecurityManager();
	}

	@Override
	public final BCiSessionUserContext getPrimaryUserContext() {
		checkAccess();
		return primaryUserContext;
	}

	@Override
	public final Map<BCnMandant, BCiSessionUserContext> getUserContextMap() {
		checkAccess();
		return userContextMap;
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
		checkAccess();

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

		LocaleContextHolder.setLocale(currentUserContext.getLocale(), true);
		LocaleContextHolder.setTimeZone(currentUserContext.getTimeZone(), true);		
	}

	@Override
	public final void checkAccess() {
		if (!isLogged()) {
			throw new BCxUserNotLoggedInException("No user is not logged in!");
		}
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
