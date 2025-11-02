package com.bcpraha.prj.psafs.pl.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bcpraha.common.spring.web.controller.BCcAbstractJstlController;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcMailConfirmationJstlController}
 * </p>
 * <p>
 * Description: A controller for processing link confirmation requests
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
 * @date 10. 3. 2014 16:24:54
 */
@Controller
public class BCcMailConfirmationJstlController extends BCcAbstractJstlController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiCustomerFacade customerFacade;

	private static final String PARAM_LINK_TOKEN = "LINK_TOKEN";
	private static final String PARAM_BUILD_TYPE = "BUILD";

	/**
	 * @param aRequest the http request
	 * @param aBuildType - ExtJs app buildType ['development', 'production', 'testing']
	 * @param aLinkTokenString link token string
	 * @return model and view
	 */
	@RequestMapping(value = "/confirmation" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView link(
			HttpServletRequest aRequest,
			@RequestParam(value = PARAM_BUILD_TYPE, required = false) String aBuildType,
			@RequestParam(value = PARAM_LINK_TOKEN, required = true) String aLinkTokenString) {

		return new ModelAndView();
		/* HPTASK simon.kohout 30.07.2020 16:00 i guess this does not make no longer sense... */
//		BCiEmailSupportLinkData emailSupportLinkData = BCsEmailSupportUtils.parseLinkData(aLinkTokenString);
//		BCnMandant mandant = emailSupportLinkData.getMandant();
//
//		sessionFacade.login(
//				emailSupportLinkData.getUserId(),
//				emailSupportLinkData.getUserRole(),
//				mandant,
//				BCsApplicationConfiguration.getLocale(),
//				BCsApplicationConfiguration.getTimeZone());
//
//		try {
//
//			BCiUserSessionInfoOTO userSessionInfoOTO = sessionFacade.getUserSessionInfo();
//			ModelMap model = new ModelMap();
//
//			model.put("userInfo", this.getJsonSerializer().generateJson(userSessionInfoOTO));
//			model.put("isDevelopMode", BCsApplicationConfiguration.isDevelopMode());
//			model.put("versionInfo", this.getJsonSerializer().generateJson(BCsApplicationConfiguration.getVersionInfo()));
//
//			model.put("mandant_context", mandant.getName().toLowerCase());
//			model.put("mandant", mandant);
//
//			String debugMode = aDebug != null ? aDebug : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isDebugSource());
//			String mergeMode = aMerge != null ? aMerge : BooleanUtils.toStringTrueFalse(BCsApplicationConfiguration.isMergeSource());
//			model.put("useDebugSources", debugMode);
//			model.put("useMergedResources", mergeMode);
//
//			if (emailSupportLinkData.getSupportType() == null) {
//
//				String optInEmailBody = null;
//
//				switch (emailSupportLinkData.getLinkDataType()) {
//				case CUSTOMER:
//					optInEmailBody = customerFacade.getCustomerOptInEmailBody(emailSupportLinkData.getDataId());
//					break;
//				case CUSTOMER_PERSON:
//					optInEmailBody = customerFacade.getCustomerPersonOptInEmailBody(emailSupportLinkData.getDataId());
//					break;
//				default:
//					break;
//				}
//
//				model.put("mailBody", optInEmailBody);
//
//				return new ModelAndView("optInDisplay", model);
//			}
//			else {
//
//				boolean isInvalid = false;
//				try {
//					switch (emailSupportLinkData.getLinkDataType()) {
//					case CUSTOMER:
//						customerFacade.modifyCustomerEmailSupportType(
//								emailSupportLinkData.getDataId(),
//								emailSupportLinkData.getEmail(),
//								emailSupportLinkData.getSupportType(),
//								emailSupportLinkData.getCreateTimeMillis());
//						break;
//
//					case CUSTOMER_PERSON:
//						customerFacade.modifyCustomerPersonEmailSupportType(
//								emailSupportLinkData.getDataId(),
//								emailSupportLinkData.getEmail(),
//								emailSupportLinkData.getSupportType(),
//								emailSupportLinkData.getCreateTimeMillis());
//						break;
//
//					default:
//						break;
//					}
//				}
//				catch (BCxInvalidDataException e) {
//					isInvalid = true;
//				}
//
//				model.put("isDenial", BCnEmailSupportType.NO_CONSENT.equals(emailSupportLinkData.getSupportType()));
//				model.put("isInvalid", isInvalid);
//
//				ModelAndView modelAndView;
//
//				modelAndView = new ModelAndView("confirmationExt6", model);
//
//				return modelAndView;
//			}
//		}
//		finally {
//			sessionFacade.logout();
//		}
	}
}
