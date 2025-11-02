package com.bcpraha.prj.sdbp.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnPromoteActionGridViewType}
 * </p>
 * <p>
 * Description: Promote action grid view type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:13
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionGridViewType implements BCiEnumItem, BCiGridViewType {

	// default configuration is persistent in a storage
	DEFAULT("Promote action default configuration", null, null),
	BUDGET_ANALYSIS("Budget analysis configuration", null, null),
	PUBLISHED("Promote action overview configuration - published", null, null),
	OVERDRAFT_AMOUNT_YELLOW_WARNING("Promote action overview configuration - overdraft amount yellow warning", null, null),
	OVERDRAFT_AMOUNT_RED_WARNING("Promote action overview configuration - overdraft amount red warning", null, null),
	UNDERDRAFT_AMOUNT_YELLOW_WARNING("Promote action overview configuration - underdraft amount yellow warning", null, null),
	UNDERDRAFT_AMOUNT_RED_WARNING("Promote action overview configuration - underdraft amount red warning", null, null),
	OVERDRAFT_VOLUME_YELLOW_WARNING("Promote action overview configuration - overdraft volume yellow warning", null, null),
	OVERDRAFT_VOLUME_RED_WARNING("Promote action overview configuration - overdraft volume red warning", null, null),
	UNDERDRAFT_VOLUME_YELLOW_WARNING("Promote action overview configuration - underdraft volume yellow warning", null, null),
	UNDERDRAFT_VOLUME_RED_WARNING("Promote action overview configuration - underdraft volume red warning", null, null);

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
	BCnPromoteActionGridViewType(
			final String aText,
			final BCiGridViewType aRootViewType,
			final BCiGridViewType aFallbackRootViewType) {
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
