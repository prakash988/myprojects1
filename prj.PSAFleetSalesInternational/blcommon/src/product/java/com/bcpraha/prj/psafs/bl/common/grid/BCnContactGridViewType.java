package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnContactGridViewType}
 * </p>
 * <p>
 * Description: Available program codes of the contact grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 22.2.2012 9:52:34
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnContactGridViewType implements BCiEnumItem, BCiGridViewType {

	/* @formatter:off */
	// default configuration is persistent in a storage 
	DEFAULT("Contact default configuration", null, null),
	// configuration for all contacts will be dynamically created from default one 
	ALL("Task all configuration", DEFAULT, null),
	// configuration for red contacts will be dynamically created from default one 
	RED("Task red configuration", DEFAULT, null),
	// configuration for yellow contacts will be dynamically created from default one 
	YELLOW("Task yellow configuration", DEFAULT, null),
	// configuration for green contacts will be dynamically created from default one 
	GREEN("Task green configuration", DEFAULT, null),
	DEALER_CONTACT("Dealer contact configuration", DEFAULT, null),
	CUSTOMER_CONTACT("Customer contact configuration", DEFAULT, null);
  /* @formatter:on */

	private final String text;
	private final BCiGridViewType persistedRootViewType;
	private final BCiGridViewType persistedDeltaViewType;
	private final BCiGridViewType persistedFallbackRootViewType;

	/**
	 * @param aText the view type description
	 * @param aRootViewType when this value is <code>not null</code>, it is expected, that this
	 *        constant represents a delta configuration. When this value is set to <code>null</code>,
	 *        it is expected, that this constant represents a persisted root configuration.
	 * @param aFallbackRootViewType set this view type when you want to fall back to an alternative
	 *        view, when this one is not persisted in a storage. The configuration loader service is
	 *        responsible for reading this property.
	 */
	BCnContactGridViewType(final String aText, final BCiGridViewType aRootViewType, final BCiGridViewType aFallbackRootViewType) {
		this.text = aText;
		this.persistedRootViewType = aRootViewType == null ? this : aRootViewType;
		this.persistedDeltaViewType = aRootViewType == null ? null : this;
		this.persistedFallbackRootViewType = aFallbackRootViewType;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiGridViewType getRootViewType() {
		return this.persistedRootViewType;
	}

	@Override
	public BCiGridViewType getFallbackRootViewType() {
		return this.persistedFallbackRootViewType;
	}

	@Override
	public BCiGridViewType getDeltaViewType() {
		return this.persistedDeltaViewType;
	}

	@Override
	public String getProgramCode() {
		return this.name();
	}

	@Override
	public boolean isDelta() {
		return this.persistedDeltaViewType != null;
	}

	@Override
	public String getName() {
		return name();
	}

}
