package com.bcpraha.prj.psafs.pl.authentication.saml;

import net.shibboleth.utilities.java.support.xml.SerializeSupport;

import java.time.Clock;
import java.util.UUID;

import org.joda.time.DateTime;
import org.opensaml.core.config.ConfigurationService;
import org.opensaml.core.xml.config.XMLObjectProviderRegistry;
import org.opensaml.saml.common.xml.SAMLConstants;
import org.opensaml.saml.saml2.core.AuthnRequest;
import org.opensaml.saml.saml2.core.Issuer;
import org.opensaml.saml.saml2.core.impl.AuthnRequestBuilder;
import org.opensaml.saml.saml2.core.impl.AuthnRequestMarshaller;
import org.opensaml.saml.saml2.core.impl.IssuerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.saml2.core.OpenSamlInitializationService;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticationRequestContext;
import org.w3c.dom.Element;

/**
 * <p>
 * Title: {@link BCcAuthenticationRequestConverter}
 * </p>
 * <p>
 * Description: Authentication Request Converter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.04.2023 10:58
 */
public class BCcAuthenticationRequestConverter implements Converter<Saml2AuthenticationRequestContext, AuthnRequest> {

	static {
		OpenSamlInitializationService.initialize();
	}

	private final Logger log = LoggerFactory.getLogger(BCcAuthenticationRequestConverter.class);

	private final AuthnRequestMarshaller marshaller;
	private final Converter<String, String> assertionConsumerServiceUrlConverter;
	private final Clock clock = Clock.systemUTC();
	private final AuthnRequestBuilder authnRequestBuilder;
	private final IssuerBuilder issuerBuilder;
	private final boolean isHttpRedirectBinding;

	/**
	 * Constructs {@link BCcAuthenticationRequestConverter}
	 *
	 * @param aAssertionConsumerServiceUrlConverter assertion consumer service url converter
	 * @param aIsHttpRedirectBinding Indicates whether the HTTP-Redirect or HTTP-POST binding is used
	 */
	public BCcAuthenticationRequestConverter(
			Converter<String, String> aAssertionConsumerServiceUrlConverter,
			boolean aIsHttpRedirectBinding) {

		assertionConsumerServiceUrlConverter = aAssertionConsumerServiceUrlConverter;
		XMLObjectProviderRegistry registry = ConfigurationService.get(XMLObjectProviderRegistry.class);
		this.marshaller = (AuthnRequestMarshaller) registry.getMarshallerFactory()
				.getMarshaller(AuthnRequest.DEFAULT_ELEMENT_NAME);
		this.authnRequestBuilder = (AuthnRequestBuilder) registry.getBuilderFactory()
				.getBuilder(AuthnRequest.DEFAULT_ELEMENT_NAME);
		this.issuerBuilder = (IssuerBuilder) registry.getBuilderFactory().getBuilder(Issuer.DEFAULT_ELEMENT_NAME);
		this.isHttpRedirectBinding = aIsHttpRedirectBinding;
	}

	@Override
	public AuthnRequest convert(Saml2AuthenticationRequestContext aContext) {
		AuthnRequest authnRequest = createAuthnRequest(
				aContext.getIssuer(),
				aContext.getDestination(),
				assertionConsumerServiceUrlConverter.convert(aContext.getAssertionConsumerServiceUrl()),
				resolveProtocolBinding(aContext));

		if (log.isTraceEnabled()) {
			logAuthRequest(authnRequest);
		}

		return authnRequest;
	}

	private void logAuthRequest(AuthnRequest aAuthnRequest) {
		try {
			Element element = this.marshaller.marshall(aAuthnRequest);
			log.trace("Saml authentication request: " + SerializeSupport.nodeToString(element));
		}
		catch (Throwable ex) {
			log.trace("Logging of the Saml authentication request failed", ex);
		}
	}

	private String resolveProtocolBinding(Saml2AuthenticationRequestContext aContext) {
		if (aContext == null) {
			return isHttpRedirectBinding ? SAMLConstants.SAML2_REDIRECT_BINDING_URI : SAMLConstants.SAML2_POST_BINDING_URI;
		}
		return aContext.getRelyingPartyRegistration().getAssertionConsumerServiceBinding().getUrn();
	}

	private AuthnRequest createAuthnRequest(
			String aIssuer,
			String aDestination,
			String aAssertionConsumerServiceUrl,
			String aProtocolBinding) {
		AuthnRequest auth = this.authnRequestBuilder.buildObject();
		auth.setID("ARQ" + UUID.randomUUID().toString().substring(1));
		auth.setIssueInstant(new DateTime(this.clock.millis()));
		auth.setForceAuthn(Boolean.FALSE);
		auth.setIsPassive(Boolean.FALSE);
		auth.setProtocolBinding(aProtocolBinding);
		Issuer iss = this.issuerBuilder.buildObject();
		iss.setValue(aIssuer);
		auth.setIssuer(iss);
		auth.setDestination(aDestination);
		auth.setAssertionConsumerServiceURL(aAssertionConsumerServiceUrl);
		return auth;
	}
}
