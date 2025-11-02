package com.bcpraha.prj.hdsm.pl.controller;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerSessionInfoOTO;
import com.bcpraha.prj.hdsm.bl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdSystemInfoOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdSystemInfoOTO;
import com.bcpraha.prj.hdsm.pl.common.BCsControllerHelper;
import com.bcpraha.prj.hdsm.pl.login.BCcBenutzerLoginParameter;
import com.bcpraha.prj.hdsm.pl.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcHomeJstlController}
 * </p>
 * <p>
 * Description: This controller manages basic parameters necessary for correct application load.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 518 $
 * @date 1.2.2013 22:38:30
 */
@Controller
public class BCcHomeJstlController extends BCcAbstractJstlController {

	@Autowired
	private BCcBenutzerLoginParameter userLoginParameter;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCsControllerHelper controllerHelper;

	private static final String IS_USER_NOT_LOGGED_IN = "isUserNotLoggedIn";
	private static final String PARAM_MERGE = "MERGE";
	private static final String PARAM_DEBUG = "DEBUG";
	public static final String PARAM_LOCALE = "LOCALE";
	private static final String PARAM_SSO_TICKET_ID = "UserId";
	public static final String SESSION_BENUTZER_ID = "benutzerId";
	public static final String SESSION_AUTHENTICATED_FOR_SSO_LOGIN = "authenticatedForSsoLogin";
	public static final String BENUTZER_HAS_MULTIPLE_ROLLEN = "benutzerHasMultipleRollen";

	/**
	 * @param aRequest the http request
	 * @param aResponse the http response
	 * @param aIsUserNotLoggedIn indicates whether user has to redirected to a login page
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @param aLocale The locale code
	 * @param aSsoTicketId optional SSO token string
	 * @return model and view
	 */
	@RequestMapping(value = "/home" + EXTENSION_TYPE, method = RequestMethod.GET)
	public ModelAndView home(
			HttpServletRequest aRequest,
			HttpServletResponse aResponse,
			@RequestParam(value = IS_USER_NOT_LOGGED_IN, required = false) Boolean aIsUserNotLoggedIn,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge,
			@RequestParam(value = PARAM_LOCALE, required = false) String aLocale,
			@RequestParam(value = PARAM_SSO_TICKET_ID, required = false) String aSsoTicketId) {
		long logCounter = 0;

		getLog().info((logCounter++) + ": /home.view handler start");

		this.addNoCacheHeaders(aResponse);

		String sessionId = aRequest.getSession().getId();
		sessionId = sessionId != null ? sessionId : "null";
		ModelMap model = new ModelMap();

		BCigdSystemInfoOTO versionInfo = new BCcgdSystemInfoOTO();
		versionInfo.setApplicationVersion(BCsApplicationConfiguration.getApplicationVersion());
		versionInfo.setBuildVersion(BCsApplicationConfiguration.getBuildVersion());
		versionInfo.setBuildDate(BCsApplicationConfiguration.getBuildDate());
		model.put("versionInfo", getJsonSerializer().generateJson(versionInfo));

		getLog().info(
				(logCounter++) + ": [" + sessionId + "] this.isSsoAllowedWithoutLogin(): " + this.isSsoAllowedWithoutLogin()
						+ ", this.sessionFacade.getUrlLoginPage(): " + this.sessionFacade.getUrlLoginPage());

		Boolean isAuthenticatedForSsoLogin = (Boolean) clientSession.removeAttributeFromFlashMap(SESSION_AUTHENTICATED_FOR_SSO_LOGIN);

		// If user has to be relogged, store this information and redirect the page
		if (Boolean.TRUE.equals(aIsUserNotLoggedIn) || StringUtils.isNotEmpty(aSsoTicketId)) {

			if (StringUtils.isNotEmpty(aSsoTicketId)) {
				getLog().info((logCounter++) + ": [" + sessionId + "] Not empty aSsoTicketId(" + aSsoTicketId + ") on start");
				Long benutzerIdFromFlashMap = (Long) clientSession.removeAttributeFromFlashMap(SESSION_BENUTZER_ID);
				if (this.userLoginParameter.getSsoTicketId() == null || !this.userLoginParameter.getSsoTicketId().equals(aSsoTicketId)) {
					// When the SSO ID is filled and is different from current SSO ID we need an entirely new login
					this.sessionFacade.logout();
					aRequest.getSession().invalidate();
					getLog().info(
							(logCounter++) + ": [" + sessionId + "] Session was invalidated: new ssoTicketId(" + aSsoTicketId + ") ssoTicketId(" + (
									this.userLoginParameter.getSsoTicketId() != null ? this.userLoginParameter.getSsoTicketId() : "null") + ")");
				}
				else {
					getLog().info((logCounter++) + ": [" + sessionId + "] ticketId is the same, NO invalidate");
				}

				getLog().info((logCounter++) + ": [" + sessionId + "] session login parameter ssoTicketId will be updated");
				// Store the SSO ID and locale through the redirect
				this.userLoginParameter.setSsoTicketId(aSsoTicketId);
				clientSession.addFlashAttribute(PARAM_SSO_TICKET_ID, aSsoTicketId);
				clientSession.addFlashAttribute(PARAM_LOCALE, getUserLocale(aLocale));
				if (Boolean.TRUE.equals(isAuthenticatedForSsoLogin)) {
					// session flash attribute is put back because of check in next home view handler
					clientSession.addFlashAttribute(SESSION_AUTHENTICATED_FOR_SSO_LOGIN, true);
				}
				if (benutzerIdFromFlashMap != null) {
					// benutzerId session flash attribute is put back because of use in read benutzer login possibilities
					clientSession.addFlashAttribute(SESSION_BENUTZER_ID, benutzerIdFromFlashMap);
				}
			}
			this.userLoginParameter.setReloginRequired(true);

			model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(this.prepareUrlParams(aDebug, aMerge)));

			getLog().info(
					logCounter + ": /home.view handler redirect to /home.view" + this.controllerHelper.buildUrlParams(this.prepareUrlParams(
							aDebug,
							aMerge)));
			// Redirect to home page
			return new ModelAndView("redirect", model);
		}

		// Restore the SSO ID and locale
		String ssoTicketId = (String) clientSession.removeAttributeFromFlashMap(PARAM_SSO_TICKET_ID);
		Locale benutzerLocale = (Locale) clientSession.removeAttributeFromFlashMap(PARAM_LOCALE);
		BCiBenutzerSessionInfoOTO benutzerSessionInfoOTO = null;

		this.putApplicationConfigurationToModelMap(aDebug, aMerge, model);

		if (ssoTicketId != null && (this.isSsoAllowedWithoutLogin() || Boolean.TRUE.equals(isAuthenticatedForSsoLogin))) {
			try {
				// Check if a user session is already present
				getLog().info((logCounter++) + ": [" + sessionId + "] Check if a user session is already present");
				if (sessionFacade.isBenutzerLogged()) {
					benutzerSessionInfoOTO = sessionFacade.getBenutzerSessionInfo();
				}
			}
			catch (BCxUserNotLoggedInException e) {
				if (ssoTicketId == null) {
					getLog().info(
							(logCounter++) + ": [" + sessionId
									+ "] catch (BCxUserNotLoggedInException e) -> throw BCrgHDSMBundle.KEINE_SESSION_UND_SSO_USERID_NICHT_ANGEGEBEN_!!!");
					// Session expired/not present and no SSO ID received
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.KEINE_SESSION_UND_SSO_USERID_NICHT_ANGEGEBEN_), null);
				}
			}

			// Authentication via UserId
			getLog().info((logCounter++) + ": [" + sessionId + "] ssoTicketId (" + ssoTicketId + ") is known, trying to log in");
			Long benutzerId = ssoTicketId == null ? null : sessionFacade.authenticateBenutzer(ssoTicketId);
			getLog().info((logCounter++) + ": [" + sessionId + "] benutzerId (" + benutzerId + ") for ssoTicketId");
			if (benutzerSessionInfoOTO == null || (benutzerId != null && !benutzerSessionInfoOTO.getIdBenutzer().equals(benutzerId))) {

				if (benutzerId == null) {
					getLog().info((logCounter++) + ": [" + sessionId + "] benutzerId is null after authentication!");
					throw new BCxLocalizableException(
							BCsLocalizator.getText(BCrgHDSMBundle.BENUTZER_ID_FUR_DIE_AUSWAHL_DER_ROLLE_IST_NICHT_VERFUGBAR__),
							null);
				}
				// Session either does not exists or the benutzer came with a different SSO ID
				BCiBenutzerLoginPossibilityOTO[] benutzerLoginPossibilities = sessionFacade.getBenutzerLoginPossibilities(benutzerId);

				if (benutzerLoginPossibilities.length == 1) {
					getLog().info((logCounter++) + ": [" + sessionId + "] Benutzer(" + benutzerId + ") has single role trying to log in");
					// Login as the single possible role
					sessionFacade.login(
							benutzerId,
							benutzerLoginPossibilities[0].getBenutzerRolle(),
							benutzerLocale != null ? benutzerLocale : BCsCommonConsts.DEFAULT_LOCALE,
							BCsCommonConsts.DEFAULT_TIME_ZONE,
							true
					);
				}
				else {
					// The user has more possible roles, wee need to display a login role dialog
					model.put(BENUTZER_HAS_MULTIPLE_ROLLEN, "true");
					getLog().info(
							(logCounter++) + ": [" + sessionId + "] Benutzer(" + benutzerId + ") has multiple roles front end shows roles dialog");
					// Store the userID and locale for later use ({@link BCcLoginJsonController#login(ModelMap,
					// BCnUserRole, boolean)})
					if (benutzerId == null) {
						throw new BCxLocalizableException(
								BCsLocalizator.getText(BCrgHDSMBundle.BENUTZER_ID_FUR_DIE_AUSWAHL_DER_ROLLE_IST_NICHT_VERFUGBAR__),
								null);
					}
					clientSession.addFlashAttribute(SESSION_BENUTZER_ID, benutzerId);
					clientSession.addFlashAttribute(PARAM_LOCALE, getUserLocale(aLocale));
				}
			}
		}

		// We show the message if the user has not been logged in. Then we remove this information.
		String loginMsg = "";
		if (Boolean.TRUE.equals(this.userLoginParameter.isReloginRequired())) {
			loginMsg = BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_USERNOTLOGGED_TEXT);
			this.userLoginParameter.setReloginRequired(null);
		}
		model.put("loginMsg", loginMsg);

		BCiBenutzerSessionInfoOTO locUserSessionInfoOTO = null;

		// check if the user logged in, if not redirect to login page
		if (sessionFacade.isBenutzerLogged()) {
			locUserSessionInfoOTO = sessionFacade.getBenutzerSessionInfo();

			getLog().info((logCounter++) + ": [" + sessionId + "] logged user: " + locUserSessionInfoOTO.getDisplayName());
		}
		else {
			// Predefined user pswd if the develop mode is turned on
			model.put("loginDefaultUserName", BCsApplicationConfiguration.getDefaultUserName());
			model.put("loginDefaultUserPswd", BCsApplicationConfiguration.getDefaultUserPswd());

			if (ssoTicketId == null) {
				// user is not logged and does not have sso ticket - redirect to login page
				if (this.isSsoAllowedWithoutLogin() || Boolean.TRUE.equals(isAuthenticatedForSsoLogin)) {
					getLog().info((logCounter++) + ": [" + sessionId + "] User is not logged and does not have sso ticket - redirect to login page");
					// redirect to login page only if user was authenticated for sso login
					// session flash attribute is put back because of check in login view handler
					clientSession.addFlashAttribute(SESSION_AUTHENTICATED_FOR_SSO_LOGIN, true);
					model.put(
							"urlPage",
							this.sessionFacade.getUrlLoginPage() + this.controllerHelper.buildUrlParams(this.prepareUrlParams(aDebug, aMerge)));
					getLog().info((logCounter++) + ": [" + sessionId + "] /home.view redirect to " + this.sessionFacade.getUrlLoginPage()
							+ this.controllerHelper.buildUrlParams(this.prepareUrlParams(aDebug, aMerge)));
					return new ModelAndView("redirect", model);
				}
			}
			else {
				getLog().info(
						(logCounter++) + ": [" + sessionId + "] User is still not logged in but ssoTicketId(" + ssoTicketId
								+ ") is known (login failed or still waiting for choosing user role)");
				clientSession.addFlashAttribute(PARAM_SSO_TICKET_ID, ssoTicketId);
			}
		}

		getLog().info(
				(logCounter++) + ": [" + sessionId
						+ "] User should be logged in (application should start) or still waiting for choosing user role or login with username and password.");
		model.put("benutzerInfo", this.getJsonSerializer().generateJson(locUserSessionInfoOTO));
				model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());
		model.put("isTestEnvironment", BCsApplicationConfiguration.isTestEnvironment());
		model.put("isUserNotLoggedIn", aIsUserNotLoggedIn);

		getLog().info((logCounter++) + ": [" + sessionId + "] /home.view handler end");
		return new ModelAndView("home", model);
	}

	/**
	 * When login page is called, list of available session IDs is returned.
	 *
	 * @param aResponse the http response
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @return model and view
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = RequestMethod.GET)
	public ModelAndView login(
			HttpServletResponse aResponse,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge
	) {
		ModelMap model = new ModelMap();
		this.putApplicationConfigurationToModelMap(aDebug, aMerge, model);
		this.addNoCacheHeaders(aResponse);
		Boolean isAuthenticatedForSsoLogin = (Boolean) clientSession.removeAttributeFromFlashMap(SESSION_AUTHENTICATED_FOR_SSO_LOGIN);
		if (this.isSsoAllowedWithoutLogin() || Boolean.TRUE.equals(isAuthenticatedForSsoLogin)) {
			// session flash attribute is put back because of check in home view handler with ticketId
			clientSession.addFlashAttribute(SESSION_AUTHENTICATED_FOR_SSO_LOGIN, true);
			model.put("sessionIds", this.sessionFacade.getSsoTickets());

			//model.put("sessionIds", getJsonSerializer().convertObjectToJSONArray(this.sessionFacade.getSsoTickets()));
		}
		else {
			model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(this.prepareUrlParams(aDebug, aMerge)));
			// Redirect to home page
			return new ModelAndView("redirect", model);
		}
		return new ModelAndView("login", model);
	}

	/**
	 * When logout page is called, just the logout message is displayed.
	 *
	 * @param aResponse the http response
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @return model and view
	 */
	@RequestMapping(value = "/logout" + EXTENSION_TYPE, method = RequestMethod.GET)
	public ModelAndView logout(
			HttpServletResponse aResponse,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge
	) {
		ModelMap model = new ModelMap();
		this.putApplicationConfigurationToModelMap(aDebug, aMerge, model);
		this.addNoCacheHeaders(aResponse);
		Boolean isAuthenticatedForSsoLogin = (Boolean) clientSession.removeAttributeFromFlashMap(SESSION_AUTHENTICATED_FOR_SSO_LOGIN);
		if (this.isSsoAllowedWithoutLogin() || Boolean.TRUE.equals(isAuthenticatedForSsoLogin)) {
			// session flash attribute is put back because of check in home view handler with ticketId
			clientSession.addFlashAttribute(SESSION_AUTHENTICATED_FOR_SSO_LOGIN, true);
		}
		else {
			model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(this.prepareUrlParams(aDebug, aMerge)));
			// Redirect to home page
			return new ModelAndView("redirect", model);
		}
		return new ModelAndView("logout", model);
	}

	/**
	 * Puts some application configuration parameters to model map.
	 *
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @param aModelMap model map to fill
	 */
	private void putApplicationConfigurationToModelMap(String aDebug, String aMerge, ModelMap aModelMap) {
		String debugMode = aDebug != null ? aDebug : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isDebugSource());
		String mergeMode = aMerge != null ? aMerge : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isMergeSource());
		aModelMap.put("useDebugSources", debugMode);
		aModelMap.put("useMergedResources", mergeMode);
	}

	/**
	 * Prepares url parameters.
	 *
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @return Map of url params.
	 */
	private Map<String, String> prepareUrlParams(String aDebug, String aMerge) {
		Map<String, String> urlParams = new HashMap<>();
		if (!StringUtils.isEmpty(aDebug)) {
			urlParams.put(PARAM_DEBUG, aDebug);
		}
		if (!StringUtils.isEmpty(aMerge)) {
			urlParams.put(PARAM_MERGE, aMerge);
		}
		return urlParams;
	}

	private Locale getUserLocale(String aLocale) {
		Locale userLocale = BCsCommonConsts.DEFAULT_LOCALE;
		if (aLocale != null) {
			String[] parts = aLocale.split("_");
			if (parts.length == 1) {
				userLocale = new Locale(parts[0]);
			}
			else {
				userLocale = new Locale(parts[0], parts[1]);
			}
		}
		return userLocale;
	}

	/**
	 * Add no-cache headers to http response
	 *
	 * @param aResponse the http response
	 */
	private void addNoCacheHeaders(HttpServletResponse aResponse) {
		aResponse.addHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		aResponse.addHeader("Pragma", "no-cache");
		aResponse.addHeader("Expires", "0");
	}

	/**
	 * Determines if sso authentication is allowed without login with username and password.
	 *
	 * @return True if sso authentication is allowed without login with username and password, otherwise false.
	 */
	private boolean isSsoAllowedWithoutLogin() {
		return sessionFacade.isHyundaiSso();
	}

	/**
	 * Logs content of the session flash map.
	 *
	 * @param aLogger logger instance.
	 * @param aFlashMapAttributes session flash map to be written.
	 */
	public static void logFlashMapAttributes(Logger aLogger, Map<String, Object> aFlashMapAttributes) {
		logFlashMapAttributes(aLogger, aFlashMapAttributes, "");
	}

	/**
	 * Logs content of the session flash map.
	 *
	 * @param aLogger logger instance.
	 * @param aFlashMapAttributes session flash map to be written.
	 * @param aLocationInfo additional message info.
	 */
	public static void logFlashMapAttributes(Logger aLogger, Map<String, Object> aFlashMapAttributes, String aLocationInfo) {
		String flashMapContent = "clientSession.getFlashMapAttributes (" + aLocationInfo + "):\n";
		if (aFlashMapAttributes != null) {
			if (aFlashMapAttributes.size() == 0) {
				flashMapContent += "empty";
			}
			else {
				for (Map.Entry<String, Object> entry : aFlashMapAttributes.entrySet()) {
					flashMapContent += entry.getKey() + ": " + (entry.getValue() != null ? entry.getValue().toString() : "null") + "\n";
				}
			}
		}
		else {
			flashMapContent += "null";
		}
		aLogger.info(flashMapContent);
	}

}
