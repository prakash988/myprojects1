package com.bcpraha.prj.sdbp.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnValueChangeType}
 * </p>
 * <p>
 * Description: The value change type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 10. 2014 20:05:10
 */
@PlEnum(generateConstants = true)
public enum BCnValueChangeType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	MANUALLY("M", "Manually", BCrgSDBPBundle.COMMON_ENUM_VALUECHANGETYPE_MANUAL),
	IMPORTED("I", "Imported", BCrgSDBPBundle.COMMON_ENUM_VALUECHANGETYPE_IMPORTED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	/**
	 * Constructs {@link BCnValueChangeType}
	 *
	 * @param aItemCode Code of the enum item
	 * @param aText Name of the enum item
	 */
	BCnValueChangeType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnValueChangeType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnValueChangeType.values(), aItemCode);
	}

}
