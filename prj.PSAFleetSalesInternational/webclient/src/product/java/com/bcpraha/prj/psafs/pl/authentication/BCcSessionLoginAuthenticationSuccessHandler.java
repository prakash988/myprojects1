package com.bcpraha.prj.psafs.pl.authentication;

import java.io.IOException;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.savedrequest.RequestCache;
import org.springframework.security.web.savedrequest.SavedRequest;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.util.MultiValueMap;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import com.bcpraha.common.common.datamng.BCcAbstractDataId;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.pl.common.BCsWebclientConsts;

/**
 * <p>
 * Title: {@link BCcSessionLoginAuthenticationSuccessHandler}
 * </p>
 * <p>
 * Description: Authentication listener
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.06.2020 13:30
 */
public class BCcSessionLoginAuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	private final RequestMatcher c1stMatcher = new AntPathRequestMatcher(BCsWebclientConsts.C1ST_VIEW_REQUEST_MAPPING);

	private RequestCache requestCache;

	/**
	 *
	 */
	public BCcSessionLoginAuthenticationSuccessHandler() {
		this.setRequestCache(new HttpSessionRequestCache());
	}

	@Override
	public void onAuthenticationSuccess(HttpServletRequest aRequest, HttpServletResponse aResponse, Authentication aAuthentication)
			throws IOException, ServletException {

		try {
			BCiC1stLoginDataOTO c1stLoginDataOTO = resolveC1stLoginData(aRequest, aResponse);
			if (c1stLoginDataOTO != null) {
				if (logger.isDebugEnabled()) {
					String loginParameters = Stream.of(
							c1stLoginDataOTO.getMarketId(),
							c1stLoginDataOTO.getMandantId(),
							c1stLoginDataOTO.getDealerId()).filter(Objects::nonNull).map(
							BCcAbstractDataId::toString).collect(Collectors.joining(";"));

					logger.debug("C1st login parameters : [" + loginParameters + "]");
				}

				sessionFacade.login(c1stLoginDataOTO.getMarketId(), c1stLoginDataOTO.getMandantId(), c1stLoginDataOTO.getDealerId());
			}
			else {
				sessionFacade.login(null, null, null);
			}

			super.onAuthenticationSuccess(aRequest, aResponse, aAuthentication);
		}
		catch (Throwable e) {
			SecurityContextHolder.clearContext();
			throw new InternalAuthenticationServiceException(
					"An internal error occured during logging into the application",
					e);
		}
	}

	@Override
	public void setRequestCache(RequestCache aRequestCache) {
		this.requestCache = aRequestCache;
		super.setRequestCache(requestCache);
	}

	private BCiC1stLoginDataOTO resolveC1stLoginData(HttpServletRequest aRequest, HttpServletResponse aResponse) {

		if (c1stMatcher.matches(aRequest)) {
			logger.debug("Request matches c1st.");

			BCiC1stLoginDataOTO c1stLoginDataOTO = externalSystemFacade.getC1stLoginData(
					aRequest.getParameter(BCsWebclientConsts.C1ST_PARAM_COUNTRY_CODE),
					aRequest.getParameter(BCsWebclientConsts.C1ST_PARAM_BRAND_CODE),
					aRequest.getParameter(BCsWebclientConsts.C1ST_PARAM_DEALER_NUMBER),
					aRequest.getParameter(BCsWebclientConsts.C1ST_PARAM_WEBDAC_OIC_CODE));
			return c1stLoginDataOTO;
		}

		SavedRequest savedRequest = requestCache.getRequest(aRequest, aResponse);
		if (savedRequest == null) {
			return null;
		}

		UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(savedRequest.getRedirectUrl()).build();

		if (!StringUtils.endsWithIgnoreCase(uriComponents.getPath(), BCsWebclientConsts.C1ST_VIEW_REQUEST_MAPPING)
				&& !StringUtils.endsWithIgnoreCase(uriComponents.getPath(), BCsWebclientConsts.C1ST_VIEW_REQUEST_MAPPING + ".view")) {
			return null;
		}

		logger.debug("Saved request matches c1st.");

		MultiValueMap<String, String> queryParams = uriComponents.getQueryParams();
		BCiC1stLoginDataOTO c1stLoginDataOTO = externalSystemFacade.getC1stLoginData(
				queryParams.getFirst(BCsWebclientConsts.C1ST_PARAM_COUNTRY_CODE),
				queryParams.getFirst(BCsWebclientConsts.C1ST_PARAM_BRAND_CODE),
				queryParams.getFirst(BCsWebclientConsts.C1ST_PARAM_DEALER_NUMBER),
				queryParams.getFirst(BCsWebclientConsts.C1ST_PARAM_WEBDAC_OIC_CODE));

		return c1stLoginDataOTO;

	}

}
