package com.bcpraha.prj.psafs.pl.controller.system;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;

/**
 * <p>
 * Title: {@link BCcLogJavascriptExceptionController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author adam.dressler
 * @date 17.05.2019 12:44
 */
@Controller
@RequestMapping(value = "/exception")
public class BCcLogJavascriptExceptionController extends BCcAbstractJsonController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	/**
	 * Logs javascript exception for the salesman module
	 *
	 * @param aModelMap ModelMap
	 * @param aRequest HttpServleRequest
	 * @param aType Type of the exception
	 * @param aMessage Exception message
	 */
	@RequestMapping(value = "/logException" + EXTENSION_TYPE)
	public void logSalesmanJavascriptException(
			ModelMap aModelMap,
			HttpServletRequest aRequest,
			@RequestParam(value = "type", required = true) BCnMessageType aType,
			@RequestParam(value = "msg", required = true) String aMessage) {
		logJavascriptException(aType, aMessage);
	}

	/**
	 * Logs javascript error with user info
	 *
	 * @param aType Type of the exception
	 * @param aMessage Exception message
	 */
	private void logJavascriptException(
			BCnMessageType aType,
			String aMessage
	) {

		BCiUserSessionInfoOTO locUserSessionInfoOTO;
		locUserSessionInfoOTO = sessionFacade.getUserSessionInfo();

		String locExcMessage;
		locExcMessage = "User info [" + locUserSessionInfoOTO.getDisplayName() + ";" + locUserSessionInfoOTO.getUserRole() + ";"
				+ locUserSessionInfoOTO.getUserId()
				+ "] Javascript error cause: ";

		locExcMessage += aMessage;
		switch (aType) {
		case WARNING:
			getLog().warn(locExcMessage);
			break;
		case INFO:
			getLog().info(locExcMessage);
			break;
		default:
			getLog().error(locExcMessage);
			break;
		}
	}
}