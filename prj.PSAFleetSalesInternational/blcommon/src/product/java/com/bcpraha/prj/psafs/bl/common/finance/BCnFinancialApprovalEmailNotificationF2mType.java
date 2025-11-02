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
 * Title: {@link BCnFinancialApprovalEmailNotificationF2mType}
 * </p>
 * <p>
 * Description: Finance approval email notification f2m type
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
public enum BCnFinancialApprovalEmailNotificationF2mType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ALL("A", "All", BCrgPSAFSBundle.COMMON_ITEM_ALL, null),
	YES("Y", "Yes", BCrBCBundle.COMMON_COMMON_YES_TEXT, true),
	NO("N", "No", BCrBCBundle.COMMON_COMMON_NO_TEXT, false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final Boolean isF2m;

	BCnFinancialApprovalEmailNotificationF2mType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			Boolean aIsF2m) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isF2m = aIsF2m;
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
	 * @return is F2m
	 */
	public Boolean getIsF2m() {
		return isF2m;
	}

	/**
	 * Finds item according to the "f2m" value
	 *
	 * @param aIsF2m the f2m value
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationF2mType findItem(Boolean aIsF2m) {
		return Arrays.stream(BCnFinancialApprovalEmailNotificationF2mType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(aIsF2m, e.getIsF2m()))
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("The f2m type can't be find!"));
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationF2mType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalEmailNotificationF2mType.values(), aItemCode);
	}
}