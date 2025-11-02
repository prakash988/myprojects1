package com.bcpraha.prj.sdsc.bl.core.session;

import java.io.Serializable;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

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
 * @version $Rev: 295 $
 * @date 2.2.2013 13:38:00
 */
public class BCcSessionUser implements BCiSessionUser, Serializable {

	private static final String USER_CONTEXT_PART_SEPARATOR = "||";
	public static final BCiSessionUser NOT_LOGGED_USER = new BCcSessionUser();

	private final BCcDataId userId;
	private final BCcDataId userSessionId;
	private final String userDisplayName;
	private final Map<BCiSessionUserContextKey, BCiSessionUserContext> userContextMap;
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
			Map<BCiSessionUserContextKey, BCiSessionUserContext> aUserContextMap,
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
			throw new IllegalArgumentException("The user context maps not specified!");
		}
		if (aPrimaryUserContext == null) {
			throw new IllegalArgumentException("The primary context is not specified!");
		}

		userId = aUserId;
		userSessionId = aUserSessionId;
		userDisplayName = aUserDisplayName;
		userContextMap = Collections.unmodifiableMap(aUserContextMap);
		primaryUserContext = aPrimaryUserContext;

		changeUserContext(aPrimaryUserContext.getDepartment(), aPrimaryUserContext.getApplicationModule());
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
	public BCnApplicationModule getCurrentApplicationModule() {
		checkAccess();
		return currentUserContext.getApplicationModule();
	}

	@Override
	public final BCnUserRole getCurrentUserRole() {
		checkAccess();
		return currentUserContext.getUserRole();
	}

	@Override
	public BCcDataId getCurrentDepartmentId() {
		checkAccess();
		return currentUserContext.getDepartmentId();
	}

	@Override
	public BCnDepartment getCurrentDepartment() {
		checkAccess();
		return currentUserContext.getDepartment();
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
	public BCcDataId getCurrentDealerId() {
		checkAccess();
		return currentUserContext.getDealerId();
	}

	@Override
	public BCcDataId getCurrentSalesmanId() {
		checkAccess();
		return currentUserContext.getSalesmanId();
	}

	@Override
	public BCcDataId getCurrentEmulatedSalesmanId() {
		checkAccess();
		return currentUserContext.getEmulatedSalesmanId();
	}

	@Override
	public Set<BCcDataId> getManagedRegionIdSet() {
		checkAccess();
		return currentUserContext.getManagedRegionIdSet();
	}

	@Override
	public Set<BCcDataId> getManagedDistrictIdSet() {
		checkAccess();
		return currentUserContext.getManagedDistrictIdSet();
	}

	@Override
	public boolean isCurrentLastAgreementAccepted() {
		checkAccess();
		return currentUserContext.isLastAgreementAccepted();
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
	public String getCurrentUserContextCode() {
		checkAccess();
		return currentUserContext.getDepartment().getItemCode() + USER_CONTEXT_PART_SEPARATOR + currentUserContext.getModule().getItemCode();
	}

	@Override
	public final BCiSessionUserContext getPrimaryUserContext() {
		checkAccess();
		return primaryUserContext;
	}

	@Override
	public final Map<BCiSessionUserContextKey, BCiSessionUserContext> getUserContextMap() {
		checkAccess();
		return userContextMap;
	}

	@Override
	public final void changeUserContext(String aContextCode) {

		BCiSessionUserContextKey sessionUserContextKey = resolveSessionUserContextKey(aContextCode);
		changeUserContext(sessionUserContextKey);
	}

	@Override
	public void changeUserContext(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule) {
		changeUserContext(new BCcSessionUserContextKey(aDepartment, aApplicationModule));
	}

	private void changeUserContext(BCiSessionUserContextKey aSessionUserContextKey) {
		checkAccess();

		if (aSessionUserContextKey == null) {
			currentUserContext = primaryUserContext;
		}
		else {
			BCiSessionUserContext userContext = userContextMap.get(aSessionUserContextKey);
			if (userContext == null) {
				throw new IllegalArgumentException("There is no user context for the application module [" + aSessionUserContextKey + "]");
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

	@Override
	public boolean checkUserContextAuthorization(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule) {
		checkAccess();

		BCiSessionUserContextKey sessionUserContextKey = new BCcSessionUserContextKey(aDepartment, aApplicationModule);
		return userContextMap.containsKey(sessionUserContextKey);
	}

	private BCiSessionUserContextKey resolveSessionUserContextKey(String aContextCode) {
		if (aContextCode == null) {
			return null;
		}

		String[] keyParts = StringUtils.split(aContextCode, USER_CONTEXT_PART_SEPARATOR);
		if (keyParts.length != 2) {
			throw new IllegalArgumentException("Invalid user context code [" + aContextCode + "] !");
		}

		BCnDepartment department = BCnDepartment.findItem(keyParts[0]);
		BCnApplicationModule module = BCnApplicationModule.findItem(keyParts[1]);

		if (department == null) {
			throw new IllegalArgumentException("Unknown department for the code [" + keyParts[0] + "]!");
		}
		if (module == null) {
			throw new IllegalArgumentException("Unknown application module for the code [" + keyParts[1] + "]!");
		}

		return new BCcSessionUserContextKey(department, module);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
