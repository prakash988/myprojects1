package com.bcpraha.prj.psafs.pl.authentication.saml;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.BooleanUtils;
import org.springframework.security.web.util.matcher.RequestMatcher;

/**
 * <p>
 * Title: {@link BCcSamlRequestMatcher}
 * </p>
 * <p>
 * Description: Saml Entry Point Request Matcher
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 08.03.2023 18:17
 */
public class BCcSamlRequestMatcher implements RequestMatcher {

	private static final String SAML_PARAM_NAME = "isSaml";

	private final boolean isEnabled;
	private final boolean isSamlDefault;

	/**
	 * Constructs {@link BCcSamlRequestMatcher}
	 *
	 * @param aIsEnabled is enabled
	 * @param aIsSamlDefault is saml default
	 */
	public BCcSamlRequestMatcher(boolean aIsEnabled, boolean aIsSamlDefault) {
		isEnabled = aIsEnabled;
		isSamlDefault = aIsSamlDefault;
	}

	@Override
	public boolean matches(HttpServletRequest aRequest) {

		if (!isEnabled) {
			return false;
		}

		String isSamlParamValue = aRequest.getParameter(SAML_PARAM_NAME);
		if (isSamlParamValue == null) {
			return isSamlDefault;
		}
		else {
			return BooleanUtils.toBoolean(isSamlParamValue);
		}
	}
}
