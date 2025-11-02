package com.bcpraha.prj.psafs.pl.interceptor;

import ch.qos.logback.classic.ClassicConstants;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.util.UrlUtils;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import com.bcpraha.common.util.cipher.BCsCipherUtils;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcHttpParamLoggingInterceptor}
 * </p>
 * <p>
 * Description: Logged http parameteres
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @date 13.3.2013 11:18:25
 * @version $Rev$
 */
public class BCcHttpParamLoggingInterceptor extends HandlerInterceptorAdapter {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiSessionFacade sessionFacade;

	private static final String KEY = "1k2E3y+-";

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler) throws Exception {

		Map<String, String> mdcContextMap = new HashMap<>();

		mdcContextMap.put(ClassicConstants.REQUEST_REMOTE_HOST_MDC_KEY, aRequest.getRemoteHost());
		mdcContextMap.put(ClassicConstants.REQUEST_USER_AGENT_MDC_KEY, aRequest.getHeader("User-Agent"));
		mdcContextMap.put("httpSessionId", aRequest.getSession().getId());

		if (log.isDebugEnabled()) {
			UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(UrlUtils.buildFullRequestUrl(aRequest))
					.replacePath(aRequest.getContextPath())
					.replaceQuery(null)
					.fragment(null)
					.build();
			String baseUrl = uriComponents.toUriString();

			Map<String, String> httpParametersMap = new HashMap<>();

			httpParametersMap.put("userName", sessionFacade.getCurrentUserDisplayName());
			httpParametersMap.put(ClassicConstants.REQUEST_REQUEST_URI, aRequest.getRequestURI());
			httpParametersMap.put("Parameters", encodeParams(aRequest).toString());
			httpParametersMap.put("ServerName", aRequest.getServerName());
			httpParametersMap.put("BaseUrl", baseUrl);

			log.debug(httpParametersMap.toString());
		}

		MDC.setContextMap(mdcContextMap);

		return super.preHandle(aRequest, aResponse, aHandler);
	}

	private Map<String, String> encodeParams(HttpServletRequest aRequest) {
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
