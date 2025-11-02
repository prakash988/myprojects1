package com.bcpraha.prj.hdsm.pl.session;

import java.util.Map;

/**
 * <p>
 * Title: {@link BCiClientSession}
 * </p>
 * <p>
 * Description: The session scope for client
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 17. 3. 2014 10:54:00
 */
public interface BCiClientSession {

	/**
	 * @return the flashMapAttributes
	 */
	Map<String, Object> getFlashMapAttributes();

	/**
	 * Set flashMapAttributes
	 *
	 * @param aFlashMapAttributes the flash map
	 */
	void setFlashMapAttributes(Map<String, Object> aFlashMapAttributes);

	/**
	 * Adds attribute to the flash map
	 *
	 * @param aParamName the name of the attribute
	 * @param aValue the value of the attr
	 */
	void addFlashAttribute(String aParamName, Object aValue);

	/**
	 * Removes attribute from map
	 *
	 * @param aAttributeName the attribute name
	 */
	Object removeAttributeFromFlashMap(String aAttributeName);
}
