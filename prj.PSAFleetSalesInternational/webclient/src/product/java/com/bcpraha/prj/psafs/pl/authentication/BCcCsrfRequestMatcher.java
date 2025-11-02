package com.bcpraha.prj.psafs.pl.authentication;

import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.web.util.matcher.RequestMatcher;

/**
 * <p>
 * Title: {@link BCcCsrfRequestMatcher}
 * </p>
 * <p>
 * Description: Csrf request matcher
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.08.2024 14:19
 */
public final class BCcCsrfRequestMatcher implements RequestMatcher {

	private final Set<String> excludedMethods;
	private final Set<String> protectedUrlSuffixes;

	private BCcCsrfRequestMatcher() {
		/* see DefaultRequiresCsrfMatcher */
		this.excludedMethods = Set.of("HEAD", "TRACE", "OPTIONS");
		this.protectedUrlSuffixes = Set.of("json", "upmedia");
	}

	@Override
	public boolean matches(HttpServletRequest aRequest) {

		String method = aRequest.getMethod();
		if (this.excludedMethods.contains(method)) {
			return false;
		}

		String path = aRequest.getRequestURI().substring(aRequest.getContextPath().length());
		int idx = path.lastIndexOf(";");
		if (idx > 0) {
			path = path.substring(0, idx);
		}

		String suffix = StringUtils.substringAfterLast(path, ".");
		if (this.protectedUrlSuffixes.contains(suffix)) {
			if (!"GET".equals(method) || !path.startsWith("/static")) {
				return true;
			}
		}

		return false;
	}

}
