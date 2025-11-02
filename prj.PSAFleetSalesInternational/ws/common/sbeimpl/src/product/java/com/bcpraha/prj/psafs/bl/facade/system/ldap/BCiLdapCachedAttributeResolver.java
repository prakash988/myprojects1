package com.bcpraha.prj.psafs.bl.facade.system.ldap;

/**
 * <p>
 * Title: {@link BCiLdapCachedAttributeResolver}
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
 * @date 25.01.2021 19:33
 */
public interface BCiLdapCachedAttributeResolver extends BCiLdapAttributeResolver {

	/**
	 * evicts cache
	 */
	void evictCache();

}
