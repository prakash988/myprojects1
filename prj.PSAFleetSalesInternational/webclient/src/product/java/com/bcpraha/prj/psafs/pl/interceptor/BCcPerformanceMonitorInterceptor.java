package com.bcpraha.prj.psafs.pl.interceptor;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.common.util.cipher.BCsCipherUtils;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.pl.system.BCcPerformanceMonitorLogManager;
import com.bcpraha.prj.psafs.pl.system.BCsPerformanceMonitorUtils;

/**
 * <p>
 * Title: {@link BCcPerformanceMonitorInterceptor}
 * </p>
 * <p>
 * Description: Performance monitor interceptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 4. 1. 2017 9:58:28
 */
public class BCcPerformanceMonitorInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCcPerformanceMonitorLogManager logManager;

	private static final String KEY = "1k2E3y+-";
	private static final String REQUEST_ID_PARAM_NAME = "requestId";
	private static final String START_TIMESTAMP_PARAM_NAME = "startTimestamp";

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler)
			throws Exception {

		Logger log = logManager.getBlLog();

		if (log.isDebugEnabled()) {
			String requestId = UUID.randomUUID().toString();
			long startTime = System.currentTimeMillis();
			aRequest.setAttribute("startTime", startTime);
			aRequest.setAttribute("requestId", requestId);
		}

		return super.preHandle(aRequest, aResponse, aHandler);
	}

	@Override
	public void postHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) {
		Logger log = logManager.getBlLog();
		if (log.isDebugEnabled()) {
			aModelAndView.getModelMap().put(REQUEST_ID_PARAM_NAME, aRequest.getAttribute("requestId"));
		}
	}

	@Override
	public void afterCompletion(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, Exception aException)
			throws Exception {

		Logger log = logManager.getBlLog();
		if (log.isDebugEnabled()) {
			long startTime = (Long) aRequest.getAttribute("startTime");
			String requestId = (String) aRequest.getAttribute("requestId");
			long endTime = System.currentTimeMillis();

			String[] timestampParam = aRequest.getParameterValues(START_TIMESTAMP_PARAM_NAME);
			Long plStartTimestamp = null;
			if (timestampParam != null && timestampParam.length > 0) {
				plStartTimestamp = Long.parseLong(timestampParam[0]);
			}

			HttpSession session = aRequest.getSession(false);
			String currentUserDisplayName;
			if (session != null) {
				currentUserDisplayName = sessionFacade.getCurrentUserDisplayName();
			}
			else {
				/* Session has been already invalidated */
				currentUserDisplayName = "NONE";
			}

			String logMsg = BCsPerformanceMonitorUtils.resolvePerformanceMonitorLogMsg(
					requestId,
					currentUserDisplayName,
					aRequest.getRequestURI(),
					encodeParams(aRequest).toString(),
					startTime,
					endTime,
					plStartTimestamp);

			log.debug(logMsg);

		}

		super.afterCompletion(aRequest, aResponse, aHandler, aException);
	}

	protected Map<String, String> encodeParams(HttpServletRequest aRequest) {
		Map<String, String> map = new HashMap<>();
		Enumeration<String> names = aRequest.getParameterNames();
		while (names.hasMoreElements()) {
			String name = names.nextElement();
			String val = Arrays.toString(aRequest.getParameterValues(name));
			if ("password".equalsIgnoreCase(name)) {
				String ciphered;
				try {
					ciphered = BCsCipherUtils.encryptString(val, KEY.getBytes(StandardCharsets.UTF_8));
				}
				catch (Throwable t) {
					ciphered = val;
				}
				val = ciphered;
			}
			map.put(name, val);
		}
		return map;
	}
}
