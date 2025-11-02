package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationAdvertisingSubsidyGridViewType}
 * </p>
 * <p>
 * Description: Available program codes of the car bonus application advertising subsidy grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 133 $
 * @date 22.3.2019 8:49:05
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationAdvertisingSubsidyGridViewType implements BCiEnumItem, BCiGridViewType {

	DEFAULT("Car bonus application advertising susbsidy default configuration", null, null, false),
	DEFAULT_CUSTOMER("Car bonus application advertising susbsidy default configuration for the customer context", null, null, true);

	private final String text;
	private final BCiGridViewType persistedRootViewType;
	private final BCiGridViewType persistedDeltaViewType;
	private final BCiGridViewType persistedFallbackRootViewType;
	private final boolean customerContext;

	/**
	 * @param aText the view type description
	 * @param aRootViewType when this value is <code>not null</code>, it is expected, that this
	 * 		constant represents a delta configuration. When this value is set to <code>null</code>,
	 * 		it is expected, that this constant represents a persisted root configuration.
	 * @param aFallbackRootViewType set this view type when you want to fall back to an alternative
	 * 		view, when this one is not persisted in a storage. The configuration loader service is
	 * @param aCustomerContext customer context
	 */
	BCnCarBonusApplicationAdvertisingSubsidyGridViewType(
			final String aText,
			final BCiGridViewType aRootViewType,
			final BCiGridViewType aFallbackRootViewType,
			final boolean aCustomerContext) {
		this.text = aText;
		this.persistedRootViewType = aRootViewType == null ? this : aRootViewType;
		this.persistedDeltaViewType = aRootViewType == null ? null : this;
		this.persistedFallbackRootViewType = aFallbackRootViewType;
		customerContext = aCustomerContext;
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

	/**
	 * Gets customerContext
	 *
	 * @return value of customerContext
	 */
	public boolean isCustomerContext() {
		return customerContext;
	}
}
