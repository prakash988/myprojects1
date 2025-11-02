package com.bcpraha.prj.sdbp.pl.controller;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;
import com.bcpraha.prj.sdbp.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.sdbp.pl.common.BCsControllerHelper;
import com.bcpraha.prj.sdbp.pl.session.BCiClientSession;
import com.bcpraha.prj.sdbp.pl.system.BCcPerformanceMonitorLogManager;
import com.bcpraha.prj.sdbp.pl.to.system.BCcgdStartTabItemOTO;
import com.bcpraha.prj.sdbp.pl.to.system.BCiStartTabItemOTO;
import com.bcpraha.prj.sdbp.pl.to.system.BCigdStartTabItemOTO;
import com.bcpraha.prj.sdbp.pl.to.system.BCnModuleType;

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

	@Autowired
	private BCcPerformanceMonitorLogManager performanceMonitorLogManager;

	private static final String PARAM_BUILD_PROFILE = "PROFILE";
	private static final String PARAM_BUILD_TYPE = "BUILD";
	private static final String PARAM_TABS = "TABS";

	/**
	 * @param aRequest the http request
	 * @param aBuildProfile - ExtJs buildProfile  (see app.json "profiles")
	 * @param aBuildType - ExtJs app buildType ['development', 'production', 'testing']
	 * @param aTabs tabs
	 * @return model and view
	 */
	@RequestMapping(value = "/home" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView home(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_BUILD_PROFILE, required = false) String aBuildProfile,
			@RequestParam(value = PARAM_BUILD_TYPE, required = false) String aBuildType,
			@RequestParam(value = PARAM_TABS, required = false) String aTabs) {

		// Restore the SSO ID and locale
		BCiUserSessionInfoOTO userSessionInfoOTO = sessionFacade.getUserSessionInfo();

		ModelMap model = new ModelMap();

		if (userSessionInfoOTO.isLoginPossibilitiesChoiceNeeded()) {

			String tabs = (String) clientSession.removeAttributeFromFlashMap(PARAM_TABS);

			if (aTabs != null) {
				tabs = aTabs;
			}

			// Get rid of the sensitive URL params
			Map<String, String> urlParams = new HashMap<>();
			if (!StringUtils.isEmpty(aBuildProfile)) {
				urlParams.put(PARAM_BUILD_PROFILE, aBuildProfile);
			}
			if (!StringUtils.isEmpty(aBuildType)) {
				urlParams.put(PARAM_BUILD_TYPE, aBuildType);
			}
			if (StringUtils.isNotEmpty(tabs)) {
				urlParams.put(PARAM_TABS, tabs);
			}
			model.put("needsLogin", "true");
			model.put("urlPage", "/home.view" + BCsControllerHelper.buildUrlParams(urlParams));
		}

		Locale locale = userSessionInfoOTO.getLocale();
		BCnTheme theme = resolveTheme(userSessionInfoOTO.getTheme(), aBuildProfile);
		String buildProfile = "classic-" + theme.getThemeCode();

		String buildType = BCsApplicationConfiguration.getBuildType(); //aBuildType != null ? aBuildType : BCsApplicationConfiguration.getBuildType()
		if (!StringUtils.isEmpty(aBuildType)) {
			buildType = aBuildType;
		}

		model.put("theme", theme.getThemeCode());
		model.put("buildType", buildType);
		model.put("buildProfile", buildProfile);
		model.put("mandant", BCsApplicationConfiguration.getDefaultMandant());
		model.put("versionInfo", getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));
		model.put("startTabs", StringUtils.isEmpty(aTabs) ? null : getJsonSerializer().generateJson(this.parseTabParams(aTabs)));
		model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());

		model.put("locale", locale);
		model.put("localeTag", locale.toLanguageTag());
		model.put("formattingLocale", userSessionInfoOTO.getFormattingLocale());

		if (performanceMonitorLogManager.isPlLoggingEnabled()) {
			model.put("logRequests", true);
		}

		return new ModelAndView("home", model);
	}

	/**
	 * @param aTabs should be one of the following expressions which can be repeated with "|" separator:
	 * 		MODOULETYPE-IDENTIFICATOR - only identificator
	 * 		MODOULETYPE-__PARAM1=PARAM1VALUE,PARAM2=PARAM2VALUE,...,PARAMX=PARAMXVALUE - only optional parameters
	 * 		MODOULETYPE-IDENTIFICATOR__PARAM1=PARAM1VALUE,PARAM2=PARAM2VALUE,...,PARAMX=PARAMXVALUE - both
	 */
	private BCiStartTabItemOTO[] parseTabParams(String aTabs) {

		String[] tabConfigs = aTabs.split("\\|");
		BCiStartTabItemOTO[] result = new BCiStartTabItemOTO[tabConfigs.length];
		BCigdStartTabItemOTO startTabItemOTO;
		String[] split, split1;

		for (int i = 0, len = tabConfigs.length; i < len; i++) {

			split = tabConfigs[i].split("-");
			BCnModuleType moduleType = BCnModuleType.findItem(split[0]);

			startTabItemOTO = new BCcgdStartTabItemOTO();

			startTabItemOTO.setModuleType(moduleType); //first part must always be the module type (separated by dash)

			if (split[1].contains("__")) { //underscore separates ident and optional parameters

				split = split[1].split("__");
				startTabItemOTO.setIdent(convertTabIdent(
						moduleType,
						split[0])); //ident (in case the underscore was the first character, the ident is empty string

				if (split.length > 1) {
					Map<String, String> params = new HashMap<>();
					split1 = split[1].split(",");

					for (String aSplit1 : split1) {
						split = aSplit1.split("=");
						params.put(split[0], split[1]);
					}
					startTabItemOTO.setParams(params); //optional parameters
				}
				else {
					//underscore was the last character, it means there are no optional parameters
					startTabItemOTO.setParams(null);
				}
			}
			else {
				//in case there is no underscore, the whole second part behind the dash is understood as ident (id or gridConfig)
				startTabItemOTO.setIdent(convertTabIdent(moduleType, split[1]));
				startTabItemOTO.setParams(null);
			}
			result[i] = startTabItemOTO;
		}
		return result;
	}

	private BCnTheme resolveTheme(BCnTheme aUsersTheme, String aBuildProfile) {
		BCnTheme theme = aUsersTheme;
		if (StringUtils.isNotEmpty(aBuildProfile) && BCsApplicationConfiguration.isDevelopMode()) {
			theme = BCnTheme.findItemByText(aBuildProfile);
			//String themeCode = aBuildProfile.split("-")[1].toLowerCase();
			//theme = Stream.of(BCnTheme.values()).filter(e -> BCsObjectUtils.objectsEqual(e, themeCode)).findAny().orElse(aTheme);
		}

		if (theme == null) {
			theme = BCsApplicationConfiguration.getTheme();
		}

		if (theme == null) {
			throw new IllegalArgumentException("Theme can not be null!");
		}

		return theme;
	}

	private String convertTabIdent(BCnModuleType aModuleType, String aIdent) {
		String ident;
		if (BCnModuleType.PROMOTE_ACTION_DETAIL.equals(aModuleType)) {
			if (StringUtils.isEmpty(aIdent)) {
				ident = aIdent;
			}
			else {
				/* HPTASK simon.kohout 15.04.2021 10:54 move to facade? */
				BCcEntityDependentDataId promoteActionId = new BCcEntityDependentDataId(
						aIdent,
						BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY);
				ident = promoteActionId.toString();
			}
		}
		else {
			ident = aIdent;
		}
		return ident;
	}

	/**
	 * @param aRequest request
	 * @return model and view
	 */
	@RequestMapping(value = "/error" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView error(HttpServletRequest aRequest) {

		Map<String, Object> flashMapAttributes = clientSession.getFlashMapAttributes();
		Object exceptionMessage = null;
		Object logNumber = null;
		if (flashMapAttributes != null) {
			exceptionMessage = flashMapAttributes.get(BCsJsonSerializerConstants.RESPONSE_MSG);
			logNumber = flashMapAttributes.get(BCsJsonSerializerConstants.RESPONSE_LOG_NUMBER);
		}
		clientSession.removeAttributeFromFlashMap(BCsJsonSerializerConstants.RESPONSE_MSG);
		clientSession.removeAttributeFromFlashMap(BCsJsonSerializerConstants.RESPONSE_LOG_NUMBER);

		ModelMap model = new ModelMap();

		model.put("msg", exceptionMessage);
		model.put("responseLogNumber", logNumber);

		return new ModelAndView("exception", model);
	}

}
