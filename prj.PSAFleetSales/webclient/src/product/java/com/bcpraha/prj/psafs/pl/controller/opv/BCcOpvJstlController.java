package com.bcpraha.prj.psafs.pl.controller.opv;

import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiOpvWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.psafs.pl.common.BCsControllerHelper;
import com.bcpraha.prj.psafs.pl.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcOpvJstlController}
 * </p>
 * <p>
 * Description: OPV JSTL cotroller implementation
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
 * @date 5. 3. 2014 15:14:01
 */
@Controller
public class BCcOpvJstlController extends BCcAbstractJstlController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCsControllerHelper controllerHelper;

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	private static final String PARAM_ID_BRAND = "ID_BRAND";
	private static final String PARAM_ID_CLIENT_OPV = "ID_CLIENT_OPV";
	private static final String PARAM_ID_USER = "ID_USER";
	private static final String PARAM_CODE_PDV = "CODE_PDV";
	private static final String PARAM_ID_FS_CLIENT = "ID_FS_CLIENT";
	private static final String PARAM_NAME = "NAME";
	private static final String PARAM_ADR = "ADR";
	private static final String PARAM_ZIP = "ZIP";
	private static final String PARAM_CITY = "CITY";
	private static final String PARAM_ID_FS_ORDER = "ID_FS_ORDER";
	private static final String PARAM_NO_ORDER = "NO_ORDER";
	private static final String PARAM_CODE_LCDV = "CODE_LCDV";
	private static final String PARAM_CONTRACT_DATE = "CONTRACT_DATE";
	private static final String PARAM_CUSTOMER_CONTRACT_USAGE_TYPE = "TYPE_OUTIL";
	private static final String PARAM_MERGE = "MERGE";
	private static final String PARAM_DEBUG = "DEBUG";
	private static final String PARAM_IS_REDIRECTED = "REDIRECT";

	/**
	 * @param aRequest request
	 * @param aMandant the context of the mandant
	 * @param aBrandId identifier of the brand
	 * @param aOpvCustomerIdent identifier of the OPV client
	 * @param aUserId identifier of the external user
	 * @param aDealerNumber the dealer number
	 * @param aBusinessCustomerNumber identifier
	 * @param aCustomerName name of the customer
	 * @param aCustomerAddress address of the customer
	 * @param aCustomerZip zip code of the customer
	 * @param aCustomerCity city of the customer
	 * @param aPreferredBusinessCustomerNumber order
	 * @param aOrderNumber number of the order
	 * @param aCarLcdvCode code
	 * @param aCustomerContractUsageType usage type
	 * @param aContractDate date of the contract
	 * @param aDebug the debug flag
	 * @param aMerge the merge flag
	 * @param aIsRedirected request redirect flag
	 * @return model and view
	 * @throws Exception e
	 */
	@RequestMapping(value = "/{aMandant}/opv" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView opv(
			HttpServletRequest aRequest,
			@PathVariable String aMandant,
			@RequestParam(value = PARAM_ID_BRAND, required = false) final String aBrandId,
			@RequestParam(value = PARAM_ID_CLIENT_OPV, required = false) final String aOpvCustomerIdent,
			@RequestParam(value = PARAM_ID_USER, required = true) final String aUserId,
			@RequestParam(value = PARAM_CODE_PDV, required = true) final String aDealerNumber,
			@RequestParam(value = PARAM_ID_FS_CLIENT, required = false) final String aBusinessCustomerNumber,
			@RequestParam(value = PARAM_NAME, required = false) final String aCustomerName,
			@RequestParam(value = PARAM_ADR, required = false) final String aCustomerAddress,
			@RequestParam(value = PARAM_ZIP, required = false) final String aCustomerZip,
			@RequestParam(value = PARAM_CITY, required = false) final String aCustomerCity,
			@RequestParam(value = PARAM_ID_FS_ORDER, required = false) final String aPreferredBusinessCustomerNumber,
			@RequestParam(value = PARAM_NO_ORDER, required = false) final String aOrderNumber,
			@RequestParam(value = PARAM_CODE_LCDV, required = false) final String aCarLcdvCode,
			@RequestParam(value = PARAM_CUSTOMER_CONTRACT_USAGE_TYPE, required = false) final String aCustomerContractUsageType,
			@RequestParam(value = PARAM_CONTRACT_DATE, required = false) final String aContractDate,
			@RequestParam(value = PARAM_DEBUG, required = false) String aDebug,
			@RequestParam(value = PARAM_MERGE, required = false) String aMerge,
			@RequestParam(value = PARAM_IS_REDIRECTED, required = false) final boolean aIsRedirected) throws Exception {

		this.sessionFacade.logout();

		BCnMandant mandant;
		if ("peugeot".equalsIgnoreCase(aMandant)) {
			mandant = BCnMandant.PEUGEOT;
		}
		else if ("ds".equalsIgnoreCase(aMandant)) {
			mandant = BCnMandant.DS;
		}
		else if ("citroen".equalsIgnoreCase(aMandant)) {
			mandant = externalSystemFacade.getOpvMandant(aDealerNumber, BCnMandant.CITROEN, BCnMandant.CITROEN, BCnMandant.DS);
		}
		else {
			throw new BCxInvalidDataException("The url mapping of [/" + aMandant + "/home" + EXTENSION_TYPE + "...] is not valid!");
		}

		BCiOpvRequestValidationResultOTO opvRequestValidationResultOTO = externalSystemFacade.validateOpvRequest(
				mandant,
				aDealerNumber,
				aUserId);
		String opvRedirectUrl = opvRequestValidationResultOTO.getRedirectUrl();

		if (opvRedirectUrl != null && !aIsRedirected) {

			Map<String, String> urlParams = new HashMap<>();
			urlParams.put(PARAM_ID_BRAND, aBrandId);
			urlParams.put(PARAM_ID_CLIENT_OPV, aOpvCustomerIdent);
			urlParams.put(PARAM_ID_USER, aUserId);
			urlParams.put(PARAM_CODE_PDV, aDealerNumber);
			urlParams.put(PARAM_ID_FS_CLIENT, aBusinessCustomerNumber);
			urlParams.put(PARAM_NAME, aCustomerName);
			urlParams.put(PARAM_ADR, aCustomerAddress);
			urlParams.put(PARAM_ZIP, aCustomerZip);
			urlParams.put(PARAM_CITY, aCustomerCity);
			urlParams.put(PARAM_ID_FS_ORDER, aPreferredBusinessCustomerNumber);
			urlParams.put(PARAM_NO_ORDER, aOrderNumber);
			urlParams.put(PARAM_CODE_LCDV, aCarLcdvCode);
			urlParams.put(PARAM_CUSTOMER_CONTRACT_USAGE_TYPE, aCustomerContractUsageType);
			urlParams.put(PARAM_CONTRACT_DATE, aContractDate);
			urlParams.put(PARAM_IS_REDIRECTED, Boolean.TRUE.toString());

			return new ModelAndView("redirect:" + opvRedirectUrl + this.controllerHelper.buildUrlParams(urlParams));
		}

		if (opvRequestValidationResultOTO.isPostRequired() && !RequestMethod.POST.toString().equalsIgnoreCase(aRequest.getMethod())) {
			ModelMap model = new ModelMap();
			model.put(BCsJsonSerializerConstants.RESPONSE_STATUS, 404);

			return new ModelAndView("opvError", model);

		}

		if (aOpvCustomerIdent == null) {
			ModelMap model = new ModelMap();
			Locale locale = new Locale(
					BCsApplicationConfiguration.getLocale().getLanguage(),
					BCsApplicationConfiguration.getLocale().getCountry(),
					mandant.getItemCode());
			String applicationName = BCsLocalizator.getText(BCrgPSAFSBundle.OPV_APPLICATIONNAME, locale);
			String error = BCsLocalizator.getText(BCrgPSAFSBundle.OPV_MSG_INVALIDCLIENTOPVID, locale,
					applicationName,
					applicationName,
					applicationName);
			model.put("errorMsg", error);
			return new ModelAndView("opvError", model);
		}

		// We logout the user everytime, because we want to keep up-to-date request parameters.
		this.sessionFacade.login(aUserId, aDealerNumber, mandant, BCsApplicationConfiguration.getLocale(), BCsApplicationConfiguration.getTimeZone());

		Date salesContractDate = null;
		if (aContractDate != null) {
			salesContractDate = DateUtils.parseDate(aContractDate, "yyyyMMdd");
		}

		BCiOpvWorkflowDataOTO workflowData = this.externalSystemFacade.getOpvWorkflowData(
				aOpvCustomerIdent,
				aBusinessCustomerNumber,
				aCustomerName,
				aCustomerAddress,
				aCustomerCity,
				aCustomerZip,
				aPreferredBusinessCustomerNumber,
				aOrderNumber,
				aCarLcdvCode,
				aCustomerContractUsageType,
				salesContractDate);

		ModelMap model = new ModelMap();
		ModelAndView modelAndView;

		Map<String, String> urlParams = new HashMap<>();

		urlParams.put("MANDANT", mandant.getItemCode());
		if (StringUtils.isNotEmpty(aDebug)) {
			urlParams.put(PARAM_DEBUG, aDebug);
		}
		if (StringUtils.isNotEmpty(aMerge)) {
			urlParams.put(PARAM_MERGE, aMerge);
		}

		model.put("urlPage", "/home.view" + this.controllerHelper.buildUrlParams(urlParams));

		clientSession.addFlashAttribute("EXTERNALDATA", workflowData);

		modelAndView = new ModelAndView("redirect", model);

		return modelAndView;
	}

	/**
	 * @param aRequest request
	 * @return model and view
	 */
	@RequestMapping(value = "/opvtest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView opvtest(HttpServletRequest aRequest) {

		this.sessionFacade.logout();

		BCigdUserSessionInfoOTO sessionInfoOTO = new BCcgdUserSessionInfoOTO();

		sessionInfoOTO.setAvailableUserLoginPossibilities(null);
		sessionInfoOTO.setChangeUserLoginPossibilityPermissionLevel(null);
		sessionInfoOTO.setDisplayName("test");
		sessionInfoOTO.setMandant(null);
		sessionInfoOTO.setPortletLayout(null);
		sessionInfoOTO.setUserManualList(null);
		sessionInfoOTO.setUserActionPermissions(null);
		sessionInfoOTO.setUserId(null);
		sessionInfoOTO.setSystemMessage(null);
		sessionInfoOTO.setUserRole(null);
		sessionInfoOTO.setIsDealerUser(false);
		sessionInfoOTO.setIsCustomerUser(false);
		sessionInfoOTO.setIsConsentToPersonalDataProcessingGiven(true);

		ModelMap model = new ModelMap();
		model.put("startTabs", null);
		model.put("tabsInitParams", null);
		model.put("userInfo", this.getJsonSerializer().generateJson(sessionInfoOTO));
		model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());
		model.put("versionInfo", this.getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));

		return new ModelAndView("opvtest", model);
	}
}
