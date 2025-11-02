package com.bcpraha.prj.psafs.pl.authentication.saml;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistration;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrationRepository;

/**
 * <p>
 * Title: {@link BCcRelyingPartyRegistrationRepository}
 * </p>
 * <p>
 * Description: Relying Party Repository
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.03.2023 14:17
 */
public class BCcRelyingPartyRegistrationRepository implements RelyingPartyRegistrationRepository {

	private final Map<String, RelyingPartyRegistration> relyingPartyRegistrations;

	/**
	 * @param aRelyingPartyRegistration relying party registration
	 */
	public BCcRelyingPartyRegistrationRepository(BCcRelyingPartyRegistration aRelyingPartyRegistration) {
		relyingPartyRegistrations = new HashMap<>(1);
		if (aRelyingPartyRegistration.getRegistration() != null) {
			RelyingPartyRegistration relyingPartyRegistration = aRelyingPartyRegistration.getRegistration();
			relyingPartyRegistrations.put(relyingPartyRegistration.getRegistrationId(), relyingPartyRegistration);
		}
	}

	/**
	 * @param aClientRegistrationList relying party registrations
	 */
	public BCcRelyingPartyRegistrationRepository(List<BCcRelyingPartyRegistration> aClientRegistrationList) {
		relyingPartyRegistrations = aClientRegistrationList.stream()
				.map(BCcRelyingPartyRegistration::getRegistration)
				.collect(Collectors.toMap(
						RelyingPartyRegistration::getRegistrationId,
						ac -> ac
				));
	}

	@Override
	public RelyingPartyRegistration findByRegistrationId(String aRegistrationId) {
		return relyingPartyRegistrations.get(aRegistrationId);
	}
}
