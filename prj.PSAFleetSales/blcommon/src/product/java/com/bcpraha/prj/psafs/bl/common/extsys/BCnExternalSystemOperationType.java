package com.bcpraha.prj.psafs.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnExternalSystemOperationType}
 * </p>
 * <p>
 * Description: External system operation type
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

@PlEnum(generateConstants = true, generateFields = true)
public enum BCnExternalSystemOperationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	DATA_IMPORT("I", "Data import", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMOPERATIONTYPE_DATAIMPORT),
	DATA_EXPORT("E", "Data export", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMOPERATIONTYPE_DATAEXPORT);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnExternalSystemOperationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnExternalSystemOperationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalSystemOperationType.values(), aItemCode);
	}

}
