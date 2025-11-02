package com.bcpraha.prj.sdbp.pl.session;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title: {@link BCcClientSession}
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
 * @date 17. 3. 2014 10:26:01
 * @version $Rev$
 */
public class BCcClientSession implements BCiClientSession, Serializable {

	private Map<String, Object> flashMapAttributes;

	/**
	 * Constructs {@link BCcClientSession}
	 */
	public BCcClientSession() {
		super();
		this.flashMapAttributes = null;

	}

	@Override
	public Map<String, Object> getFlashMapAttributes() {
		return this.flashMapAttributes;
	}

	@Override
	public void setFlashMapAttributes(Map<String, Object> aFlashMapAttributes) {
		this.flashMapAttributes = aFlashMapAttributes;
	}

	@Override
	public void addFlashAttribute(String aParamName, Object aValue) {
		if (this.flashMapAttributes == null) {
			this.flashMapAttributes = new HashMap<>();
		}

		this.flashMapAttributes.put(aParamName, aValue);
	}

	@Override
	public Object getFlashMapAttribute(String aParamName) {
		if (this.flashMapAttributes == null) {
			return null;
		}
		return this.flashMapAttributes.get(aParamName);
	}

	@Override
	public Object removeAttributeFromFlashMap(String aAttributeName) {
		if (this.flashMapAttributes != null) {
			return flashMapAttributes.remove(aAttributeName);
		}
		return null;
	}

	private static final long serialVersionUID = 1L;
}
