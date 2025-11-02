package com.bcpraha.prj.psafs.bl.common.finance;

import java.util.Arrays;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalEmailNotificationBuybackType}
 * </p>
 * <p>
 * Description: Finance approval email notification buyback type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.08.2022 23:07
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalEmailNotificationBuybackType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ALL("A", "All", BCrgPSAFSBundle.COMMON_ITEM_ALL, null),
	YES("Y", "Yes", BCrBCBundle.COMMON_COMMON_YES_TEXT, true),
	NO("N", "No", BCrBCBundle.COMMON_COMMON_NO_TEXT, false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final Boolean isBuyback;

	BCnFinancialApprovalEmailNotificationBuybackType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			Boolean aIsBuyback) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isBuyback = aIsBuyback;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return is buyback
	 */
	public Boolean getIsBuyback() {
		return isBuyback;
	}

	/**
	 * Finds item according to the "buyback" value
	 *
	 * @param aIsBuyback the buyback value
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationBuybackType findItem(Boolean aIsBuyback) {
		return Arrays.stream(BCnFinancialApprovalEmailNotificationBuybackType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(aIsBuyback, e.getIsBuyback()))
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("The buyback type can't be find!"));
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationBuybackType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalEmailNotificationBuybackType.values(), aItemCode);
	}
}