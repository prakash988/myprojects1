package com.bcpraha.prj.hdsm.bl.core.session;

import java.io.Serializable;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcSessionBenutzer}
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
public class BCcSessionBenutzer implements BCiSessionBenutzer, Serializable {

	public static final BCiSessionBenutzer NOT_LOGGED_BENUTZER = new BCcSessionBenutzer();

	private final Long idBenutzer;
	private final Long benutzerSessionId;
	private final String benutzerDisplayName;
	private final Map<BCnMandant, BCiSessionBenutzerContext> benutzerContextMap;
	private final BCiSessionBenutzerContext primaryBenutzerContext;
	private BCiSessionBenutzerContext currentUserContext;

	/**
	 * Constructs {@link BCcSessionBenutzer}
	 */
	private BCcSessionBenutzer() {
		super();

		idBenutzer = null;
		benutzerSessionId = null;
		benutzerDisplayName = null;
		benutzerContextMap = null;
		primaryBenutzerContext = null;
	}

	/**
	 * Constructs {@link BCcSessionBenutzer}
	 * 
	 * @param aIdBenutzer Identifier of the user
	 * @param aBenutzerSessionId Identifier of the user session
	 * @param aBenutzerDisplayName User display name
	 * @param aBenutzerContextMap User context map
	 * @param aPrimaryBenutzerContext Primary user context
	 */
	public BCcSessionBenutzer(
			Long aIdBenutzer,
			Long aBenutzerSessionId,
			String aBenutzerDisplayName,
			Map<BCnMandant, BCiSessionBenutzerContext> aBenutzerContextMap,
			BCiSessionBenutzerContext aPrimaryBenutzerContext) {
		super();
		if (aIdBenutzer == null) {
			throw new IllegalArgumentException("The identifier of the user is not specified!");
		}
		if (aBenutzerSessionId == null) {
			throw new IllegalArgumentException("The identifier of the user session is not specified!");
		}
		if (aBenutzerDisplayName == null) {
			throw new IllegalArgumentException("The display name of the user is not specified!");
		}
		if (aBenutzerContextMap == null) {
			throw new IllegalArgumentException("The user context mapis not specified!");
		}
		if (aPrimaryBenutzerContext == null) {
			throw new IllegalArgumentException("The primary contex is not specified!");
		}

		idBenutzer = aIdBenutzer;
		benutzerSessionId = aBenutzerSessionId;
		benutzerDisplayName = aBenutzerDisplayName;
		benutzerContextMap = Collections.unmodifiableMap(aBenutzerContextMap);
		primaryBenutzerContext = aPrimaryBenutzerContext;

		changeBenutzerContext(aPrimaryBenutzerContext.getMandant());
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
		return idBenutzer != null;
	}

	@Override
	public final Long getIdBenutzer() {
		checkAccess();
		return idBenutzer;
	}

	@Override
	public Long getBenutzerSessionId() {
		checkAccess();
		return benutzerSessionId;
	}

	@Override
	public final String getBenutzerDisplayName() {
		checkAccess();
		return benutzerDisplayName;
	}

	@Override
	public final BCnBenutzerRolle getCurrentBenutzerRole() {
		checkAccess();
		return currentUserContext.getBenutzerRolle();
	}

	@Override
	public final Long getCurrentMandantId() {
		checkAccess();
		return currentUserContext.getMandantId();
	}

	@Override
	public final BCnMandant getCurrentMandant() {
		checkAccess();
		return currentUserContext.getMandant();
	}

	@Override
	public final Long getCurrentIdHaendler() {
		checkAccess();
		return currentUserContext.getIdHaendler();
	}

	@Override
	public Long[] getCurrentMainAndSubsidiaryHaendlerIds() {
		checkAccess();
		return currentUserContext.getMainAndSubsidiaryHaendlerIds();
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
	public final BCiSessionBenutzerContext getPrimaryBenutzerContext() {
		checkAccess();
		return primaryBenutzerContext;
	}

	@Override
	public final Map<BCnMandant, BCiSessionBenutzerContext> getBenutzerContextMap() {
		checkAccess();
		return benutzerContextMap;
	}

	@Override
	public final void changeBenutzerContext(String aContextCode) {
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

		changeBenutzerContext(mandant);
	}

	@Override
	public final void changeBenutzerContext(BCnMandant aMandant) {
		checkAccess();

		if (aMandant == null) {
			currentUserContext = primaryBenutzerContext;
		}
		else {
			BCiSessionBenutzerContext userContext = benutzerContextMap.get(aMandant);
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
	static final long serialVersionUID = 1L;

}
