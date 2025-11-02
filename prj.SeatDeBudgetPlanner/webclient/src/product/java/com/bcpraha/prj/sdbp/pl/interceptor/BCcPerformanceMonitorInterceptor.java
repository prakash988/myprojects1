package com.bcpraha.prj.sdbp.pl.interceptor;

import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdbp.pl.system.BCcPerformanceMonitorLogManager;
import com.bcpraha.prj.sdbp.pl.system.BCsPerformanceMonitorUtils;

/**
 * <p>
 * Title: {@link BCcPerformanceMonitorInterceptor}
 * </p>
 * <p>
 * Description: Stress test interceptor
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

			String logMsg = BCsPerformanceMonitorUtils.resolvePerformanceMonitorLogMsg(
					requestId,
					sessionFacade.getCurrentUserDisplayName(),
					aRequest.getRequestURI(),
					BCsInterceptorUtils.encodeParams(aRequest).toString(),
					startTime,
					endTime,
					plStartTimestamp);

			log.debug(logMsg);

		}

		super.afterCompletion(aRequest, aResponse, aHandler, aException);
	}
}
