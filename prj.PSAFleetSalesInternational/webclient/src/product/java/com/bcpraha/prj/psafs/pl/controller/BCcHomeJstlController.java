package com.bcpraha.prj.psafs.pl.controller;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnViewType;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.psafs.pl.common.BCsControllerHelper;
import com.bcpraha.prj.psafs.pl.common.BCsWebclientConsts;
import com.bcpraha.common.spring.web.session.BCiClientSession;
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
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCsControllerHelper controllerHelper;

	private static final String PARAM_BUILD_PROFILE = "PROFILE";
	private static final String PARAM_BUILD_TYPE = "BUILD";
	private static final String PARAM_TABS = "TABS";
	private static final String PARAM_DATA = "DATAPARAMS";
	private static final String PARAM_CUSTOMER_PORTAL = "CUSTOMERPORTAL";

	private static final String MOBILE_PROFILE_KEY = "MOBILE";

	/**
	 * @param aRequest the http request
	 * @param aBuildProfile - ExtJs buildProfile  (see app.json "profiles")
	 * @param aBuildType - ExtJs app buildType ['development', 'production', 'testing']
	 * @param aTabs encoded array of tabs to be opened after the application is initialized
	 * @param aParamsData additional data for presentation
	 * @param aCustomerPortal indicates user customer mode
	 * @return model and view
	 */
	@RequestMapping(value = "/home" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView home(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_BUILD_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_BUILD_TYPE, required = false) String aBuildType,
			@RequestParam(value = PARAM_TABS, required = false) String aTabs,
			@RequestParam(value = PARAM_DATA, required = false) String aParamsData,
			@RequestParam(value = PARAM_CUSTOMER_PORTAL, required = false) Boolean aCustomerPortal) {

		if (StringUtils.isNotEmpty(aTabs) || aCustomerPortal != null) {
			return getRedirectionModel(aRequest, aBuildProfile, aBuildType, aTabs, aParamsData, Boolean.TRUE.equals(aCustomerPortal));
		}

		String tabs = (String) clientSession.getFlashMapAttribute(PARAM_TABS);
		boolean customerPortal = Boolean.TRUE.equals(clientSession.getFlashMapAttribute(PARAM_CUSTOMER_PORTAL));
		boolean isMobileProfile = Boolean.TRUE.equals(this.clientSession.getFlashMapAttribute(MOBILE_PROFILE_KEY));
		Object externalData = this.clientSession.getFlashMapAttribute(BCsWebclientConsts.C1ST_EXTERNAL_REQUEST_DATA_SESSION_KEY);

		if (customerPortal && !Boolean.TRUE.equals(BCsApplicationConfiguration.isCustomerPortalEnabled())) {
			return redirectToMaintenance();
		}

		BCiUserSessionInfoOTO userSessionInfoOTO;
		try {
			// Check if a user session is already present
			userSessionInfoOTO = sessionFacade.getUserSessionInfo();
		}
		catch (BCxUserNotLoggedInException e) {
			// User is not logged in!
			throw new BCxLocalizableException("Invalid login attempt!");
		}

		ModelMap model = new ModelMap();
		model.put("versionInfo", getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));

		// If user has to be relogged, store this information and redirect the page
		if (userSessionInfoOTO.isLoginPossibilitiesChoiceNeeded()) {
			model.put("needsLogin", "true");
		}
		else {
			clientSession.removeAttributeFromFlashMap(PARAM_TABS);
		}

		Locale locale = userSessionInfoOTO.getLocale();
		BCnTheme theme = resolveTheme(userSessionInfoOTO.getTheme(), aBuildProfile);

		getLog().info("logged user: " + userSessionInfoOTO.getDisplayName());
		model.put("userInfo", this.getJsonSerializer().generateJson(userSessionInfoOTO));

		if (StringUtils.isEmpty(tabs)) {
			model.put("startTabs", null);
		}
		else {
			BCiStartTabItemOTO[] startTabItemOTOS = this.parseTabParams(tabs);
			model.put("startTabs", getJsonSerializer().generateJson(startTabItemOTOS));
		}

		model.put("tabsInitParams", StringUtils.defaultIfEmpty(aParamsData, null));
		model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());

		model.put("locale", locale);
		model.put("localeTag", locale.toLanguageTag());
		model.put("formattingLocale", userSessionInfoOTO.getFormattingLocale());

		model.put("theme", theme.getThemeCode());

		/* HPTASK simon.kohout 10.09.2020 19:22 do we still need this? we should remove all mandantContexts.... */

		model.put("mandant_context", theme.getThemeCode());
		model.put("mandantContext", theme.getThemeCode());
		model.put("userContext", theme.getMandant() != null ? theme.getMandant().getItemCode() : theme.getThemeCode().substring(0, 1));

		String buildType = BCsApplicationConfiguration.getBuildType(); //aBuildType != null ? aBuildType : BCsApplicationConfiguration.getBuildType()
		if (!StringUtils.isEmpty(aBuildType)) {
			buildType = aBuildType;
		}

		String buildProfile;
		if (!StringUtils.isEmpty(aBuildProfile)) {
			buildProfile = aBuildProfile;
		}
		else {
			if (isMobileProfile) {
				buildProfile = "modern-psa";
			}
			else {
				buildProfile = "classic-" + theme.getText().toLowerCase();
			}
		}

		model.put("buildType", buildType);
		model.put("buildProfile", buildProfile);
		model.put("customerPortal", BooleanUtils.toStringTrueFalse(customerPortal));

		if (externalData != null) {
			model.put("isExternalData", true);
		}

		ModelAndView modelAndView;
		modelAndView = new ModelAndView("home", model);
		return modelAndView;
	}

	private BCnTheme resolveTheme(BCnTheme aTheme, String aBuildProfile) {
		BCnTheme theme;
		if (StringUtils.isNotEmpty(aBuildProfile)) {
			String themeCode = aBuildProfile.split("-")[1].toLowerCase();
			theme = Stream.of(BCnTheme.values()).filter(e -> BCsObjectUtils.objectsEqual(e, themeCode)).findAny().orElse(aTheme);
		}
		else {
			theme = aTheme;
		}

		if (theme == null) {
			throw new IllegalArgumentException("Theme can not be null!");
		}

		return theme;
	}

	/**
	 * @param aRequest request
	 * @return model and view
	 */
	@RequestMapping(value = "/error" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView error(HttpServletRequest aRequest) {

		Object exceptionMessage = clientSession.removeAttributeFromFlashMap(BCsJsonSerializerConstants.RESPONSE_MSG);
		Object logNumber = clientSession.removeAttributeFromFlashMap(BCsJsonSerializerConstants.RESPONSE_LOG_NUMBER);

		ModelMap model = new ModelMap();
		model.put("msg", exceptionMessage);
		model.put("responseLogNumber", logNumber);

		return new ModelAndView("exception", model);
	}

	/**
	 * @param aRequest request
	 * @param aCountryCode country code
	 * @param aBrandCode brand code
	 * @param aRequestTypeCode request type code
	 * @param aDealerNumber the dealer number
	 * @param aWebdacOic the webdac oic (for xF dealers)
	 * @param aDealerPersonSsoUserIdent the identification of the dealer person user in the SSO
	 * @param aCustomerCode customer code
	 * @param aCustomerTypeCode customer type code
	 * @param aCustomerSolicitationCode the customer solicitation code
	 * @param aCustomerRrdiCode the customer RRDI number
	 * @param aProtocolCode the protocol code
	 * @param aOpportunityCode the opportunity code
	 * @param aOpportunityName the opportunity name
	 * @param aLocaleCode locale code
	 * @param aBuildProfile build profile
	 * @param aBuildType build type
	 * @return model and view
	 */
	@RequestMapping(value = BCsWebclientConsts.C1ST_VIEW_REQUEST_MAPPING + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView c1st(
			HttpServletRequest aRequest,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_LOCALE_CODE, required = false) final String aLocaleCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_COUNTRY_CODE, required = false) final String aCountryCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_BRAND_CODE, required = false) final String aBrandCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_REQUEST_TYPE_CODE, required = false) final String aRequestTypeCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_DEALER_NUMBER, required = false) final String aDealerNumber,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_WEBDAC_OIC_CODE, required = false) final String aWebdacOic,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_DEALER_PERSON_SSO_USER_IDENT, required = false) final String aDealerPersonSsoUserIdent,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_CUSTOMER_CODE, required = false) final String aCustomerCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_CUSTOMER_TYPE_CODE, required = false) final String aCustomerTypeCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_CUSTOMER_SOLICITATION_CODE, required = false) final String aCustomerSolicitationCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_CUSTOMER_RRDI_CODE, required = false) final String aCustomerRrdiCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_PROTOCOL_CODE, required = false) final String aProtocolCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_OPPORTUNITY_CODE, required = false) final String aOpportunityCode,
			@RequestParam(value = BCsWebclientConsts.C1ST_PARAM_OPPORTUNITY_NAME, required = false) final String aOpportunityName,
			@RequestParam(value = PARAM_BUILD_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_BUILD_TYPE, required = false) String aBuildType) {

		this.clientSession.removeAttributeFromFlashMap(BCsWebclientConsts.C1ST_EXTERNAL_REQUEST_DATA_SESSION_KEY);
		this.clientSession.removeAttributeFromFlashMap(BCsWebclientConsts.C1ST_EXTERNAL_LOGIN_DATA_SESSION_KEY);

		BCiC1stRequestDataTO c1stRequestDataTO = externalSystemFacade.validateC1stRequest(
				aRequestTypeCode,
				aCountryCode,
				aBrandCode,
				aLocaleCode,
				aCustomerCode,
				aCustomerTypeCode,
				aCustomerSolicitationCode,
				aProtocolCode,
				aOpportunityCode,
				aOpportunityName,
				aDealerNumber,
				aWebdacOic);

		if (c1stRequestDataTO.isLogoutNeeded()) {
			sessionFacade.logout();

			// Get rid of the sensitive URL params
			Map<String, String> urlParams = new HashMap<>();
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_LOCALE_CODE, aLocaleCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_COUNTRY_CODE, aCountryCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_BRAND_CODE, aBrandCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_REQUEST_TYPE_CODE, aRequestTypeCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_DEALER_NUMBER, aDealerNumber);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_WEBDAC_OIC_CODE, aWebdacOic);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_DEALER_PERSON_SSO_USER_IDENT, aDealerPersonSsoUserIdent);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_CUSTOMER_CODE, aCustomerCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_CUSTOMER_TYPE_CODE, aCustomerTypeCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_CUSTOMER_SOLICITATION_CODE, aCustomerSolicitationCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_CUSTOMER_RRDI_CODE, aCustomerRrdiCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_PROTOCOL_CODE, aProtocolCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_OPPORTUNITY_CODE, aOpportunityCode);
			addUrlParam(urlParams, BCsWebclientConsts.C1ST_PARAM_OPPORTUNITY_NAME, aOpportunityName);
			addUrlParam(urlParams, PARAM_BUILD_PROFILE, aBuildProfile);
			addUrlParam(urlParams, PARAM_BUILD_TYPE, aBuildType);

			ModelMap model = new ModelMap();
			model.put("urlPage", BCsWebclientConsts.C1ST_VIEW_REQUEST_MAPPING + this.controllerHelper.buildUrlParams(urlParams));

			return new ModelAndView("redirect", model);
		}

		BCiC1stLoginDataOTO c1stLoginDataTO = externalSystemFacade.getC1stLoginData(aCountryCode, aBrandCode, aDealerNumber, aWebdacOic);

		this.clientSession.addFlashAttribute(BCsWebclientConsts.C1ST_EXTERNAL_REQUEST_DATA_SESSION_KEY, c1stRequestDataTO);
		this.clientSession.addFlashAttribute(BCsWebclientConsts.C1ST_EXTERNAL_LOGIN_DATA_SESSION_KEY, c1stLoginDataTO);

		return getRedirectionModel(aRequest, aBuildProfile, aBuildType, null, null, false);
	}

	private void addUrlParam(Map<String, String> aUrlParams, String aParamName, String aParamValue) {
		if (StringUtils.isNotEmpty(aParamValue)) {
			aUrlParams.put(aParamName, aParamValue);
		}
	}

	/**
	 * Mobile view
	 *
	 * @param aRequest request
	 * @param aBuildProfile build profile
	 * @param aBuildType build type
	 * @param aTabs tabs
	 * @return model and view
	 */
	@RequestMapping(value = BCsCommonConsts.MOBILE_HOME_VIEW_REQUEST_MAPPING + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public ModelAndView mobileView(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_BUILD_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_BUILD_TYPE, required = false) String aBuildType,
			@RequestParam(value = PARAM_TABS, required = false) String aTabs) {

		this.clientSession.addFlashAttribute(MOBILE_PROFILE_KEY, true);
		return getRedirectionModel(aRequest, aBuildProfile, aBuildType, aTabs, null, false);

	}

	private ModelAndView redirectToMaintenance() {
		return new ModelAndView("maintenance");
	}

	private ModelAndView getRedirectionModel(
			HttpServletRequest aRequest,
			String aBuildProfile,
			String aBuildType,
			String aTabs,
			String aParamsData,
			boolean aCustomerPortal) {

		// Hidden url attributes
		if (StringUtils.isNotEmpty(aTabs)) {
			clientSession.addFlashAttribute(PARAM_TABS, aTabs);
		}
		if (aCustomerPortal) {
			clientSession.addFlashAttribute(PARAM_CUSTOMER_PORTAL, true);
		}

		// Get rid of the sensitive URL params
		Map<String, String> urlParams = new HashMap<>();
		if (StringUtils.isNotEmpty(aBuildProfile)) {
			urlParams.put(PARAM_BUILD_PROFILE, aBuildProfile);
		}
		if (StringUtils.isNotEmpty(aBuildType)) {
			urlParams.put(PARAM_BUILD_TYPE, aBuildType);
		}
		if (StringUtils.isNotEmpty(aParamsData)) {
			urlParams.put(PARAM_DATA, aParamsData);
		}

		ModelMap model = new ModelMap();
		model.put("urlPage", "/" + this.controllerHelper.buildUrlParams(urlParams));

		return new ModelAndView("redirect", model);
	}

	private BCiStartTabItemOTO[] parseTabParams(String aTabs) {

		String tabs = decodeTabData(aTabs);
		String[] tabConfigs = tabs.split("\\|");
		BCiStartTabItemOTO[] result = new BCiStartTabItemOTO[tabConfigs.length];
		BCigdStartTabItemOTO startTabItemOTO;
		String[] split, split1;

		for (int i = 0, len = tabConfigs.length; i < len; i++) {

			split = tabConfigs[i].split("-");

			startTabItemOTO = new BCcgdStartTabItemOTO();
			startTabItemOTO.setViewType(BCnViewType.findItem(split[0]));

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

	private String decodeTabData(String aTabData) {
		boolean isBase64 = Base64.isBase64(aTabData);
		if (isBase64) {
			byte[] data = Base64.decodeBase64(aTabData);
			return new String(data);
		}
		return aTabData;
	}

}