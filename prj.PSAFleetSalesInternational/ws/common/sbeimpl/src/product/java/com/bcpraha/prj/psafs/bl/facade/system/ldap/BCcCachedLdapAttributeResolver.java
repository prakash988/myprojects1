package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.naming.directory.SearchControls;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.ldap.core.support.BaseLdapPathContextSource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.ldap.SpringSecurityLdapTemplate;

/**
 * <p>
 * Title: {@link BCcCachedLdapAttributeResolver}
 * </p>
 * <p>
 * Description: LDAP Attribute Search
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.01.2021 9:03
 */
public class BCcCachedLdapAttributeResolver implements BCiLdapCachedAttributeResolver {

	private final Logger logger = LoggerFactory.getLogger(BCcCachedLdapAttributeResolver.class);

	private final SpringSecurityLdapTemplate ldapTemplate;

	private final String searchBase;
	private final String searchFilter;

	/**
	 * @param aSearchBase search base
	 * @param aSearchFilter search filter
	 * @param aContextSource context source
	 */
	public BCcCachedLdapAttributeResolver(
			String aSearchBase,
			String aSearchFilter,
			BaseLdapPathContextSource aContextSource) {

		searchBase = aSearchBase;
		searchFilter = aSearchFilter;

		ldapTemplate = new SpringSecurityLdapTemplate(aContextSource);
		SearchControls searchControls = new SearchControls();
		searchControls.setSearchScope(SearchControls.SUBTREE_SCOPE);
		ldapTemplate.setSearchControls(searchControls);
	}

	@Override
	@Cacheable(cacheNames = "searchForAttributes")
	public Map<String, List<String>> searchForAttributes(String aUsername, List<String> aAttrs) {
		Set<Map<String, List<String>>> attributes = ldapTemplate.searchForMultipleAttributeValues(
				searchBase,
				searchFilter,
				new String[] { aUsername },
				aAttrs.toArray(new String[0]));

		if (attributes.size() > 1) {
			throw new IllegalStateException("More users with the username [" + aUsername + "] found");
		}
		return attributes.stream().findAny().orElseThrow(() -> new IllegalStateException(
				"User with username [" + aUsername + "] not found in LDAP"));
	}

	@Override
	@CacheEvict(value = { "searchForAttributes" }, allEntries = true)
	@Scheduled(fixedDelayString = "${ldap.cacheEvictDelay}")
	public void evictCache() {
		logger.debug("Cache evicted!");
	}
}
