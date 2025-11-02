package com.bcpraha.prj.psafs.pl.filter;

import ch.qos.logback.classic.ClassicConstants;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.web.util.UrlUtils;
import org.springframework.web.filter.AbstractRequestLoggingFilter;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * <p>
 * Title: {@link BCcRequestLoggingFilter}
 * </p>
 * <p>
 * Description: Request logging filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2020 10:12
 */
public class BCcRequestLoggingFilter extends AbstractRequestLoggingFilter {

	@Override
	protected boolean shouldLog(HttpServletRequest aRequest) {
		if (!logger.isDebugEnabled()) {
			return false;
		}

		String path = aRequest.getRequestURI();
		if (StringUtils.endsWithAny(path, ".upmedia", ".downmedia", ".json")
				|| StringUtils.contains(path, "/static/")
				|| StringUtils.contains(path, "isalive.html")) {
			return false;
		}

		return true;
	}

	@Override
	protected void beforeRequest(HttpServletRequest aRequest, String aMessage) {
		UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(UrlUtils.buildFullRequestUrl(aRequest))
				.replacePath(aRequest.getContextPath())
				.replaceQuery(null)
				.fragment(null)
				.build();
		String baseUrl = uriComponents.toUriString();

		Enumeration<String> headerNameEnumeration = aRequest.getHeaderNames();
		String headerNames = null;
		if (headerNameEnumeration != null) {
			headerNames = StringUtils.join(headerNameEnumeration.asIterator(), ",");
		}

		Map<String, String> httpParametersMap = new HashMap<>();

		httpParametersMap.put(ClassicConstants.REQUEST_REQUEST_URI, aRequest.getRequestURI());
		httpParametersMap.put("ServerName", aRequest.getServerName());
		httpParametersMap.put("BaseUrl", baseUrl);
		httpParametersMap.put("Headers", headerNames);

		logger.debug(httpParametersMap.toString());
	}

	@Override
	protected void afterRequest(HttpServletRequest aRequest, String aMessage) {
	}
}
