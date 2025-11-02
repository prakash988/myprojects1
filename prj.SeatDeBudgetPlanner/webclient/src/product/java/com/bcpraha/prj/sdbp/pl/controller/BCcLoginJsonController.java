package com.bcpraha.prj.sdbp.pl.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;

/**
 * <p>
 * Title: {@link BCcLoginJsonController}
 * </p>
 * <p>
 * Description: Login JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @since Oct 8, 2014 9:55:51 AM
 */
@Controller
@RequestMapping(value = "/login")
public class BCcLoginJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	/**
	 * @param aModelMap map with output data
	 * @param aUserRole identifier of the user role
	 * @param aLanguage the language
	 * @param aForceLogout indicates whether is required force logout
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void login(
			ModelMap aModelMap,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "language", required = false) BCnLanguage aLanguage,
			@RequestParam(value = "forceLogout") boolean aForceLogout) {

		sessionFacade.updateLoggedUser(
				aUserRole,
				aLanguage,
				aForceLogout);

		fillUserSessionInfo(aModelMap);
	}

	/**
	 * Change user login possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aUserRole identifier of the user role
	 * @param aLanguage the language
	 */
	@RequestMapping(value = "/changeUserLoginPossibility" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void changeUserLoginPossibility(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "language", required = false) BCnLanguage aLanguage) {

		sessionFacade.updateLoggedUser(
				aUserRole,
				aLanguage,
				true);
	}

	/**
	 * Reads user login data
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readUserLoginData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserLoginData(
			ModelMap aModelMap) {

		BCiUserLoginDataOTO userLoginDataOTO = sessionFacade.getUserLoginData();
		getJsonSerializer().fillConvertedBasicData(aModelMap, userLoginDataOTO);
	}

	/**
	 * Reads user session info
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readUserSessionInfo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readUserSessionInfo(ModelMap aModelMap) {
		fillUserSessionInfo(aModelMap);
	}

	/**
	 * Reads portlet layout
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readPortletLayout" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPortletLayout(ModelMap aModelMap) {
		List<List<BCiPortletInfoOTO>> portletLayout = sessionFacade.getPortletLayout();
		getJsonSerializer().fillConvertedList(aModelMap, portletLayout);
	}

	private void fillUserSessionInfo(ModelMap aModelMap) {
		BCiUserSessionInfoOTO userSessionInfo = sessionFacade.getUserSessionInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, userSessionInfo);
	}

	/**
	 * Logout user by invalidating his session.
	 *
	 * @param aModelMap model map to be filled in
	 * @param aShowLogoutPage show logout page
	 * @param aRequest HTTP request
	 * @param aIsTimeout is timeout
	 */
	@RequestMapping(value = "/logout" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void logout(
			ModelMap aModelMap,
			boolean aShowLogoutPage,
			HttpServletRequest aRequest,
			@RequestParam(value = "isTimeout", required = true) boolean aIsTimeout) {
		sessionFacade.logout(aIsTimeout ? BCnLogoutType.TIMEOUT : BCnLogoutType.USER);
		aRequest.getSession().invalidate();
	}

	/**
	 * Keep alive session
	 *
	 * @param aModelMap model map to be filled in
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/keepAlive" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void keepAlive(ModelMap aModelMap, HttpServletRequest aRequest) {
		// the session expiration countdown is automatically refreshed - no implementation is needed
	}
}
