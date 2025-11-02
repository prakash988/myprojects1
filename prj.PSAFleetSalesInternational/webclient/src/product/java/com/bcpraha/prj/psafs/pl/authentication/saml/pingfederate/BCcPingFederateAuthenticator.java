package com.bcpraha.prj.psafs.pl.authentication.saml.pingfederate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.naming.directory.SearchControls;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ldap.core.support.BaseLdapPathContextSource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.ldap.SpringSecurityLdapTemplate;
import org.springframework.security.oauth2.core.oidc.StandardClaimNames;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2Authentication;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;
import com.bcpraha.lib.customer.psa.sso.BCsPsaSsoConstants;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcPingFederateAuthenticator}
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
public class BCcPingFederateAuthenticator {

	private final Logger logger = LoggerFactory.getLogger(BCcPingFederateAuthenticator.class);

	private final SpringSecurityLdapTemplate ldapTemplate;

	private final String searchBase;
	private final String searchFilter;
	private final String externalSearchFilter;

	private final String domainAttributeName;
	private final String internalDomainName;

	private final String internalUserIdentAttributeName;
	private final String externalUserIdentAttributeName;

	private final List<String> roleAttributeNameList;
	private final String roleAttributePrefix;

	private final Map<String, String> ldapClaimNameAliasMap;

	/**
	 * Constructs {@link BCcPingFederateAuthenticator}
	 *
	 * @param aSearchBase search base
	 * @param aSearchFilter search filter
	 * @param aExternalSearchFilter the search filter for external user
	 * @param aContextSource context source
	 * @param aDomainAttributeName the domain attribute name
	 * @param aInternalDomainName the name of the internal domain
	 * @param aInternalUserIdentAttributeName the attribute name of the internal user identification
	 * @param aExternalUserIdentAttributeName the attribute name of the external user identification
	 * @param aRoleAttributeNameList role attribute name
	 * @param aRoleAttributePrefix role attribute prefix
	 */
	public BCcPingFederateAuthenticator(
			String aSearchBase,
			String aSearchFilter,
			String aExternalSearchFilter,
			BaseLdapPathContextSource aContextSource,
			String aDomainAttributeName,
			String aInternalDomainName,
			String aInternalUserIdentAttributeName,
			String aExternalUserIdentAttributeName,
			List<String> aRoleAttributeNameList,
			String aRoleAttributePrefix) {

		searchBase = aSearchBase;
		searchFilter = aSearchFilter;
		externalSearchFilter = aExternalSearchFilter;

		ldapTemplate = new SpringSecurityLdapTemplate(aContextSource);
		SearchControls searchControls = new SearchControls();
		searchControls.setSearchScope(SearchControls.SUBTREE_SCOPE);
		ldapTemplate.setSearchControls(searchControls);

		domainAttributeName = aDomainAttributeName;
		internalDomainName = aInternalDomainName;
		internalUserIdentAttributeName = aInternalUserIdentAttributeName;
		externalUserIdentAttributeName = aExternalUserIdentAttributeName;

		roleAttributeNameList = aRoleAttributeNameList;
		roleAttributePrefix = aRoleAttributePrefix.toUpperCase();

		ldapClaimNameAliasMap = new HashMap<>();
		ldapClaimNameAliasMap.put(BCsPsaSsoConstants.FIRST_NAME_CLAIM_NAME, "givenName");
		ldapClaimNameAliasMap.put(BCsPsaSsoConstants.LAST_NAME_CLAIM_NAME, "sn");
		ldapClaimNameAliasMap.put(StandardClaimNames.EMAIL, "mail");
		ldapClaimNameAliasMap.put(BCsPsaSsoConstants.COUNTRY_CLAIM_NAME, "c");
	}

	/**
	 * @param aAuthentication authentication
	 * @param aPrincipal principal
	 * @return BCiPsaLdapUser
	 */
	public Authentication authenticate(Saml2Authentication aAuthentication, Saml2AuthenticatedPrincipal aPrincipal) {

		String username = aPrincipal.getName();
		if (StringUtils.isNotEmpty(username)) {
			username = username.toUpperCase();
		}

		boolean externalUser;
		if (StringUtils.isNoneEmpty(this.domainAttributeName)) {
			List<Object> attribute = aPrincipal.getAttribute(this.domainAttributeName);
			if (attribute != null) {
				logger.debug("Domain attributes: " + attribute);
				boolean isInternalDomain = attribute.stream()
						.filter(Objects::nonNull)
						.map(Object::toString)
						.anyMatch(e -> StringUtils.containsIgnoreCase(e, internalDomainName));
				if (isInternalDomain) {
					logger.debug("Internal domain [" + internalDomainName + "] was found among the attributes. The user is marked as internal");
					externalUser = false;
				}
				else {
					logger.debug("Internal domain [" + internalDomainName + "] was not found among the attributes. The user is marked as external");
					externalUser = true;
				}
			}
			else {
				logger.warn("No values found for the domain attribute " + this.domainAttributeName + "!");
				externalUser = false;
			}
		}
		else {
			logger.warn("No domain attribute has been defined!");
			externalUser = false;
		}

		List<String> claimNameList = new ArrayList<>(BCsPsaSsoConstants.CLAIM_NAMES);

		roleAttributeNameList.stream()
				.filter(e -> !claimNameList.contains(e))
				.forEach(claimNameList::add);
		ldapClaimNameAliasMap.values().stream().filter(e -> !claimNameList.contains(e)).forEach(claimNameList::add);
		if (!claimNameList.contains(this.internalUserIdentAttributeName)) {
			claimNameList.add(this.internalUserIdentAttributeName);
		}
		if (!claimNameList.contains(this.externalUserIdentAttributeName)) {
			claimNameList.add(this.externalUserIdentAttributeName);
		}
		if (logger.isDebugEnabled()) {
			logger.debug("username: " + username + ", claims: " + StringUtils.join(claimNameList, ","));
		}

		Map<String, List<String>> attributeMap = searchForAttributes(username, externalUser, claimNameList);

		List<String> internalUserIdentValueList = attributeMap.get(this.internalUserIdentAttributeName);
		List<String> userIdentList;
		if (internalUserIdentValueList != null && !internalUserIdentValueList.isEmpty()) {
			logger.debug("The user identification from the attribute [" + this.internalUserIdentAttributeName + "] is used: [" + internalUserIdentValueList + "]");
			userIdentList = internalUserIdentValueList;
		}
		else {
			logger.debug("The username [" + username + "] is used as the user identification");
			userIdentList = List.of(username);
		}
		attributeMap.put(StandardClaimNames.SUB, userIdentList);


		List<String> externalUserIdentList = attributeMap.get(this.externalUserIdentAttributeName);
		if (externalUserIdentList != null && !externalUserIdentList.isEmpty()) {
			logger.debug("The external user identification from the attribute [" + this.externalUserIdentAttributeName + "] is used: [" + externalUserIdentList + "]");
		}
		attributeMap.put(BCsCommonConsts.EXTERNAL_USER_IDENT_ATTRIBUTE, externalUserIdentList);

		Set<String> roleNameSet = new HashSet<>();
		for (String roleAttributeName : roleAttributeNameList) {
			List<String> roleDnValueList = attributeMap.remove(roleAttributeName);

			if (roleDnValueList != null) {
				if (logger.isDebugEnabled()) {
					logger.debug(
							"username: " + username + ", role attribute [" + roleAttributeName + "] role DNs: " + StringUtils.join(roleDnValueList, ","));
				}

				for (String roleDnValue : roleDnValueList) {
					if (StringUtils.isEmpty(roleDnValue)) {
						if (logger.isWarnEnabled()) {
							logger.warn("username: " + username + ", role attribute [" + roleAttributeName + "] role DNs contains empty string!");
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

						roleNameSet.add(roleName);
					}
				}
			}
			else {
				if (logger.isWarnEnabled()) {
					logger.warn("username: " + username + ", no role attribute [" + roleAttributeName + "] has been found!");
				}
			}
		}
		if (logger.isDebugEnabled()) {
			logger.debug("username: " + username + ", LDAP attribute names: " + StringUtils.join(attributeMap.keySet(), ","));
		}

		ldapClaimNameAliasMap.entrySet().stream()
				.filter(e -> attributeMap.get(e.getKey()) == null)
				.forEach(e -> attributeMap.put(e.getKey(), attributeMap.get(e.getValue())));

		attributeMap.put(BCsPsaSsoConstants.USER_ROLE_CLAIM_NAME, new ArrayList<>(roleNameSet));
		BCcPingFederateUser pingFederateUser = new BCcPingFederateUser(attributeMap);

		UsernamePasswordAuthenticationToken result = new UsernamePasswordAuthenticationToken(pingFederateUser, null);
		return result;
	}

	private Map<String, List<String>> searchForAttributes(String aUsername, boolean aIsExternal, List<String> aAttrs) {
		Set<Map<String, List<String>>> attributes = ldapTemplate.searchForMultipleAttributeValues(
				searchBase,
				aIsExternal ? externalSearchFilter : searchFilter,
				new String[] { aUsername },
				aAttrs.toArray(new String[0]));

		if (attributes.size() > 1) {
			throw new IllegalStateException("More " + (aIsExternal ? "external" : "") + "users with the username [" + aUsername + "] found");
		}
		return attributes.stream().findAny().orElseThrow(() -> new IllegalStateException(
				(aIsExternal ? "External user" : "User") + "with username [" + aUsername + "] not found in LDAP"));
	}

	private static class BCcPingFederateUser implements BCiPsaLdapUser {

		private final Map<String, List<String>> attributeMap;

		/**
		 * @param aAttributeMap attribute map
		 */
		public BCcPingFederateUser(Map<String, List<String>> aAttributeMap) {
			attributeMap = Collections.unmodifiableMap(aAttributeMap);
		}

		@Override
		public Map<String, List<String>> getAttributeMap() {
			return attributeMap;
		}
	}

}
