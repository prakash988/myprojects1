package com.bcpraha.prj.hdsm.pl.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerSessionInfoOTO;
import com.bcpraha.prj.hdsm.pl.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcLoginJsonController}
 * </p>
 * <p>
 * Description: Login controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 8.2.2013 14:08:03
 */

@Controller
@RequestMapping(value = "/login")
public class BCcLoginJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	/**
	 * Authorization benutzer to the application.
	 *
	 * @param aModelMap map with output data
	 * @param aLoginName name of the benutzer
	 * @param aPassword the password
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/authenticate" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void authenticate(
			ModelMap aModelMap,
			@RequestParam(value = "loginName", required = true) String aLoginName,
			@RequestParam(value = "password", required = true) String aPassword) throws Exception {

		getLog().info("Authenticate benutzer with login, password.");
		Long benutzerId = this.sessionFacade.authenticateBenutzer(aLoginName, aPassword);

		resolveLoginProcess(aModelMap, benutzerId, true);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aBenutzerRolle identifier of the benutzer role
	 * @param aForceLogout indicates whether is required force logout
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void login(
			ModelMap aModelMap,
			@RequestParam(value = "benutzerRolle") BCnBenutzerRolle aBenutzerRolle,
			@RequestParam(value = "forceLogout") boolean aForceLogout) {

		Locale benutzerLocale = (Locale) clientSession.removeAttributeFromFlashMap(BCcHomeJstlController.PARAM_LOCALE);
		Long benutzerId = (Long) clientSession.removeAttributeFromFlashMap(BCcHomeJstlController.SESSION_BENUTZER_ID);
		getLog().info("Login with benutzerId(" + benutzerId + ").");

		this.sessionFacade.login(
				benutzerId,
				aBenutzerRolle,
				benutzerLocale != null ? benutzerLocale : BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				aForceLogout);

		fillUserSessionInfo(aModelMap);
	}

	/**
	 * Authorization benutzer to the application for login with sso user.
	 *
	 * @param aModelMap map with output data
	 * @param aLoginName name of the benutzer
	 * @param aPassword the password
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/authenticateForSsoLogin" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void authenticateForSsoLogin(
			ModelMap aModelMap,
			@RequestParam(value = "loginName", required = true) String aLoginName,
			@RequestParam(value = "password", required = true) String aPassword) throws Exception {

		try {
			getLog().info("Login with username, paassword.");
			this.sessionFacade.authenticateBenutzer(aLoginName, aPassword);
			clientSession.addFlashAttribute(BCcHomeJstlController.SESSION_AUTHENTICATED_FOR_SSO_LOGIN, true);
			aModelMap.put("authenticationSuccess", true);
		}
		catch (Exception e) {
			clientSession.addFlashAttribute(BCcHomeJstlController.SESSION_AUTHENTICATED_FOR_SSO_LOGIN, false);
			aModelMap.put("authenticationSuccess", false);
		}
	}

	/**
	 * Change benutzer login possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aBenutzerRolle identifier of the benutzer role
	 */
	@RequestMapping(value = "/changeBenutzerLoginPossibility" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void changeBenutzerLoginPossibility(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "benutzerRolle", required = true) BCnBenutzerRolle aBenutzerRolle) {
		BCiBenutzerSessionInfoOTO userSessionInfo = sessionFacade.getBenutzerSessionInfo();
		Long benutzerId = userSessionInfo.getIdBenutzer();

		this.sessionFacade.logout();
		aRequest.getSession().invalidate();

		this.sessionFacade.login(
				benutzerId,
				aBenutzerRolle,
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				true);
	}

	/**
	 * Reads user login possibilities
	 *
	 * @param aModelMap model map
	 * @param aRequest HTTP request
	 * @throws Exception e
	 */
	@RequestMapping(value = "/readBenutzerLoginPossibilities" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerLoginPossibilities(ModelMap aModelMap, HttpServletRequest aRequest) throws Exception {
		String sessionId = aRequest.getSession().getId();
		Long benutzerId = (Long) clientSession.removeAttributeFromFlashMap(BCcHomeJstlController.SESSION_BENUTZER_ID);
		getLog().info("[" + sessionId + "] Reading benutzer(" + benutzerId + ") roles.");
		/* add benutzerId back to session flash map for use in /login request mapping */
		clientSession.addFlashAttribute(BCcHomeJstlController.SESSION_BENUTZER_ID, benutzerId);
		BCiBenutzerLoginPossibilityOTO[] benutzerLoginPossibilities = sessionFacade.getBenutzerLoginPossibilities(benutzerId);
		//var benutzerLoginPossibilitiesJson = getJsonSerializer().generateJson(benutzerLoginPossibilities);
		aModelMap.put("benutzerLoginPossibilities", benutzerLoginPossibilities);
	}

	/**
	 * Authorize benutzer in different context
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aBenutzerId the identifier of the benutzer
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/authorizeBenutzer" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void authorizeBenutzer(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "benutzerId", required = true) Long aBenutzerId) throws Exception {

		boolean benutzerIsAuthorized = this.sessionFacade.checkBenutzerAuthorization();

		if (!benutzerIsAuthorized) {
			resolveLoginProcess(aModelMap, aBenutzerId, false);
		}

		aModelMap.put("alreadyLogged", benutzerIsAuthorized);
	}

	/**
	 * Logout benutzer by invalidating his session.
	 *
	 * @param aModelMap model map to be filled in
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/logout" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void logout(ModelMap aModelMap, HttpServletRequest aRequest) {
		String sessionId = aRequest.getSession().getId();
		sessionFacade.logout();
		aRequest.getSession().invalidate();
		getLog().info("[" + sessionId + "] Logout is called.");
	}

	/**
	 * Resolves login process
	 *
	 * @param aModelMap model map
	 * @param aBenutzerId identifier of the benutzer
	 * @param aForceLogout indicates force logout
	 */
	private void resolveLoginProcess(ModelMap aModelMap, Long aBenutzerId, boolean aForceLogout) {

		if (aBenutzerId == null) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.BENUTZER_ID_FUR_DIE_AUSWAHL_DER_ROLLE_IST_NICHT_VERFUGBAR__),
					null);
		}
		getLog().info("Resolving login process with benutzerId(" + aBenutzerId + ").");
		BCiBenutzerLoginPossibilityOTO[] benutzerLoginPossibilities = sessionFacade.getBenutzerLoginPossibilities(aBenutzerId);

		/* benutzer has only one benutzer possibilities */
		if (benutzerLoginPossibilities.length == 1) {

			sessionFacade.login(
					aBenutzerId,
					benutzerLoginPossibilities[0].getBenutzerRolle(),
					BCsCommonConsts.DEFAULT_LOCALE,
					BCsCommonConsts.DEFAULT_TIME_ZONE,
					aForceLogout);
		}

		//JSON benutzerLoginPossibilitiesJson = getJsonSerializer().convertObjectToJSONArray(benutzerLoginPossibilities);
		clientSession.addFlashAttribute(BCcHomeJstlController.SESSION_BENUTZER_ID, aBenutzerId);
		aModelMap.put("benutzerLoginPossibilities", benutzerLoginPossibilities);
	}

	/**
	 * Gets benutzer session info
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/readBenutzerSessionInfo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerSessionInfo(ModelMap aModelMap, HttpServletRequest aRequest) {
		String sessionId = aRequest.getSession().getId();
		getLog().info("[" + sessionId + "] readBenutzerSessionInfo is called");
		fillUserSessionInfo(aModelMap);
	}

	private void fillUserSessionInfo(ModelMap aModelMap) {
		BCiBenutzerSessionInfoOTO userSessionInfo = sessionFacade.getBenutzerSessionInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, userSessionInfo);
	}

}
