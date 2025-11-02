package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelType}
 * </p>
 * <p>
 * Description: Car model type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 26.6.2018 26:06:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	MANUAL("M", "Manual", BCrgPSAFSBundle.CAR_ENUM_CARMODELTYPE_MANUAL),
	IMPORT("I", "Import", BCrgPSAFSBundle.CAR_ENUM_CARMODELTYPE_IMPORT),
	BASIC("B", "Basic", BCrgPSAFSBundle.CAR_ENUM_CARMODELTYPE_BASIC),
	CUSTOM("C", "Custom", BCrgPSAFSBundle.CAR_ENUM_CARMODELTYPE_CUSTOM);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarModelType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCarModelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarModelType.values(), aItemCode);
	}

}
