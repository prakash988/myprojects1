package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelAttributeState}
 * </p>
 * <p>
 * Description: Car model attribute state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2018 15:51
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelAttributeState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NEVER_OPENED(
			"0",
			"Never opened",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTESTATE_NEVER_OPENED),
	OPEN("1", "open", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTESTATE_OPEN),
	DEPRECATED(
			"2",
			"deprecated",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTESTATE_DEPRECATED),
	CLOSED("3", "closed", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTESTATE_CLOSED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnCarModelAttributeState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		resourceKey = aResourceKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCarModelAttributeState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarModelAttributeState.values(), aItemCode);
	}

}
