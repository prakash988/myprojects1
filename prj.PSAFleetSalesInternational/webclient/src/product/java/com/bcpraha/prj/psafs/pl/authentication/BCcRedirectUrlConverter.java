package com.bcpraha.prj.psafs.pl.authentication;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * <p>
 * Title: {@link BCcRedirectUrlConverter}
 * </p>
 * <p>
 * Description: Redirect Url Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.04.2023 8:41
 */
public class BCcRedirectUrlConverter implements Converter<String, String> {

	private final Logger log = LoggerFactory.getLogger(BCcRedirectUrlConverter.class);

	private final String publicBaseUrl;
	private final List<String> publicHttpHeaderList;
	private List<String> supportedActionList = List.of("login", "authorize");

	/**
	 * Constructs {@link BCcRedirectUrlConverter}
	 *
	 * @param aPublicBaseUrl public base url
	 * @param aPublicHttpHeaders public http headers
	 */
	public BCcRedirectUrlConverter(String aPublicBaseUrl, String aPublicHttpHeaders) {
		publicBaseUrl = aPublicBaseUrl;
		if (StringUtils.isEmpty(aPublicHttpHeaders)) {
			this.publicHttpHeaderList = Collections.emptyList();
		}
		else {
			this.publicHttpHeaderList = Arrays.asList(aPublicHttpHeaders.split(","));
		}
	}

	/**
	 *
	 * @param aOriginalUrl original url
	 * @return converted url
	 */
	@Override
	public String convert(String aOriginalUrl) {


		ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
		if (requestAttributes == null) {
			log.warn("Request attributes not found when converting redirect URL: " + aOriginalUrl);
			return aOriginalUrl;
		}

		HttpServletRequest request = requestAttributes.getRequest();

		if (log.isDebugEnabled()) {
			log.debug("Checking public http headers: " + String.join(", ", publicHttpHeaderList));
			log.debug("Found http headers: " + Collections.list(request.getHeaderNames()).stream()
					.map(headerName -> Pair.of(headerName, request.getHeader(headerName)))
					.map(p -> p.getLeft() + ": " + p.getRight())
					.collect(Collectors.joining(", ")));
		}
		boolean replaceBaseUrl = false;
		if (StringUtils.isNotBlank(publicBaseUrl)) {
			for (String publicHttpHeader : publicHttpHeaderList) {
				if (StringUtils.isBlank(publicHttpHeader)) {
					continue;
				}
				String headerValue = request.getHeader(publicHttpHeader);
				if (headerValue != null) {
					replaceBaseUrl = true;
					break;
				}
			}
		}
		if (!replaceBaseUrl) {
			return aOriginalUrl;
		}

		UriComponents uriComponents = UriComponentsBuilder.fromUriString(aOriginalUrl).build();
		String path = resolvePath(uriComponents.getPath());
		if (path == null) {
			log.warn("Path not found in redirect url when converting it: " + aOriginalUrl);
			return aOriginalUrl;
		}

		String publicRedirectUrl = UriComponentsBuilder.fromUriString(publicBaseUrl)
				.path(path)
				.query(uriComponents.getQuery())
				.toUriString();

		return publicRedirectUrl;
	}

	private String resolvePath(String aPath) {
		if (aPath == null) {
			return null;
		}

		if (supportedActionList == null || supportedActionList.isEmpty()) {
			return aPath;
		}

		int index = supportedActionList.stream().map(e -> aPath.indexOf("/" + e + "/")).filter(e -> e > -1).findFirst().orElse(-1);
		if (index < 0) {
			return aPath;
		}

		String path = StringUtils.substring(aPath, index);
		return path;

	}

	/**
	 * Sets supported actions.
	 *
	 * @param aSupportedActions the a supported actions
	 */
	public void setSupportedActions(String aSupportedActions) {
		if (StringUtils.isEmpty(aSupportedActions)) {
			this.supportedActionList = Collections.emptyList();
		}
		else {
			this.supportedActionList = Arrays.asList(aSupportedActions.split(","));
		}
	}
}
