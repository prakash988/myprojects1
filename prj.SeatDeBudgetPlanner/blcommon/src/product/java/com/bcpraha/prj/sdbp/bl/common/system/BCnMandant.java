package com.bcpraha.prj.sdbp.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnMandant}
 * </p>
 * <p>
 * Description: Mandant type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 365 $
 * @date 3.2.2013 16:06:06
 */

@PlEnum(generateConstants = true, generateFields = true)
public enum BCnMandant implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SEAT("S", "SEAT", BCrgSDBPBundle.SYSTEM_ENUM_MANDANT_SEAT),
	AUDI("A", "AUDI", BCrgSDBPBundle.SYSTEM_ENUM_MANDANT_AUDI),
	VW_PKW("V", "VW PKW", BCrgSDBPBundle.SYSTEM_ENUM_MANDANT_VW_PKW),
	VW_NFZ("N", "VW NFZ", BCrgSDBPBundle.SYSTEM_ENUM_MANDANT_VW_NFZ);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnMandant(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnMandant findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMandant.values(), aItemCode);
	}

	/**
	 * @see com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem#getLocalizationKey()
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}