package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;

/**
 * <p>
 * Title: {@link BCcFakeLdapAuthenticator}
 * </p>
 * <p>
 * Description: Fake ldap authenticator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.12.2020 9:13
 */
public class BCcFakeLdapAuthenticator implements BCiLdapAuthenticator {

	private final Logger logger = LoggerFactory.getLogger(BCcFakeLdapAuthenticator.class);

	private final Map<String, List<String>> userData;

	/**
	 * @param aUserDbLocation user db location
	 */
	public BCcFakeLdapAuthenticator(String aUserDbLocation) {

		Map<String, List<String>> dummyUserData = parseUserData(aUserDbLocation);
		userData = Collections.unmodifiableMap(dummyUserData);
	}

	@Override
	public BCiPsaLdapUser authenticate(Authentication aAuthentication) {

		if (!(aAuthentication instanceof UsernamePasswordAuthenticationToken)) {
			throw new IllegalStateException("Only UsernamePasswordAuthenticationToken is supported");
		}

		if (userData == null) {
			throw new IllegalStateException("User db has not been loaded!");
		}

		HashMap<String, List<String>> attributeMap = new HashMap<>();
		userData.forEach(attributeMap::put);

		return new BCcPsafsLdapUser(attributeMap);
	}

	private Map<String, List<String>> parseUserData(String aFilePath) {
		InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(aFilePath);
		if (is == null) {
			throw new IllegalStateException("fake ldap user database not found at: " + aFilePath);
		}
		BufferedReader br = new BufferedReader(new InputStreamReader(is));

		Map<String, List<String>> parsedAttributes = new HashMap<>();

		try {
			String line = br.readLine();
			if (line == null) {
				throw new IllegalStateException("Invalid user db!");
			}

			String[] attributes = line.split(",");
			for (String attribute : attributes) {
				String[] vals = attribute.split("=");
				if (vals.length != 2) {
					throw new IllegalStateException("Invalid user db format! Failed to parse line: " + line);
				}
				parsedAttributes.put(vals[0], List.of(vals[1].split("\\|")));
			}
		}
		catch (IOException e) {
			throw new IllegalStateException("Reading fake ldap user database failed", e);
		}
		if (parsedAttributes.isEmpty()) {
			throw new IllegalStateException("The user data is empty!");
		}

		logger.info("The fake ldap user has been loaded");
		return parsedAttributes;
	}
}
