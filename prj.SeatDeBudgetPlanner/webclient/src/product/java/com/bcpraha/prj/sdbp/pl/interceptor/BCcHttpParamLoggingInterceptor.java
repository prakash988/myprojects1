package com.bcpraha.prj.sdbp.pl.interceptor;

import ch.qos.logback.classic.ClassicConstants;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcHttpParamLoggingInterceptor}
 * </p>
 * <p>
 * Description: Logged http parameters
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
 * @date 13.3.2013 11:18:25
 */
public class BCcHttpParamLoggingInterceptor extends HandlerInterceptorAdapter {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler) throws Exception {

		Map<String, String> httpParametersMap = new HashMap<>();
		Map<String, String> mdcContextMap = new HashMap<>();

		mdcContextMap.put(ClassicConstants.REQUEST_REMOTE_HOST_MDC_KEY, aRequest.getRemoteHost());
		mdcContextMap.put(ClassicConstants.REQUEST_USER_AGENT_MDC_KEY, aRequest.getHeader("User-Agent"));
		mdcContextMap.put("httpSessionId", aRequest.getSession().getId());

		httpParametersMap.put("userName", sessionFacade.getCurrentUserDisplayName());
		httpParametersMap.put(ClassicConstants.REQUEST_REQUEST_URI, aRequest.getRequestURI());
		httpParametersMap.put("Parameters", BCsInterceptorUtils.encodeParams(aRequest).toString());

		MDC.setContextMap(mdcContextMap);
		log.debug(httpParametersMap.toString());

		return super.preHandle(aRequest, aResponse, aHandler);
	}

}
