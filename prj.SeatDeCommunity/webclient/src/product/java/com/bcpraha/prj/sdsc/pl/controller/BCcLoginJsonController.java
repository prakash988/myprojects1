package com.bcpraha.prj.sdsc.pl.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.pl.session.BCiClientSession;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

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
 * @date Oct 8, 2014 9:55:51 AM
 */
@Controller
@RequestMapping(value = "/login")
public class BCcLoginJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * @param aModelMap map with output data
	 * @param aUserRole identifier of the user role
	 * @param aDepartment department
	 * @param aForceLogout indicates whether is required force logout
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void login(
			ModelMap aModelMap,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "department") BCnDepartment aDepartment,
			@RequestParam(value = "forceLogout", required = false) boolean aForceLogout) {

		BCcDataId userId = (BCcDataId) clientSession.removeAttributeFromFlashMap("userId");
		BCnApplicationModule module = (BCnApplicationModule) clientSession.removeAttributeFromFlashMap("applicationModule");

		this.sessionFacade.login(
				userId,
				aUserRole,
				aDepartment,
				BCnMandant.SEAT,
				module,
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				aForceLogout);

		fillUserSessionInfo(aModelMap);
	}

	/**
	 * Change user login possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aUserRole identifier of the user role
	 * @param aDepartment department
	 */
	@RequestMapping(value = "/changeUserLoginPossibility" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void changeUserLoginPossibility(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "department") BCnDepartment aDepartment) {

		/* HPTASK roman.kunovsky 30. 9. 2016 14:31:18 Parameterize the module */
		BCnApplicationModule module = BCnApplicationModule.COMMUNITY;

		BCcDataId userId = sessionFacade.getCurrentUserId();
		aRequest.getSession().invalidate();
		this.sessionFacade.login(
				userId,
				aUserRole,
				aDepartment,
				BCnMandant.SEAT,
				module,
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				true);
	}

	/**
	 * Reads user login possibilities
	 *
	 * @param aModelMap model map
	 * @param aUserId user ID
	 */
	@RequestMapping(value = "/readUserLoginPossibilities" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readUserLoginPossibilities(ModelMap aModelMap, @RequestParam(value = "userId", required = false) BCcDataId aUserId) {

		BCcDataId userId = aUserId == null ? (BCcDataId) clientSession.getFlashMapAttribute("userId") : aUserId;
		BCnDepartment department = (BCnDepartment) clientSession.removeAttributeFromFlashMap("departmentValue");
		BCnApplicationModule module = (BCnApplicationModule) clientSession.getFlashMapAttribute("applicationModule");

		List<BCiUserLoginPossibilityOTO> userLoginPossibilities = sessionFacade.getUserLoginPossibilities(
				userId,
				department,
				module,
				BCnMandant.SEAT);
		getJsonSerializer().fillConvertedList(aModelMap, userLoginPossibilities);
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

	/**
	 * Reads the the view configuration for the home view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readHomeViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readHomeViewConfiguration(
			ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.HOME);
		sessionFacade.modifyHomeViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	private void fillUserSessionInfo(ModelMap aModelMap) {
		BCiUserSessionInfoOTO userSessionInfo = sessionFacade.getUserSessionInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, userSessionInfo);
	}

	/**
	 * Logout user by invalidating his session.
	 *
	 * @param aModelMap model map to be filled in
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/logout" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void logout(ModelMap aModelMap, HttpServletRequest aRequest) {
		sessionFacade.logout();
		aRequest.getSession().invalidate();
	}
}
