package com.bcpraha.prj.psafs.pl.authentication.oidc;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;

/**
 * <p>
 * Title: {@link BCcClientRegistrationRepository}
 * </p>
 * <p>
 * Description: Client Registration Repository
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2020 8:31
 */
public class BCcClientRegistrationRepository implements ClientRegistrationRepository {

	private final Map<String, ClientRegistration> clientRegistrations;

	/**
	 * @param aClientRegistration client registration
	 */
	public BCcClientRegistrationRepository(BCcClientRegistration aClientRegistration) {
		clientRegistrations = new HashMap<>(1);
		ClientRegistration clientRegistration = aClientRegistration.getClientRegistration();
		clientRegistrations.put(clientRegistration.getRegistrationId(), clientRegistration);
	}

	/**
	 * @param aClientRegistrations client registrations
	 */
	public BCcClientRegistrationRepository(List<BCcClientRegistration> aClientRegistrations) {
		clientRegistrations = aClientRegistrations.stream()
				.map(BCcClientRegistration::getClientRegistration)
				.collect(Collectors.toMap(
						ClientRegistration::getRegistrationId,
						ac -> ac
				));
	}

	@Override
	public ClientRegistration findByRegistrationId(String aRegistrationId) {
		return clientRegistrations.get(aRegistrationId);
	}
}
