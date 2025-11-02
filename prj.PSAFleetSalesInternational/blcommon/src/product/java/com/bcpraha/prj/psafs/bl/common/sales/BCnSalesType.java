package com.bcpraha.prj.psafs.bl.common.sales;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnSalesType}
 * </p>
 * <p>
 * Description: Sales type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/7/2021 1:23 PM
 */
@PlEnum(generateConstants = true)
public enum BCnSalesType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DIRECT("Direct", "Direct", BCrgPSAFSBundle.SALES_ENUM_SALESTYPE_DIRECT),
	INDIRECT("Indirect", "Indirect", BCrgPSAFSBundle.SALES_ENUM_SALESTYPE_INDIRECT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnSalesType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesType.values(), aItemCode);
	}
}
