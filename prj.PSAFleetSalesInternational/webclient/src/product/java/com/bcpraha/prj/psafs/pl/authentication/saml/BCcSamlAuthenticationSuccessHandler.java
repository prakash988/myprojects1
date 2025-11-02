package com.bcpraha.prj.psafs.pl.authentication.saml;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2Authentication;

import com.bcpraha.prj.psafs.pl.authentication.BCcSessionLoginAuthenticationSuccessHandler;
import com.bcpraha.prj.psafs.pl.authentication.saml.mypeople.BCcMyPeopleAuthenticator;
import com.bcpraha.prj.psafs.pl.authentication.saml.pingfederate.BCcPingFederateAuthenticator;

/**
 * <p>
 * Title: {@link BCcSamlAuthenticationSuccessHandler}
 * </p>
 * <p>
 * Description: Saml Authentication Success Handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2023 12:18
 */
public class BCcSamlAuthenticationSuccessHandler extends BCcSessionLoginAuthenticationSuccessHandler {

	private final Logger log = LoggerFactory.getLogger(BCcSamlAuthenticationSuccessHandler.class);

	private final BCcMyPeopleAuthenticator myPeopleAuthenticator;

	private final BCcPingFederateAuthenticator pingFederateAuthenticator;
	private final String myPeopleDiscriminatorPropertyName;

	/**
	 * Constructs {@link BCcSamlAuthenticationSuccessHandler}
	 *
	 * @param aMyPeopleAuthenticator my people authenticator
	 * @param aPingFederateAuthenticator ping federate authenticator
	 * @param aMyPeopleDiscriminatorPropertyName my people discriminator property name
	 */
	public BCcSamlAuthenticationSuccessHandler(
			BCcMyPeopleAuthenticator aMyPeopleAuthenticator,
			BCcPingFederateAuthenticator aPingFederateAuthenticator, String aMyPeopleDiscriminatorPropertyName) {

		myPeopleAuthenticator = aMyPeopleAuthenticator;
		pingFederateAuthenticator = aPingFederateAuthenticator;
		myPeopleDiscriminatorPropertyName = aMyPeopleDiscriminatorPropertyName;

		if (log.isDebugEnabled()) {
			log.debug("BCcSamlAuthenticationSuccessHandler - MyPeopleDiscriminatorPropertyName: " + myPeopleDiscriminatorPropertyName);
		}
	}

	@Override
	public void onAuthenticationSuccess(
			HttpServletRequest aRequest,
			HttpServletResponse aResponse,
			Authentication aAuthentication) throws IOException, ServletException {

		if (!(aAuthentication instanceof Saml2Authentication)) {
			throw new InternalAuthenticationServiceException(
					"This success handler only supports saml authentication. instead found: " + aAuthentication.getClass());
		}

		Object principal = aAuthentication.getPrincipal();
		if (!(principal instanceof Saml2AuthenticatedPrincipal)) {
			throw new InternalAuthenticationServiceException(
					"Saml principal not found in the saml authentication. Instead found: " + principal.getClass());
		}

		try {
			Saml2Authentication originalAuthentication = (Saml2Authentication) aAuthentication;
			Saml2AuthenticatedPrincipal samlPrincipal = (Saml2AuthenticatedPrincipal) principal;

			Map<String, List<Object>> attributeMap = samlPrincipal.getAttributes();
			if (log.isDebugEnabled()) {
				String attributes = attributeMap.toString();
				log.debug("SAML attributes: " + attributes);
			}

			boolean useMyPeople = false;
			if (StringUtils.isNoneEmpty(this.myPeopleDiscriminatorPropertyName)) {
				List<Object> attribute = samlPrincipal.getAttribute(this.myPeopleDiscriminatorPropertyName);
				if (attribute != null) {
					log.debug("myPeopleDiscriminator attributes: " + attribute);
					useMyPeople = attribute.stream().filter(Objects::nonNull).map(Object::toString).anyMatch(BooleanUtils::toBoolean);
				}
			}

			Authentication authentication;
			if (useMyPeople) {
				authentication = myPeopleAuthenticator.authenticate(originalAuthentication, samlPrincipal);
			}
			else {
				authentication = pingFederateAuthenticator.authenticate(originalAuthentication, samlPrincipal);
			}

			SecurityContextHolder.getContext().setAuthentication(authentication);

		}
		catch (InternalAuthenticationServiceException e) {
			throw e;
		}
		catch (Exception e) {
			throw new InternalAuthenticationServiceException("An internal error occured during logging into the application", e);
		}

		super.onAuthenticationSuccess(aRequest, aResponse, aAuthentication);
	}

}
