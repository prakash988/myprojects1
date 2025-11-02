package com.bcpraha.prj.psafs.pl.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;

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

	/**
	 * Authorization user to the application.
	 *
	 * @param aModelMap map with output data
	 * @param aMandant the mandant
	 * @param aLoginName name of the user
	 * @param aPassword the password
	 */
	@RequestMapping(value = "/authenticate" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void authenticate(
			ModelMap aModelMap,
			@RequestParam(value = "mandant", required = false) BCnMandant aMandant,
			@RequestParam(value = "loginName", required = true) String aLoginName,
			@RequestParam(value = "password", required = true) String aPassword) {

		BCcDataId userId = this.sessionFacade.authenticateUser(aLoginName, aPassword);

		resolveLoginProcess(aModelMap, userId, aMandant, true);
	}

	/**
	 * Authorization user to the application.
	 *
	 * @param aModelMap map with output data
	 * @param aMandant the mandant
	 * @param aBusinessCustomerNumber business customer number
	 * @param aPassword the password
	 */
	@RequestMapping(value = "/authenticateCustomer" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void authenticateCustomerUser(
			ModelMap aModelMap,
			@RequestParam(value = "mandant", required = true) BCnMandant aMandant,
			@RequestParam(value = "businessCustomerNumber", required = true) String aBusinessCustomerNumber,
			@RequestParam(value = "password", required = true) String aPassword) {

		BCcDataId userId = this.sessionFacade.authenticateCustomerUser(aBusinessCustomerNumber, aPassword, aMandant);

		resolveLoginProcess(aModelMap, userId, aMandant, true);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aUserId the identifier of the user
	 * @param aMandant identifier of the mandant
	 * @param aUserRole identifier of the user role
	 * @param aForceLogout indicates whether is required force logout
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void login(
			ModelMap aModelMap,
			@RequestParam(value = "userId") BCcDataId aUserId,
			@RequestParam(value = "mandant") BCnMandant aMandant,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "forceLogout") boolean aForceLogout) {

		this.sessionFacade.login(aUserId, aUserRole, aMandant, BCsApplicationConfiguration.getLocale(), BCsApplicationConfiguration.getTimeZone(), aForceLogout);
	}

	/**
	 * Change user logion possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aUserId the identifier of the user
	 * @param aMandant identifier of the mandant
	 * @param aUserRole identifier of the user role
	 */
	@RequestMapping(value = "/changeUserLoginPossibility" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void changeUserLoginPossibility(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "userId", required = true) BCcDataId aUserId,
			@RequestParam(value = "mandant", required = true) BCnMandant aMandant,
			@RequestParam(value = "userRole", required = true) BCnUserRole aUserRole) {

		this.sessionFacade.logout();
		aRequest.getSession().invalidate();

		this.sessionFacade.login(aUserId, aUserRole, aMandant, BCsApplicationConfiguration.getLocale(), BCsApplicationConfiguration.getTimeZone(), true);
	}

	/**
	 * Authorize user in different context
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aUserId the identifier of the user
	 * @param aMandant identifier of the mandant
	 */
	@RequestMapping(value = "/authorizeUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void authorizeUser(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "userId", required = true) BCcDataId aUserId,
			@RequestParam(value = "mandant", required = true) BCnMandant aMandant) {

		boolean userIsAuthorized = this.sessionFacade.checkUserAuthorization(aMandant);

		if (!userIsAuthorized) {
			resolveLoginProcess(aModelMap, aUserId, aMandant, false);
		}

		aModelMap.put("alreadyLogged", userIsAuthorized);
	}

	/**
	 * Logout user by invalidating his session.
	 *
	 * @param aModelMap model map to be filled in
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/logout" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void logout(ModelMap aModelMap, HttpServletRequest aRequest) {
		sessionFacade.logout();
		aRequest.getSession().invalidate();
	}

	/**
	 * Resolves login process
	 *
	 * @param aModelMap model map
	 * @param aUserId identifier of the user
	 * @param aMandant context of the mandant or <code>null</code> indicates without context
	 * @param aForceLogout indicates force logout
	 */
	private void resolveLoginProcess(ModelMap aModelMap, BCcDataId aUserId, BCnMandant aMandant, boolean aForceLogout) {

		BCiUserLoginPossibilityOTO[] userLoginPossibilities = sessionFacade.getUserLoginPossibilities(aUserId, aMandant);

		/* user has only one user posibilities */
		if (userLoginPossibilities.length == 1) {

			sessionFacade.login(
					aUserId,
					userLoginPossibilities[0].getUserRole(),
					userLoginPossibilities[0].getMandant(),
					BCsApplicationConfiguration.getLocale(),
					BCsApplicationConfiguration.getTimeZone(),
					aForceLogout);
		}
		/* HPTASK simon.kohout 31.01.2020 10:32 Please test it - the manual serialization might not be even necessary */
		aModelMap.put("userLoginPosibilities", userLoginPossibilities);
		aModelMap.put("userId", aUserId);
	}

	/**
	 * Gets user session info
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readUserSessionInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserSessionInfo(ModelMap aModelMap) {

		BCiUserSessionInfoOTO sessionData = this.sessionFacade.getUserSessionInfo();

		getJsonSerializer().fillConvertedObject(aModelMap, sessionData);

	}

}
