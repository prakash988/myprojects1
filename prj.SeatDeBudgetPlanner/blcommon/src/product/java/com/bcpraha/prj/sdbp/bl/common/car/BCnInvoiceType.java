package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnInvoiceType}
 * </p>
 * <p>
 * Description: The invoice type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 19.10.2021 22:29:06
 */
@PlEnum(generateConstants = true)
public enum BCnInvoiceType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DEBIT("B", "Debit", BCrgSDBPBundle.CAR_ENUM_INVOICETYPE_DEBIT),
	CREDIT("G", "Credit", BCrgSDBPBundle.CAR_ENUM_INVOICETYPE_CREDIT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnInvoiceType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnInvoiceType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnInvoiceType.values(), aItemCode);
	}

}