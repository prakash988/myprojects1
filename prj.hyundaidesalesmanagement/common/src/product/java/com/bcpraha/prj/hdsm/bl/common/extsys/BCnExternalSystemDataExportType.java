package com.bcpraha.prj.hdsm.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalSystemDataExportType}
 * </p>
 * <p>
 * Description: External system data export type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.3.2014 16:06:06
 * @version $Rev: 365 $
 */

@PlEnum(generateConstants = true)
public enum BCnExternalSystemDataExportType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	;

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnExternalSystemDataExportType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnExternalSystemDataExportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalSystemDataExportType.values(), aItemCode);
	}

}
