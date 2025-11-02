package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolCarModelSetType}
 * </p>
 * <p>
 * Description: Protocol car model set type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 2.9.2020 10:45
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolCarModelSetType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	STANDARD(
			"S",
			"Standard",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLCARMODELSETTYPE_STANDARD,
			BCnCarModelType.MANUAL),
	CUSTOM(
			"C",
			"Custom",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLCARMODELSETTYPE_CUSTOM,
			BCnCarModelType.IMPORT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCarModelType carModelSetType;

	BCnProtocolCarModelSetType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, BCnCarModelType aCarModelSetType) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		carModelSetType = aCarModelSetType;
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
	 * @return the carModelSetType
	 */
	public BCnCarModelType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolCarModelSetType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolCarModelSetType.values(), aItemCode);
	}
}
