/*
 * Copyright 2002-2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.bcpraha.prj.psafs.pl.session;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.InMemoryOAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientId;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.util.Assert;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

/**
 * <p>
 * Title: {@link BCcHazelcastOAuth2AuthorizedClientService}
 * </p>
 * <p>
 * Description: InMemoryOAuth2AuthorizedClientService with hazelcast support
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.09.2022 23:30
 * @see InMemoryOAuth2AuthorizedClientService
 */
public final class BCcHazelcastOAuth2AuthorizedClientService implements OAuth2AuthorizedClientService {
	private final IMap<OAuth2AuthorizedClientId, OAuth2AuthorizedClient> authorizedClients;
	private final ClientRegistrationRepository clientRegistrationRepository;

	/**
	 * Constructs an {@code InMemoryOAuth2AuthorizedClientService} using the provided parameters.
	 *
	 * @param aClientRegistrationRepository the repository of client registrations
	 * @param aHazelcastInstance hazelcast instance
	 * @since 5.2
	 */
	public BCcHazelcastOAuth2AuthorizedClientService(
			ClientRegistrationRepository aClientRegistrationRepository,
			HazelcastInstance aHazelcastInstance) {
		Assert.notNull(aClientRegistrationRepository, "aClientRegistrationRepository cannot be null");
		Assert.notNull(aHazelcastInstance, "Hazelcast instance cannot be empty");
		this.clientRegistrationRepository = aClientRegistrationRepository;
		this.authorizedClients = aHazelcastInstance.getMap("authorizedClientMap");
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T extends OAuth2AuthorizedClient> T loadAuthorizedClient(String aClientRegistrationId, String aPrincipalName) {
		Assert.hasText(aClientRegistrationId, "aClientRegistrationId cannot be empty");
		Assert.hasText(aPrincipalName, "aPrincipalName cannot be empty");
		ClientRegistration registration = this.clientRegistrationRepository.findByRegistrationId(aClientRegistrationId);
		if (registration == null) {
			return null;
		}
		return (T) this.authorizedClients.get(new OAuth2AuthorizedClientId(aClientRegistrationId, aPrincipalName));
	}

	@Override
	public void saveAuthorizedClient(OAuth2AuthorizedClient aAuthorizedClient, Authentication aPrincipal) {
		Assert.notNull(aAuthorizedClient, "aAuthorizedClient cannot be null");
		Assert.notNull(aPrincipal, "aPrincipal cannot be null");

		this.authorizedClients.put(new OAuth2AuthorizedClientId(
				aAuthorizedClient.getClientRegistration().getRegistrationId(),
				aPrincipal.getName()), aAuthorizedClient);
	}

	@Override
	public void removeAuthorizedClient(String aClientRegistrationId, String aPrincipalName) {
		Assert.hasText(aClientRegistrationId, "aClientRegistrationId cannot be empty");
		Assert.hasText(aPrincipalName, "aPrincipalName cannot be empty");
		ClientRegistration registration = this.clientRegistrationRepository.findByRegistrationId(aClientRegistrationId);
		if (registration != null) {
			this.authorizedClients.remove(new OAuth2AuthorizedClientId(aClientRegistrationId, aPrincipalName));
		}
	}
}
