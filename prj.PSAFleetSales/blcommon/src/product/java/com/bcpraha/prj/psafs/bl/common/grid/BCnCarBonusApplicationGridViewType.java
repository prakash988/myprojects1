package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationGridViewType}
 * </p>
 * <p>
 * Description: Available program codes of the car bonus application grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 133 $
 * @date 17.3.2014 10:03:05
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationGridViewType implements BCiEnumItem, BCiGridViewType {

	// default configuration is persistent in a storage
	DEFAULT("Car bonus application default configuration", null, null, true),
	PAID("Already paid car bonus applications", null, null, true),

	PREVIOUS_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE("Previous year applications based on the sales contract date", null, null,
			false),
	PREVIOUS_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE("Previous year applications based on the first registration date", null, null,
			false),
	CURRENT_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE("Current year applications based on the sales contract date", null, null,
			false),
	CURRENT_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE("Current year applications based on the first registration date", null, null,
			false),
	CURRENT_QUARTER_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE("Current quarter applications based on the sales contract date", null, null,
			false),
	CURRENT_QUARTER_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE(
			"Current quarter applications based on the first registration date",
			null,
			null,
			false),

	INCOMPLETE(
			"Incomplete car bonus applications",
			null,
			null,
			false),
	FAULTY(
			"Faulty car bonus applications",
			null,
			null,
			false),
	SALES_CONTRACT_DATE_FAULT(
			"Car bonus applications with the sales contract date fault",
			null,
			null,
			false),
	LCDV_CODE_FAULT(
			"Car bonus applications with the lcdv code fault",
			null,
			null,
			false),
	CUSTOMER_CONTRACT_USAGE_TYPE_FAULT(
			"Car bonus applications with the customer contract usage type fault",
			null,
			null,
			false),
	BANK_PRODUCT_FAULT(
			"Car bonus applications with the bank product fault",
			null,
			null,
			false);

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
	BCnCarBonusApplicationGridViewType(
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
