package com.bcpraha.prj.psafs.pl.authentication.saml.mypeople;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLContext;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2Authentication;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.lib.customer.psa.sso.BCiPsaMyPeopleUser;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcMyPeopleAuthenticator}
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
public class BCcMyPeopleAuthenticator {

	private final Logger log = LoggerFactory.getLogger(BCcMyPeopleAuthenticator.class);

	private static final String READ_USER_PROFILES_PATH = "readUserProfiles";
	private static final String USER_NAME_PARAM_NAME = "username";
	private static final String IDENTIFIER_PARAM_NAME = "identifier";

	private static final ParameterizedTypeReference<Map<String, Object>> PARAMETERIZED_RESPONSE_TYPE = new ParameterizedTypeReference<>() {
	};

	private String myPeopleUrl = null;
	private String applicationIdentifier = null;
	private RestOperations restOperations = null;

	private boolean initialized = false;

	/**
	 * Constructs {@link BCcMyPeopleAuthenticator}
	 *
	 * @param aMyPeopleUrl my people url
	 * @param aApplicationIdentifier application identifier
	 * @param aClientCertStoreLocation client cert store location
	 * @param aClientCertStorePassword client cert store password
	 * @param aServerTrustStoreLocation server trust store location
	 * @param aServerTrustStorePassword server trust store password
	 * @param aProxyEnabled proxy enabled
	 * @param aProxyHostName proxy host name
	 * @param aProxyPort proxy port
	 * @param aProxyAuthenticationEnabled proxy authentication enabled
	 * @param aProxyUsername proxy username
	 * @param aProxyPassword proxy password
	 */
	public BCcMyPeopleAuthenticator(
			String aMyPeopleUrl,
			String aApplicationIdentifier,
			String aClientCertStoreLocation,
			String aClientCertStorePassword,
			String aServerTrustStoreLocation,
			String aServerTrustStorePassword,
			Boolean aProxyEnabled,
			String aProxyHostName,
			Integer aProxyPort,
			Boolean aProxyAuthenticationEnabled,
			String aProxyUsername,
			String aProxyPassword) {

		if (StringUtils.isBlank(aMyPeopleUrl) || StringUtils.isBlank(aApplicationIdentifier)) {
			log.debug("My people ws not initialized. It will not be used to retrieve info about users.");
			return;
		}

		initialized = true;
		myPeopleUrl = aMyPeopleUrl;
		applicationIdentifier = aApplicationIdentifier;

		if (StringUtils.isBlank(aClientCertStoreLocation) || StringUtils.isBlank(aClientCertStorePassword)
				|| StringUtils.isBlank(aServerTrustStoreLocation) || StringUtils.isBlank(aServerTrustStorePassword)) {

			restOperations = new RestTemplate();
		}
		else {

			KeyStore clientCertStore;
			try {
				clientCertStore = loadKeyStore(aClientCertStoreLocation, aClientCertStorePassword);
			}
			catch (Exception e) {
				throw new IllegalStateException("Failed to load the key store from path: " + aClientCertStoreLocation, e);
			}

			KeyStore serverTrustStore;
			try {
				serverTrustStore = loadKeyStore(aServerTrustStoreLocation, aServerTrustStorePassword);
			}
			catch (Exception e) {
				throw new IllegalStateException("Failed to load the trust key store from path: " + aServerTrustStoreLocation, e);
			}

			SSLContext sslContext;
			try {
				sslContext = SSLContextBuilder
						.create()
						.loadKeyMaterial(clientCertStore, aClientCertStorePassword.toCharArray())
						.loadTrustMaterial(serverTrustStore, null)
						.build();
			}
			catch (Exception e) {
				throw new IllegalStateException("Failed to read the ssl context for mTLS communication with the service", e);
			}

			HttpClientBuilder httpClientBuilder = HttpClients.custom().setSSLContext(sslContext);

			if (BooleanUtils.isTrue(aProxyEnabled)) {
				httpClientBuilder.setProxy(new HttpHost(aProxyHostName, aProxyPort));
			}

			if (BooleanUtils.isTrue(aProxyAuthenticationEnabled)) {

				BasicCredentialsProvider basicCredentialsProvider = new BasicCredentialsProvider();
				basicCredentialsProvider.setCredentials(
						new AuthScope(aProxyHostName, aProxyPort),
						new UsernamePasswordCredentials(aProxyUsername, aProxyPassword));

				httpClientBuilder.setDefaultCredentialsProvider(basicCredentialsProvider);
			}

			ClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory(httpClientBuilder.build());

			restOperations = new RestTemplate(clientHttpRequestFactory);

		}
	}

	private KeyStore loadKeyStore(String aPath, String aPwd) {
		KeyStore keyStore;
		try {
			keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
		}
		catch (KeyStoreException e) {
			throw new IllegalStateException("Failed to initiate a key store", e);
		}

		InputStream keyStoreInputStream;
		try {
			keyStoreInputStream = BCsStreamUtils.loadStream(null, aPath, true);
		}
		catch (IOException e) {
			throw new IllegalStateException("Failed to load the key store file at path: " + aPath, e);
		}

		try {
			keyStore.load(keyStoreInputStream, aPwd.toCharArray());
		}
		catch (Exception e) {
			throw new IllegalStateException("Failed to load the key store from the loaded file at path: " + aPath, e);
		}

		return keyStore;
	}

	/**
	 * Authenticates the user via MyPeople WS
	 *
	 * @param aAuthentication the SAML authentication
	 * @param aPrincipal the principal
	 * @return the authentication
	 */
	public Authentication authenticate(Saml2Authentication aAuthentication, Saml2AuthenticatedPrincipal aPrincipal) {

		/* HPTASK roman.kunovsky 08.08.2023 11:32 Shall we throw an exception when the WS is not initialized ? */
		if (initialized) {
			String username = aPrincipal.getName(); /* HPTASK vojtech.foret 22.03.2023 15:21 maybe a different attribute in the principal??? */

			Map<String, List<Object>> attributeMap = aPrincipal.getAttributes();
			Map<String, Object> response = getMyPeopleResponse(username);

			/* Enrich the saml authentication with the MyPeople data */
			attributeMap.put(
					BCsCommonConsts.MY_PEOPLE_DATA_ATTRIBUTE,
					List.of(new BCcPsaMyPeopleUser(response))); /* HPTASK vojtech.foret 22.03.2023 15:52 is this a good solution */
		}

		return aAuthentication;
	}

	private Map<String, Object> getMyPeopleResponse(String aUsername) {
		String url = myPeopleUrl;
		if (!url.endsWith("/")) {
			url = url + "/";
		}
		url = url + READ_USER_PROFILES_PATH;

		URI uri = UriComponentsBuilder.fromUriString(url)
				.queryParam(USER_NAME_PARAM_NAME, aUsername)
				.queryParam(IDENTIFIER_PARAM_NAME, applicationIdentifier)
				.build()
				.toUri();
		RequestEntity<?> request = new RequestEntity<>(HttpMethod.GET, uri);

		try {
			ResponseEntity<Map<String, Object>> response = this.restOperations.exchange(request, PARAMETERIZED_RESPONSE_TYPE);

			Map<String, Object> responseBody = response.getBody();
			if (responseBody == null) {
				throw new InternalAuthenticationServiceException("MyPeople web service returned an empty body response");
			}

			if (log.isDebugEnabled()) {
				log.debug("MyPeople response: " + response.toString());
			}

			HttpStatus statusCode = response.getStatusCode();
			if (statusCode.isError()) {
				throw new InternalAuthenticationServiceException("MyPeople web service returned the error [" + statusCode.toString() + "]");
			}

			return responseBody;
		}
		catch (RestClientException ex) {
			throw new InternalAuthenticationServiceException("Communication with the MyPeople web service failed", ex);
		}
	}

	private static class BCcPsaMyPeopleUser implements BCiPsaMyPeopleUser {

		private final Map<String, Object> attributeMap;

		BCcPsaMyPeopleUser(Map<String, Object> aAttributeMap) {
			attributeMap = aAttributeMap;
		}

		@Override
		public Map<String, Object> getAttributeMap() {
			return attributeMap;
		}
	}
}
