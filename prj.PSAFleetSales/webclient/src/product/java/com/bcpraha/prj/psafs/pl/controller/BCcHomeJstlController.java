package com.bcpraha.prj.psafs.pl.controller;

import java.util.HashMap;
import java.util.Locale;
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

import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnModuleType;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.psafs.pl.common.BCsControllerHelper;
import com.bcpraha.prj.psafs.pl.login.BCcUserLoginParameter;
import com.bcpraha.prj.psafs.pl.session.BCiClientSession;
import com.bcpraha.prj.psafs.pl.to.system.BCcgdStartTabItemOTO;
import com.bcpraha.prj.psafs.pl.to.system.BCiStartTabItemOTO;
import com.bcpraha.prj.psafs.pl.to.system.BCigdStartTabItemOTO;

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
	private BCcUserLoginParameter userLoginParameter;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCsControllerHelper controllerHelper;

	private static final String IS_USER_NOT_LOGGED_IN = "isUserNotLoggedIn";
	private static final String PARAM_MERGE = "MERGE";
	private static final String PARAM_DEBUG = "DEBUG";
	private static final String PARAM_MANADANT = "MANDANT";
	private static final String PARAM_TABS = "TABS";
	private static final String PARAM_DATA = "DATAPARAMS";
	private static final String PARAM_SSO_TOKEN = "SSOTOKEN";
	private static final String PARAM_TOKEN = "TOKEN";
	private static final String PARAM_CUSTOMER_PORTAL = "CUSTOMERPORTAL";

	/**
	 * @param aRequest the http request
	 * @param aIsUserNotLoggedIn indicates whether user has to redirected to a login page
	 * @param aMandant the mandant
	 * @param aDebug developer purposes
	 * @param aMerge flag in tester wants use merged js or developer version
	 * @param aTabs encoded array of tabs to be opened after the application is initialized
	 * @param aParamsData additional data for presentation
	 * @param aSsoTokenString optional SSO token string
	 * @param aCustomerPortal indicates user customer mode
	 * @return model and view
	 */
	@RequestMapping(value = "/home" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView home(
			HttpServletRequest aRequest,
			@RequestParam(value = IS_USER_NOT_LOGGED_IN, required = false) Boolean aIsUserNotLoggedIn,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge,
			@RequestParam(value = PARAM_MANADANT, required = false) String aMandant,
			@RequestParam(value = PARAM_TABS, required = false) String aTabs,
			@RequestParam(value = PARAM_DATA, required = false) String aParamsData,
			@RequestParam(value = PARAM_SSO_TOKEN, required = false) String aSsoTokenString,
			@RequestParam(value = PARAM_CUSTOMER_PORTAL, required = false) boolean aCustomerPortal) {

		ModelMap model = new ModelMap();
		model.put("versionInfo", getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));

		BCnMandant loginMandant = BCnMandant.findItem(aMandant);
		if (StringUtils.isNotEmpty(aSsoTokenString)) {
			// SSO token is present -> log the external user in and redirect
			sessionFacade.logout();
			sessionFacade.login(
					aSsoTokenString,
					loginMandant,
					BCsApplicationConfiguration.getLocale(),
					BCsApplicationConfiguration.getTimeZone());
		}

		// If user has to be relogged, store this information and redirect the page
		if (Boolean.TRUE.equals(aIsUserNotLoggedIn)) {
			this.userLoginParameter.setReloginRequired(true);
			Map<String, String> urlParams = new HashMap<>();
			if (!StringUtils.isEmpty(aDebug)) {
				urlParams.put(PARAM_DEBUG, aDebug);
			}
			if (!StringUtils.isEmpty(aMerge)) {
				urlParams.put(PARAM_MERGE, aMerge);
			}

			if (!StringUtils.isEmpty(aMandant)) {
				urlParams.put(PARAM_MANADANT, aMandant);
			}

			if (!StringUtils.isEmpty(aTabs)) {
				urlParams.put(PARAM_TABS, aTabs);
			}

			if (!StringUtils.isEmpty(aParamsData)) {
				urlParams.put(PARAM_DATA, aParamsData);
			}

			if (aCustomerPortal) {
				urlParams.put(PARAM_CUSTOMER_PORTAL, BooleanUtils.toStringTrueFalse(true));

				if (!Boolean.TRUE.equals(BCsApplicationConfiguration.isCustomerPortalEnabled())) {
					return redirectToMaintenance();
				}
			}

			model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(urlParams));

			// Redirect to home page
			return new ModelAndView("redirect", model);
		}

		String debugMode = aDebug != null ? aDebug : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isDebugSource());
		String mergeMode = aMerge != null ? aMerge : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isMergeSource());
		model.put("useDebugSources", debugMode);
		model.put("useMergedResources", mergeMode);
		model.put("customerPortal", BooleanUtils.toStringTrueFalse(aCustomerPortal));

		// We show the message if the user has not been logged in. Then we remove this information.
		String loginMsg = "";
		if (Boolean.TRUE.equals(this.userLoginParameter.isReloginRequired())) {
			loginMsg = BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_USERNOTLOGGED_TEXT);
			this.userLoginParameter.setReloginRequired(null);
		}
		model.put("loginMsg", loginMsg);

		BCiUserSessionInfoOTO locUserSessionInfoOTO = null;
		BCnMandant mandant = null;

		try {
			// Try to get the user session object. If the user is not logged in, throw an exception
			locUserSessionInfoOTO = sessionFacade.getUserSessionInfo();
			mandant = locUserSessionInfoOTO.getMandant();
			getLog().info("logged user: " + locUserSessionInfoOTO.getDisplayName());
		}
		catch (BCxUserNotLoggedInException e) {

			// Otherwise we go on as usual
			if (loginMandant != null) {
				model.put("loginMandant", loginMandant.name());
			}

			if (!aCustomerPortal) {
				// Predefined user psswd if the develop mode is turned on
				model.put("loginDefaultUserName", BCsApplicationConfiguration.getDefaultUserName());
				model.put("loginDefaultUserPswd", BCsApplicationConfiguration.getDefaultUserPswd());
			}

		}
		model.put("startTabs", StringUtils.isEmpty(aTabs) ? null : this.parseTabParams(aTabs));
		model.put("tabsInitParams", StringUtils.defaultIfEmpty(aParamsData, null));
		model.put("userInfo", this.getJsonSerializer().generateJson(locUserSessionInfoOTO));
		model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());
		model.put("isUserNotLoggedIn", aIsUserNotLoggedIn);
		model.put("customerPortal", aCustomerPortal);

		// Mandant for css files
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			model.put("mandant_context", "peugeot");
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			model.put("mandant_context", "citroen");
		}
		else if (BCnMandant.DS.equals(mandant)) {
			model.put("mandant_context", "ds");
		}

		String buildProfile = Locale.UK.equals(BCsApplicationConfiguration.getLocale()) ? "classic-en" : "classic-de";
		model.put("buildProfile", buildProfile);

		model.put("mandant", mandant);

		Map<String, Object> flashAttributeMap = this.clientSession.getFlashMapAttributes();

		if (flashAttributeMap != null && flashAttributeMap.containsKey("EXTERNALDATA")) {
			model.put("isExternalData", true);
		}

		if (StringUtils.isNotEmpty(aSsoTokenString)) {
			// SSO token is present -> log the external user in and redirect
			model.put("urlPage", "/home.view");
			return new ModelAndView("homeExt6", model);
		}

		ModelAndView modelAndView;
		modelAndView = new ModelAndView("homeExt6", model);
		return modelAndView;
	}

	/**
	 * @param aRequest the http request
	 * @param aSsoTokenString SSO token string
	 * @param aMandant the mandant string from URL
	 * @return model and view
	 */
	@RequestMapping(value = "/{aMandant}/home" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView ssoHome(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_TOKEN, required = true) String aSsoTokenString,
			@PathVariable String aMandant) {

		String code = resolveMandantCode(aMandant);
		ModelMap model = buildModel(code, aSsoTokenString);
		return new ModelAndView("redirect", model);
	}

	/**
	 * @param aRequest the http request
	 * @param aMandant the mandant string from URL
	 * @return model and view
	 */
	@RequestMapping(value = "/{aMandant}/extranet/home" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView customerPortalHome(
			HttpServletRequest aRequest,
			@PathVariable String aMandant
	) {

		sessionFacade.logout();

		if (!Boolean.TRUE.equals(BCsApplicationConfiguration.isCustomerPortalEnabled())) {
			return redirectToMaintenance();
		}

		String code = resolveMandantCode(aMandant);

		Map<String, String> urlParams = new HashMap<>();
		urlParams.put(PARAM_MANADANT, code);
		urlParams.put(PARAM_CUSTOMER_PORTAL, Boolean.TRUE.toString());

		ModelMap model = new ModelMap();
		model.put(PARAM_CUSTOMER_PORTAL, true);
		model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(urlParams));

		return new ModelAndView("redirect", model);
	}

	private String resolveMandantCode(String aMandant) {
		String code;
		if (BCnMandant.PEUGEOT.getText().equalsIgnoreCase(aMandant)) {
			code = BCnMandant.PEUGEOT.getItemCode();
		}
		else if (BCnMandant.CITROEN.getText().equalsIgnoreCase(aMandant)) {
			code = BCnMandant.CITROEN.getItemCode();
		}
		else if (BCnMandant.DS.getText().equalsIgnoreCase(aMandant)) {
			code = BCnMandant.DS.getItemCode();
		}
		else {
			throw new BCxInvalidDataException("The url mapping of [/" + aMandant + "/home" + EXTENSION_TYPE + "...] is not valid!");
		}

		return code;
	}

	private ModelAndView redirectToMaintenance() {
		return new ModelAndView("maintenance");
	}

	private ModelMap buildModel(String aMandantCode, String aSsoTokenString) {

		this.userLoginParameter.setReloginRequired(true);
		Map<String, String> urlParams = new HashMap<>();

		urlParams.put(PARAM_MANADANT, aMandantCode);
		urlParams.put(PARAM_SSO_TOKEN, aSsoTokenString);

		ModelMap model = new ModelMap();
		model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(urlParams));

		return model;
	}

	private BCiStartTabItemOTO[] parseTabParams(String aTabs) {

		String[] tabConfigs = aTabs.split("\\|");
		BCiStartTabItemOTO[] result = new BCiStartTabItemOTO[tabConfigs.length];
		BCigdStartTabItemOTO startTabItemOTO;
		String[] split, split1;

		for (int i = 0, len = tabConfigs.length; i < len; i++) {

			split = tabConfigs[i].split("-");

			startTabItemOTO = new BCcgdStartTabItemOTO();
			startTabItemOTO.setModuleType(BCnModuleType.findItem(split[0]));

			if (split[1].contains(",")) {

				Map<String, String> params = new HashMap<>();
				split1 = split[1].split(",");

				for (String aSplit1 : split1) {
					split = aSplit1.split("=");
					params.put(split[0], split[1]);
				}

				startTabItemOTO.setIdent(null);
				startTabItemOTO.setParams(params);
			}
			else {
				startTabItemOTO.setIdent(split[1]);
				startTabItemOTO.setParams(null);
			}

			result[i] = startTabItemOTO;
		}

		return result;
	}

}