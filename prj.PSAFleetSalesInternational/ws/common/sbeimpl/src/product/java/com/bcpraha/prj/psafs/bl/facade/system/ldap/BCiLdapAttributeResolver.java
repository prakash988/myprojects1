package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * Title: {@link BCiLdapAttributeResolver}
 * </p>
 * <p>
 * Description: LDAP Attribute resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.01.2021 9:12
 */
public interface BCiLdapAttributeResolver {

	/**
	 * @param aUsername username
	 * @param aAttrs attribute names
	 * @return map of values of the attributes
	 */
	Map<String, List<String>> searchForAttributes(String aUsername, List<String> aAttrs);

}
