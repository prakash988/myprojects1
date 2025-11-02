package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;

/**
 * <p>
 * Title: {@link BCcPsafsLdapUser}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 16:59
 */
public class BCcPsafsLdapUser implements BCiPsaLdapUser {

	private final Map<String, List<String>> attributeMap;

	/**
	 * @param aAttributeMap attribute map
	 */
	public BCcPsafsLdapUser(Map<String, List<String>> aAttributeMap) {
		attributeMap = Collections.unmodifiableMap(aAttributeMap);
	}

	@Override
	public Map<String, List<String>> getAttributeMap() {
		return attributeMap;
	}
}
