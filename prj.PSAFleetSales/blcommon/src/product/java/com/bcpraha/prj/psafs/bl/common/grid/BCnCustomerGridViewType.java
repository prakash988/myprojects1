package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnCustomerGridViewType}
 * </p>
 * <p>
 * Description: Available program codes of the customer grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 21:39:05
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerGridViewType implements BCiEnumItem, BCiGridViewType {

	/* @formatter:off */
	// default configuration is persistent in a storage 
	DEFAULT("Customer default configuration", null, null),
	CUSTOMERS("Former customer configuration", DEFAULT, null),
	FORMER_CUSTOMERS("Former customer configuration", DEFAULT, null),
	PROSPECTIVE_CUSTOMERS("Former customer configuration", DEFAULT, null);
  /* @formatter:on */

	private final String text;
	private final BCiGridViewType persistedRootViewType;
	private final BCiGridViewType persistedDeltaViewType;
	private final BCiGridViewType persistedFallbackRootViewType;

	/**
	 * @param aText the view type description
	 * @param aRootViewType when this value is <code>not null</code>, it is expected, that this
	 * 		constant represents a delta configuration. When this value is set to <code>null</code>,
	 * 		it is expected, that this constant represents a persisted root configuration.
	 * @param aFallbackRootViewType set this view type when you want to fall back to an alternative
	 * 		view, when this one is not persisted in a storage. The configuration loader service is
	 * 		responsible for reading this property.
	 */
	BCnCustomerGridViewType(final String aText, final BCiGridViewType aRootViewType, final BCiGridViewType aFallbackRootViewType) {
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
