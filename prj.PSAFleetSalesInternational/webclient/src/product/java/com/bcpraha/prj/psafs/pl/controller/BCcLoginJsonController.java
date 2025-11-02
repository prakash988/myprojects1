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
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.psafs.pl.common.BCsWebclientConsts;
import com.bcpraha.common.spring.web.session.BCiClientSession;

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
	 * Change user logion possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aMarketId identifier of the market
	 * @param aMandant identifier of the mandant
	 * @param aUserRole identifier of the user role
	 */
	@RequestMapping(value = "/login" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void login(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandant", required = false) BCnMandant aMandant,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
			@RequestParam(value = "userRole", required = true) BCnUserRole aUserRole) {

		this.sessionFacade.updateLoggedUser(
				aUserRole,
				aMarketId,
				aMandant,
				aDealerId,
				BCsApplicationConfiguration.getTimeZone(),
				false);
	}

	/**
	 * Reads user login data
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readUserLoginData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserLoginData(
			ModelMap aModelMap) {

		BCiC1stLoginDataOTO c1stLoginDataOTO = (BCiC1stLoginDataOTO) clientSession.removeAttributeFromFlashMap(BCsWebclientConsts.C1ST_EXTERNAL_LOGIN_DATA_SESSION_KEY);

		BCiUserLoginDataOTO userLoginDataOTO = sessionFacade.getUserLoginData(
				c1stLoginDataOTO == null ? null : c1stLoginDataOTO.getMarketId(),
				c1stLoginDataOTO == null ? null : c1stLoginDataOTO.getMandantId());
		getJsonSerializer().fillConvertedBasicData(aModelMap, userLoginDataOTO);
	}

	/**
	 * Change user logion possibility
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aMarketId the identifier of the market
	 * @param aMandant identifier of the mandant
	 * @param aUserRole identifier of the user role
	 */
	@RequestMapping(value = "/changeUserLoginPossibility" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void changeUserLoginPossibility(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandant", required = false) BCnMandant aMandant,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
			@RequestParam(value = "userRole", required = true) BCnUserRole aUserRole) {

		this.sessionFacade.updateLoggedUser(
				aUserRole,
				aMarketId,
				aMandant,
				aDealerId,
				BCsApplicationConfiguration.getTimeZone(),
				true);
	}

	/**
	 * Authorize user in different context
	 *
	 * @param aModelMap map with output data
	 * @param aRequest HTTP request
	 * @param aUserId the identifier of the user
	 * @param aMarketId identifier of the market
	 */
	@RequestMapping(value = "/authorizeUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void authorizeUser(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "userId", required = true) BCcDataId aUserId,
			/* HPTASK simon.kohout 24.08.2020 16:17 mandant->marketId - change PL */
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {

		boolean userIsAuthorized = this.sessionFacade.checkUserAuthorization(aMarketId);

		if (!userIsAuthorized) {
			BCiUserLoginPossibilityOTO[] userLoginPossibilities = sessionFacade.getUserLoginPossibilities(aMarketId);

			if (userLoginPossibilities.length == 1) {
				BCiUserLoginPossibilityOTO userLoginPossibilityOTO = userLoginPossibilities[0];
				sessionFacade.updateLoggedUser(
						userLoginPossibilityOTO.getUserRole(),
						userLoginPossibilityOTO.getMarketId(),
						userLoginPossibilityOTO.getMandant(),
						userLoginPossibilityOTO.getDealerId(),
						BCsApplicationConfiguration.getTimeZone(),
						false);
			}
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
	 * Keep alive session
	 *
	 * @param aModelMap model map to be filled in
	 * @param aRequest HTTP request
	 */
	@RequestMapping(value = "/keepAlive" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void keepAlive(ModelMap aModelMap, HttpServletRequest aRequest) {
		// the session expiration countdown is automatically refreshed - no implementation is needed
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
