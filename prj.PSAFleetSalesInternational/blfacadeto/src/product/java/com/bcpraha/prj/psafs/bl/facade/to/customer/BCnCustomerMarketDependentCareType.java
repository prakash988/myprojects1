package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.stream.Stream;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerMarketDependentCareType}
 * </p>
 * <p>
 * Description:Customer Market care type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2020 9:24
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnCustomerMarketDependentCareType implements BCiLocalizedEnumItem {

	INTERNATIONAL_KAM(
			"IKAM",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERMARKETCARETYPE_DEALER,
			BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			true),
	NATIONAL_KAM(
			"NKAM",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERMARKETCARETYPE_DEALER2,
			BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			false),
	DEALER(
			"Dealer",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERMARKETCARETYPE_DEALER1,
			BCnCustomerCareType.DEALER,
			false);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCustomerCareType customerCareType;
	private final boolean isInternationalMarket;

	BCnCustomerMarketDependentCareType(
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnCustomerCareType aCustomerCareType, boolean aIsInternationalMarket) {
		text = aText;
		localizationKey = aLocalizationKey;
		customerCareType = aCustomerCareType;
		isInternationalMarket = aIsInternationalMarket;
	}

	/**
	 * @return the text
	 */
	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return the localizationKey
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @return the internationalMarket
	 */
	public boolean isInternationalMarket() {
		return isInternationalMarket;
	}

	/**
	 * Resolves customer market dependent care type based care type/market
	 *
	 * @param aCustomerCareType customer care type
	 * @param aIsInternationalMarket is international market
	 * @return customer market dependent care type
	 */
	public static BCnCustomerMarketDependentCareType resolveCustomerMarketDependentCareType(
			BCnCustomerCareType aCustomerCareType,
			boolean aIsInternationalMarket) {

		BCnCustomerMarketDependentCareType customerMarketDependentCareType = Stream.of(BCnCustomerMarketDependentCareType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCustomerCareType(), aCustomerCareType)
						&& e.isInternationalMarket == aIsInternationalMarket)
				.reduce((a, b) -> {
					throw new IllegalStateException("Wrong configuration! There is multiple care types for given input!: " + a + ", " + b);
				})
				.orElseThrow(() -> new IllegalStateException(
						"Unsupported care type/market combination [" + aCustomerCareType + "/" + aIsInternationalMarket + "]"));

		return customerMarketDependentCareType;

	}
}
