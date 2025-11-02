package com.bcpraha.prj.psafs.pl.authentication.oidc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * <p>
 * Title: {@link BCcAuthorizationRequestCustomizer}
 * </p>
 * <p>
 * Description: Authorization request customizer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.01.2021 15:24
 */
public class BCcAuthorizationRequestCustomizer implements Consumer<OAuth2AuthorizationRequest.Builder> {

	private String publicBaseUrl;
	private List<String> publicHttpHeaderList;
	private List<String> supportedActionList = List.of("login", "authorize");

	@Override
	public void accept(OAuth2AuthorizationRequest.Builder aBuilder) {

		if (publicBaseUrl == null || publicHttpHeaderList == null) {
			return;
		}

		ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
		if (requestAttributes == null) {
			return;
		}

		HttpServletRequest request = requestAttributes.getRequest();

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
			return;
		}

		OAuth2AuthorizationRequest authorizationRequest = aBuilder.build();
		String redirectUri = authorizationRequest.getRedirectUri();
		UriComponents uriComponents = UriComponentsBuilder.fromUriString(redirectUri).build();
		String path = resolvePath(uriComponents.getPath());
		if (path == null) {
			return;
		}

		String publicRedirectUrl = UriComponentsBuilder.fromUriString(publicBaseUrl)
				.path(path)
				.query(uriComponents.getQuery())
				.toUriString();
		aBuilder.redirectUri(publicRedirectUrl);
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
	 * @param aPublicBaseUrl public base url
	 */
	public void setPublicBaseUrl(String aPublicBaseUrl) {
		publicBaseUrl = aPublicBaseUrl;
	}

	/**
	 * @param aPublicHttpHeaders public http headers
	 */
	public void setPublicHttpHeaders(String aPublicHttpHeaders) {
		if (StringUtils.isEmpty(aPublicHttpHeaders)) {
			this.publicHttpHeaderList = Collections.emptyList();
		}
		else {
			this.publicHttpHeaderList = Arrays.asList(aPublicHttpHeaders.split(","));
		}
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
