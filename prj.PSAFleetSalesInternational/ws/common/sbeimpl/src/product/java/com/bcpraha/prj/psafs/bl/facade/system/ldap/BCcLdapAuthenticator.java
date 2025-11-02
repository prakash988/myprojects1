package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.StandardClaimNames;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;
import com.bcpraha.lib.customer.psa.sso.BCsPsaSsoConstants;

/**
 * <p>
 * Title: {@link BCcLdapAuthenticator}
 * </p>
 * <p>
 * Description: LDAP authenticator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.12.2020 13:23
 */
public class BCcLdapAuthenticator implements BCiLdapAuthenticator {

	private final Logger logger = LoggerFactory.getLogger(BCcLdapAuthenticator.class);

	private final BCiLdapAttributeResolver userAttributeResolver;

	private final String roleAttributeName;

	private final String roleAttributePrefix;

	/**
	 * @param aUserAttributeResolver user attribute search
	 * @param aRoleAttributeName role attribute name
	 * @param aRoleAttributePrefix role attribute prefix
	 */
	public BCcLdapAuthenticator(
			BCiLdapAttributeResolver aUserAttributeResolver,
			String aRoleAttributeName,
			String aRoleAttributePrefix) {

		userAttributeResolver = aUserAttributeResolver;
		roleAttributeName = aRoleAttributeName;
		roleAttributePrefix = aRoleAttributePrefix.toUpperCase();
	}

	@Override
	public BCiPsaLdapUser authenticate(Authentication aAuthentication) {

		final UsernamePasswordAuthenticationToken userToken = (UsernamePasswordAuthenticationToken) aAuthentication;

		String username = userToken.getName();

		List<String> claimNameList = new ArrayList<>(BCsPsaSsoConstants.CLAIM_NAMES);
		if (!claimNameList.contains(roleAttributeName)) {
			claimNameList.add(roleAttributeName);
		}

		if (logger.isDebugEnabled()) {
			logger.debug("username: " + username + ", claims: " + StringUtils.join(claimNameList, ","));
		}

		Map<String, List<String>> attributeMap = userAttributeResolver.searchForAttributes(username, claimNameList);
		attributeMap.put(StandardClaimNames.SUB, List.of(username));

		List<String> roleDnValueList = attributeMap.remove(roleAttributeName);

		if (roleDnValueList != null) {
			if (logger.isDebugEnabled()) {
				logger.debug("username: " + username + ", role DNs: " + StringUtils.join(roleDnValueList, ","));
			}

			List<String> roleNameList = new ArrayList<>();
			for (String roleDnValue : roleDnValueList) {
				if (StringUtils.isEmpty(roleDnValue)) {
					if (logger.isWarnEnabled()) {
						logger.warn("username: " + username + ", role DNs contains empty string!");
					}
					continue;
				}

				String cn = roleDnValue.toUpperCase().split(",")[0];

				Matcher matcher = Pattern.compile("CN=(.*)").matcher(cn);
				if (matcher.find()) {
					String roleName = matcher.group(1);
					if (!roleAttributePrefix.isEmpty() && !roleName.startsWith(roleAttributePrefix)) {
						continue;
					}

					roleNameList.add(roleName);
				}
			}

			attributeMap.put("roles", roleNameList);
		}
		else {
			if (logger.isWarnEnabled()) {
				logger.warn("username: " + username + ", no role attribute [" + roleAttributeName + "] has been found!");
			}
		}

		return new BCcPsafsLdapUser(attributeMap);
	}

}
