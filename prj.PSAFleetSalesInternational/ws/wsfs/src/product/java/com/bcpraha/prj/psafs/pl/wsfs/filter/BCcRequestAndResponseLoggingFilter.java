package com.bcpraha.prj.psafs.pl.wsfs.filter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

/**
 * <p>
 * Title: {@link BCcRequestAndResponseLoggingFilter}
 * </p>
 * <p>
 * Description: Request And Response Logging Filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.01.2023 10:22
 */
public class BCcRequestAndResponseLoggingFilter extends OncePerRequestFilter {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	protected void doFilterInternal(HttpServletRequest aRequest, HttpServletResponse aResponse, FilterChain aFilterChain)
			throws ServletException, IOException {

		ContentCachingRequestWrapper request = new ContentCachingRequestWrapper(aRequest);
		ContentCachingResponseWrapper response = new ContentCachingResponseWrapper(aResponse);

		try {
			aFilterChain.doFilter(request, response);
		}
		finally {
			if (log.isDebugEnabled()) {
				logRequest(request);
				logResponse(response);
			}
			response.copyBodyToResponse();
		}
	}

	private void logRequest(ContentCachingRequestWrapper aRequest) {

		String url = aRequest.getRequestURL().toString();
		String method = aRequest.getMethod();
		List<Pair<String, String>> headerList = resolveHeaders(aRequest);
		String requestBody = IOUtils.toString(aRequest.getContentAsByteArray(), aRequest.getCharacterEncoding());

		log.debug("-- REQUEST --");
		log.debug("Method: " + method);
		log.debug("Url: " + url);
		log.debug("Headers: " + headerList.stream().map(e -> e.getKey() + "=" + e.getValue()).collect(Collectors.joining(", ")));
		log.debug("Request Body: " + requestBody);
	}

	private void logResponse(ContentCachingResponseWrapper aResponse) {

		int status = aResponse.getStatus();
		List<Pair<String, String>> headerList = resolveHeaders(aResponse);
		String responseBody = IOUtils.toString(aResponse.getContentAsByteArray(), aResponse.getCharacterEncoding());

		log.debug("-- RESPONSE --");
		log.debug("Status: " + status);
		log.debug("Headers: " + headerList.stream().map(e -> e.getKey() + "=" + e.getValue()).collect(Collectors.joining(", ")));
		log.debug("Response Body: " + responseBody);
	}

	private List<Pair<String, String>> resolveHeaders(HttpServletRequest aRequest) {
		if (aRequest.getHeaderNames() == null) {
			return List.of();
		}
		return resolveHeaders(aRequest.getHeaderNames().asIterator(), aRequest::getHeader);
	}

	private List<Pair<String, String>> resolveHeaders(HttpServletResponse aResponse) {
		if (aResponse.getHeaderNames() == null) {
			return List.of();
		}
		return resolveHeaders(aResponse.getHeaderNames().iterator(), aResponse::getHeader);
	}

	private List<Pair<String, String>> resolveHeaders(Iterator<String> aHeaderNames, Function<String, String> aHeaderValueResolver) {
		if (aHeaderNames == null) {
			return List.of();
		}

		List<Pair<String, String>> headerList = new ArrayList<>();

		while (aHeaderNames.hasNext()) {
			String headerName = aHeaderNames.next();
			String headerValue = aHeaderValueResolver.apply(headerName);

			headerList.add(Pair.of(headerName, headerValue));
		}

		return headerList;
	}

}
