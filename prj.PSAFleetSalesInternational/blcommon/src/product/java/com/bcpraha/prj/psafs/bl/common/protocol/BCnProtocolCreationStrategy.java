package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolCreationStrategy}
 * </p>
 * <p>
 * Description: Protocol creation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 2.9.2020 11:30
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolCreationStrategy implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	GENERATE_ALL_CAR_MODELS(
			"A",
			"Generate all car models",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLCREATIONSTRATEGY_ALL
	),
	CAR_MODELS_ON_REQUEST(
			"R",
			"Car models on request",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLCARMODELSETTYPE_REQUESTED
	);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolCreationStrategy(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolCreationStrategy findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolCreationStrategy.values(), aItemCode);
	}
}
