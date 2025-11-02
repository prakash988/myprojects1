package com.bcpraha.prj.sdsc.pl.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.sdsc.pl.common.BCsControllerHelper;
import com.bcpraha.prj.sdsc.pl.session.BCiClientSession;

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
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	private static final String PARAM_MERGE = "MERGE";
	private static final String PARAM_DEBUG = "DEBUG";
	private static final String PARAM_DEPARTMENT = "DEPARTMENT";
	private static final String PARAM_MODULE = "MODULE";
	private static final String PARAM_PROFILE = "PROFILE";
	private static final String PARAM_SSO_SESSION_ID = "SESSIONID";
	private static final String PARAM_SSO_TICKET_ID = "TICKETID";

	private ModelAndView getRedirectionModel(
			HttpServletRequest aRequest,
			String aDebug,
			String aMerge,
			String aSsoSessionId,
			String aSsoTicketId,
			String aDepartment,
			String aModule,
			String aBuildProfile) {

		ModelMap model = new ModelMap();

		BCnApplicationModule module = StringUtils.isNotEmpty(aModule) ? BCnApplicationModule.valueOf(aModule) : null;
		BCnDepartment department = StringUtils.isNotEmpty(aDepartment) ? BCnDepartment.valueOf(aDepartment) : null;
		boolean sessionInvalidationNecessary = isSessionInvalidationNecessary(aSsoSessionId, aSsoTicketId, module);
		// When the SSO ID is filled we need an entirely new login
		if (sessionInvalidationNecessary) {
			aRequest.getSession().invalidate();
		}

		// Store the SSO ID and the module through the redirect
		clientSession.addFlashAttribute(PARAM_SSO_SESSION_ID, aSsoSessionId);
		clientSession.addFlashAttribute(PARAM_SSO_TICKET_ID, aSsoTicketId);
		clientSession.addFlashAttribute(PARAM_MODULE, aModule);
		clientSession.addFlashAttribute(PARAM_DEPARTMENT, aDepartment);

		// Get rid of the sensitive URL params
		Map<String, String> urlParams = new HashMap<>();
		if (StringUtils.isNotEmpty(aDebug)) {
			urlParams.put(PARAM_DEBUG, aDebug);
		}
		if (StringUtils.isNotEmpty(aMerge)) {
			urlParams.put(PARAM_MERGE, aMerge);
		}
		if (StringUtils.isNotEmpty(aBuildProfile)) {
			urlParams.put(PARAM_PROFILE, aBuildProfile);
		}
		if (StringUtils.isNotEmpty(aDepartment)) {
			urlParams.put(PARAM_DEPARTMENT, aDepartment);
		}

		model.put("urlPage", "/" + BCsControllerHelper.buildUrlParams(urlParams));

		return new ModelAndView("redirect", model);
	}

	/**
	 * @param aModule the app context
	 * @param aRequest the http request
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @param aBuildProfile /the name of Sencha build profile [classic, modern]
	 * @param aSsoSessionId optional SSO token string
	 * @param aSsoTicketId optional SSO ticket id
	 * @param aDepartment department
	 * @return model and view
	 */
	@RequestMapping(value = "/{aModule}/", method = RequestMethod.GET)
	public ModelAndView contextHome(
			HttpServletRequest aRequest,
			@PathVariable String aModule,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge,
			@RequestParam(value = PARAM_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_SSO_SESSION_ID, required = false) String aSsoSessionId,
			@RequestParam(value = PARAM_SSO_TICKET_ID, required = false) String aSsoTicketId,
			@RequestParam(value = PARAM_DEPARTMENT, required = false) String aDepartment) {
		return this.getRedirectionModel(aRequest, aDebug, aMerge, aSsoSessionId, aSsoTicketId, aDepartment, aModule, aBuildProfile);
	}

	/**
	 * @param aRequest the http request
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @param aBuildProfile /the name of Sencha build profile [classic, modern]
	 * @param aSsoSessionId optional SSO token string
	 * @param aSsoTicketId optional SSO ticket id
	 * @param aDepartment department
	 * @param aModule module
	 * @return model and view
	 */
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ModelAndView home(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge,
			@RequestParam(value = PARAM_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_SSO_SESSION_ID, required = false) String aSsoSessionId,
			@RequestParam(value = PARAM_SSO_TICKET_ID, required = false) String aSsoTicketId,
			@RequestParam(value = PARAM_DEPARTMENT, required = false) String aDepartment,
			@RequestParam(value = PARAM_MODULE, required = false) String aModule) {

		ModelMap model = new ModelMap();

		if (StringUtils.isNotEmpty(aSsoSessionId) || StringUtils.isNotEmpty(aSsoTicketId) || StringUtils.isNotEmpty(aModule)) {
			return getRedirectionModel(aRequest, aDebug, aMerge, aSsoSessionId, aSsoTicketId, aDepartment, aModule, aBuildProfile);
		}

		// Restore the SSO ID and the module
		String ssoSessionId = (String) clientSession.removeAttributeFromFlashMap(PARAM_SSO_SESSION_ID);
		String ssoTicketId = (String) clientSession.removeAttributeFromFlashMap(PARAM_SSO_TICKET_ID);
		String moduleName = (String) clientSession.removeAttributeFromFlashMap(PARAM_MODULE);
		BCiUserSessionInfoOTO userSessionInfoOTO = null;

		String departmentName = aDepartment;
		if (StringUtils.isEmpty(departmentName)) {
			departmentName = (String) clientSession.removeAttributeFromFlashMap(PARAM_DEPARTMENT);
		}

		try {
			// Check if a user session is already present
			userSessionInfoOTO = sessionFacade.getUserSessionInfo();
		}
		catch (BCxUserNotLoggedInException e) {
			if (ssoSessionId == null && ssoTicketId == null) {
				// Session expired/not present and no SSO ID or TICKET ID received
				throw new BCxLocalizableException("No session and SSO ID/TICKET ID not provided!");
			}
		}

		BCcDataId userId = ssoSessionId == null && ssoTicketId == null ? null : sessionFacade.authenticateUser(ssoSessionId, ssoTicketId);
		BCnDepartment department = StringUtils.isNotEmpty(departmentName) ? BCnDepartment.valueOf(departmentName) : null;
		BCnApplicationModule module = StringUtils.isNotEmpty(moduleName) ? BCnApplicationModule.valueOf(moduleName) : null;

		if (userSessionInfoOTO == null || (userId != null && !userSessionInfoOTO.getUserId().equals(userId))) {

			department = department == null ? BCnDepartment.NEW_CARS : department;
			module = module == null ? BCnApplicationModule.COMMUNITY : module;

			// The user has more possible roles, wee need to display a login dialog
			model.put("needsLogin", "true");
			// Store the userID/module for later use ({@link BCcLoginJsonController#login(ModelMap,
			// BCnUserRole, boolean)})
			clientSession.addFlashAttribute("userId", userId);
			clientSession.addFlashAttribute("departmentValue", department);
			clientSession.addFlashAttribute("applicationModule", module);
		}
		else {
			module = module == null ? userSessionInfoOTO.getApplicationModule() : module;
			department = department == null ? userSessionInfoOTO.getDepartment() : department;

			if (!BCsObjectUtils.objectsEqual(userSessionInfoOTO.getApplicationModule(), module)
					|| !BCsObjectUtils.objectsEqual(userSessionInfoOTO.getDepartment(), department)) {
				// User is already logged for other module
				boolean userAuthorized = sessionFacade.checkUserAuthorization(department, module);
				if (!userAuthorized) {
					sessionFacade.login(
							userSessionInfoOTO.getUserId(),
							userSessionInfoOTO.getUserRole(),
							department,
							BCnMandant.SEAT,
							module,
							BCsCommonConsts.DEFAULT_LOCALE,
							BCsCommonConsts.DEFAULT_TIME_ZONE,
							false);
				}
				sessionFacade.changeUserContext(department, module);
			}
		}

		String debugMode = aDebug != null ? aDebug : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isDebugSource());
		String mergeMode = aMerge != null ? aMerge : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isMergeSource());
		String buildProfile;

		// the salesman module is supported only in classic toolkit
		if (BCnApplicationModule.SALESMAN.equals(module)) {
			buildProfile = "classic";
		}
		else {
			buildProfile = aBuildProfile != null ? aBuildProfile : BCsApplicationConfiguration.getBuildProfile();
//			if (department != null) {
//				buildProfile = (department.equals(BCnDepartment.NEW_CARS))
//						? "modern-nc"
//						: "modern-as";
//			}
		}

		String buildType = "development"; // The buildType ["development", "testing", "production"]

		if ("true".equals(mergeMode)) {
			if ("true".equals(debugMode)) {
				buildType = "testing";
			}
			else {
				buildType = "production";
			}
		}
		clientSession.addFlashAttribute("buildType", buildType);

		// Add the application launch params to the model
		model.put("useDebugSources", debugMode);
		model.put("useMergedResources", mergeMode);
		model.put("buildProfile", buildProfile);
		model.put("buildType", buildType);
		model.put("applicationModule", module.getName());
		model.put("versionInfo", getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));
		model.put("minimalLayoutTypeCode", BCsApplicationConfiguration.getMinimalLayoutType().getLayoutCode());

		if (department != null) {
			model.put("department", department.getName());
		}

		return new ModelAndView("home", model);
	}

	private boolean isSessionInvalidationNecessary(
			String aSsoSessionId,
			String aSsoTicketId,
			BCnApplicationModule aApplicationModule) {

		if (StringUtils.isNotEmpty(aSsoSessionId) || StringUtils.isNotEmpty(aSsoTicketId) || !BCnApplicationModule.SALESMAN.equals(
				aApplicationModule)) {
			return true;
		}

		BCiUserSessionInfoOTO userSessionInfo;
		try {
			// Check if a user session is already present
			userSessionInfo = sessionFacade.getUserSessionInfo();
		}
		catch (BCxUserNotLoggedInException e) {
			return true;
		}

		if (!BCnApplicationModule.COMMUNITY.equals(userSessionInfo.getApplicationModule())) {
			return true;
		}

		return false;
	}
}
