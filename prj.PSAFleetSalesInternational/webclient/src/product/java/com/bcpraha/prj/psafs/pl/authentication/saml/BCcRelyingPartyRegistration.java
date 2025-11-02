package com.bcpraha.prj.psafs.pl.authentication.saml;

import net.shibboleth.utilities.java.support.component.ComponentInitializationException;
import net.shibboleth.utilities.java.support.resolver.CriteriaSet;
import net.shibboleth.utilities.java.support.resolver.ResolverException;
import net.shibboleth.utilities.java.support.resource.Resource;
import net.shibboleth.utilities.java.support.xml.ParserPool;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import javax.annotation.Nonnull;

import org.apache.commons.lang3.StringUtils;
import org.opensaml.core.criterion.EntityIdCriterion;
import org.opensaml.core.xml.config.XMLObjectProviderRegistrySupport;
import org.opensaml.saml.metadata.resolver.impl.AbstractReloadingMetadataResolver;
import org.opensaml.saml.metadata.resolver.impl.FilesystemMetadataResolver;
import org.opensaml.saml.metadata.resolver.impl.ResourceBackedMetadataResolver;
import org.opensaml.saml.saml2.metadata.EntityDescriptor;
import org.opensaml.saml.saml2.metadata.IDPSSODescriptor;
import org.opensaml.saml.saml2.metadata.KeyDescriptor;
import org.opensaml.saml.saml2.metadata.SingleSignOnService;
import org.opensaml.security.credential.UsageType;
import org.opensaml.security.x509.X509Support;
import org.opensaml.xmlsec.signature.KeyInfo;
import org.opensaml.xmlsec.signature.X509Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.saml2.core.OpenSamlInitializationService;
import org.springframework.security.saml2.core.Saml2X509Credential;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistration;
import org.springframework.security.saml2.provider.service.registration.Saml2MessageBinding;

import com.bcpraha.common.util.BCsStreamUtils;

/**
 * <p>
 * Title: {@link BCcRelyingPartyRegistration}
 * </p>
 * <p>
 * Description: Relying Paty Registration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.03.2023 14:03
 */
public class BCcRelyingPartyRegistration {

	private static final String BEGIN_CERTIFICATE_PREFIX = "-----BEGIN CERTIFICATE-----";
	private static final String END_CERTIFICATE_POSTFIX = "-----END CERTIFICATE-----";

	private final Logger log = LoggerFactory.getLogger(BCcRelyingPartyRegistration.class);

	static {
		OpenSamlInitializationService.initialize();
	}

	private final RelyingPartyRegistration registration;

	/**
	 * Constructs {@link BCcRelyingPartyRegistration}
	 *
	 * @param aIsSamlEnabled is saml enabled
	 * @param aRegistrationId registration id
	 * @param aEntityId entity id
	 * @param aConsumerServiceLocation consumer service location
	 * @param aIdpEntityId idp entity id
	 * @param aIdpUrl idp url
	 * @param aCertPath cert path
	 * @param aMetadataPath metadata path
	 * @param aIsHttpRedirectBinding Indicates whether the HTTP-Redirect or HTTP-POST binding is used
	 */
	public BCcRelyingPartyRegistration(
			boolean aIsSamlEnabled,
			String aRegistrationId,
			String aEntityId,
			String aConsumerServiceLocation,
			String aIdpEntityId,
			String aIdpUrl,
			String aCertPath,
			String aMetadataPath,
			boolean aIsHttpRedirectBinding) {

		if (!aIsSamlEnabled) {
			registration = null;
			return;
		}

		String idpUrl;
		byte[] certificateBytes;

		if (StringUtils.isNotEmpty(aMetadataPath)) {
			File metadataFile = new File(aMetadataPath);
			AbstractReloadingMetadataResolver metadataResolver;
			if (metadataFile.exists()) {
				log.debug("Reading saml idp metadata from a file: " + aMetadataPath);
				try {
					metadataResolver = new FilesystemMetadataResolver(metadataFile);
				}
				catch (ResolverException e) {
					throw new IllegalStateException("Failed to create a metadata resolver for file: " + aMetadataPath, e);
				}
			}
			else {
				log.debug("Metadata not found in file system. Trying to read them from classpath.");
				Resource metadataResource = new BCcClassPathResource(aMetadataPath);
				try {
					metadataResolver = new ResourceBackedMetadataResolver(metadataResource);
				}
				catch (IOException e) {
					throw new IllegalStateException("Failed to create a metadata resolver for file: " + aMetadataPath, e);
				}
			}
			metadataResolver.setId("metadataResolverId");
			ParserPool parserPool = XMLObjectProviderRegistrySupport.getParserPool();
			if (parserPool == null) {
				throw new IllegalStateException("Open saml parser pool was not initialized");
			}
			metadataResolver.setParserPool(parserPool);
			try {
				metadataResolver.initialize();
			}
			catch (ComponentInitializationException aE) {
				throw new IllegalStateException("Failed to create a metadata resolver for: " + aMetadataPath);
			}

			EntityDescriptor entityDescriptor;
			try {
				entityDescriptor = metadataResolver.resolveSingle(new CriteriaSet(new EntityIdCriterion(aIdpEntityId)));
			}
			catch (ResolverException e) {
				throw new IllegalStateException("Failed to read the saml idp metadata: " + aMetadataPath, e);
			}
			if (entityDescriptor == null) {
				throw new IllegalStateException("No entity found in the saml idp metadata");
			}

			IDPSSODescriptor idpSsoDescriptor = entityDescriptor.getIDPSSODescriptor("urn:oasis:names:tc:SAML:2.0:protocol");

			KeyDescriptor keyDescriptor = idpSsoDescriptor.getKeyDescriptors().stream()
					.filter(e -> e.getUse().equals(UsageType.SIGNING))
					.findAny()
					.orElseThrow(() -> new IllegalStateException("No signing key descriptor found in idp metadata"));

			KeyInfo keyInfoMetadata = keyDescriptor.getKeyInfo();
			if (keyInfoMetadata == null) {
				throw new IllegalStateException("No signature key info metadata found in the saml idp metadata");
			}

			if (keyInfoMetadata.getX509Datas().size() != 1) {
				throw new IllegalStateException(
						"A unique x509 Data was not found in the saml idp metadata. Found: " + keyInfoMetadata.getX509Datas().size());
			}
			X509Data x509Data = keyInfoMetadata.getX509Datas().get(0);

			if (x509Data.getX509Certificates().size() != 1) {
				throw new IllegalStateException(
						"A unique x509 certificate was not found in the saml idp metadata. Found: " + keyInfoMetadata.getX509Datas().size());
			}
			String x509CertificateValue = x509Data.getX509Certificates().get(0).getValue();
			if (x509CertificateValue == null) {
				throw new IllegalStateException("x509 certificate in the idp metadata has no value");
			}

			if (!StringUtils.startsWith(x509CertificateValue, BEGIN_CERTIFICATE_PREFIX)) {
				x509CertificateValue = BEGIN_CERTIFICATE_PREFIX + "\n" + x509CertificateValue + "\n" + END_CERTIFICATE_POSTFIX;
			}

			certificateBytes = x509CertificateValue.getBytes(Charset.defaultCharset());

			SingleSignOnService singleSignOnService = idpSsoDescriptor.getSingleSignOnServices().stream()
					.filter(e -> e.getBinding().equals("urn:oasis:names:tc:SAML:2.0:bindings:HTTP-Redirect"))
					.findAny()
					.orElseThrow(() -> new IllegalStateException("No HTTP-Redirect SSO Service found in the saml idp metadata"));

			idpUrl = singleSignOnService.getLocation();

		}
		else {
			log.debug("Reading the adfs metadata from properties");

			idpUrl = aIdpUrl;
			try {
				certificateBytes = BCsStreamUtils.loadStream(null, aCertPath, true).readAllBytes();
			}
			catch (IOException e) {
				throw new IllegalStateException("Failed to read the certificate from: " + aCertPath, e);
			}
		}

		X509Certificate certificate;
		try {
			certificate = X509Support.decodeCertificate(certificateBytes);
		}
		catch (CertificateException e) {
			throw new IllegalStateException("Failed to decode the saml sso certificate", e);
		}

		if (certificate == null) {
			throw new IllegalStateException("Failed to decode the saml sso certificate");
		}
		Saml2X509Credential credential = Saml2X509Credential.verification(certificate);

		registration = RelyingPartyRegistration
				.withRegistrationId(aRegistrationId)
				.entityId(aEntityId)
				.assertionConsumerServiceLocation(aConsumerServiceLocation)
				.assertionConsumerServiceBinding(aIsHttpRedirectBinding ? Saml2MessageBinding.REDIRECT : Saml2MessageBinding.POST)
				.assertingPartyDetails(party -> party
						.entityId(aIdpEntityId)
						.singleSignOnServiceBinding(aIsHttpRedirectBinding ? Saml2MessageBinding.REDIRECT : Saml2MessageBinding.POST)
						.singleSignOnServiceLocation(idpUrl)
						.wantAuthnRequestsSigned(false)
						.verificationX509Credentials(c -> c.add(credential))
				).build();
	}

	/**
	 * @return the registration
	 */
	public RelyingPartyRegistration getRegistration() {
		return registration;
	}

	/**
	 * A simple implementation of {@link Resource} for usage in {@link ResourceBackedMetadataResolver} which uses only
	 * a few methods.
	 */
	private static class BCcClassPathResource implements Resource {

		private final String path;

		public BCcClassPathResource(String aPath) {
			path = aPath;
		}

		@Override
		public boolean exists() {
			return true;
		}

		@Override
		public boolean isReadable() {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public boolean isOpen() {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public URL getURL() throws IOException {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public URI getURI() throws IOException {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public File getFile() throws IOException {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Nonnull
		@Override
		public InputStream getInputStream() throws IOException {
			InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
			if (is == null) {
				throw new IllegalStateException("Resource not found at: " + path);
			}
			return is;
		}

		@Override
		public long contentLength() throws IOException {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public long lastModified() throws IOException {
			return 0;
		}

		@Override
		public Resource createRelativeResource(String aS) throws IOException {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public String getFilename() {
			throw new UnsupportedOperationException("Method not implemented yet");
		}

		@Override
		public String getDescription() {
			return path;
		}
	}
}
