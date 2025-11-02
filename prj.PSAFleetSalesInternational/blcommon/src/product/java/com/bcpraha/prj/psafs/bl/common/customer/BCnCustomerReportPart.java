package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerReportPart}
 * </p>
 * <p>
 * Description: Customer report part
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.05.2021 16:09
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerReportPart implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER_BASE(
			"C",
			"Customer base",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_CUSTOMERBASE,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_CUSTOMERBASESHORTCUT,
			true),
/*	CONTRACT(
			"X",
			"Contract",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_CONTRACT,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_CONTRACTSHORTCUT,
			true),*/
	PROTOCOL(
			"P",
			"Protocol",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_PROTOCOL,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_PROTOCOLSHORTCUT,
			false),
	BONUS(
			"B",
			"Bonus",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_PROTOCOL1,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_PROTOCOLSHORTCUT1,
			false),
	CUSTOMER_SUBSIDIARY(
			"S",
			"Customer subsidiary",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_SUBSIDIARY,
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTPART_SUBSIDIARYSHORTCUT,
			false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCiResourceKey shortcutLocalizationKey;
	private final boolean isDefault;

	BCnCustomerReportPart(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCiResourceKey aShortcutLocalizationKey,
			boolean aIsDefault) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		shortcutLocalizationKey = aShortcutLocalizationKey;
		isDefault = aIsDefault;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the shortcutLocalizationKey
	 */
	public BCiResourceKey getShortcutLocalizationKey() {
		return shortcutLocalizationKey;
	}

	/**
	 * @return is default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerReportPart findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerReportPart.values(), aItemCode);
	}

}