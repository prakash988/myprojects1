package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassModificationCarModelReferenceType}
 * </p>
 * <p>
 * Description: The protocol mass modification car model reference type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.09.2024 20:47
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassModificationCarModelReferenceType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	OVERLAPPED_CAR_MODEL(
			"O",
			"Overlapped car mode",
			BCsResourceManagementUtils.createDummyResourceKey("$$enum.protocol.protocolmassmodificationdcarmodelreferencetype.overlapped||uc|Overlapped car model##")),
	NOT_OVERLAPPED_CAR_MODEL(
			"N",
			"Not overlapped car mode",
			BCsResourceManagementUtils.createDummyResourceKey("$$enum.protocol.protocolmassmodificationdcarmodelreferencetype.notoverlapped||uc|Not overlapped car model##"));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassModificationCarModelReferenceType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolMassModificationCarModelReferenceType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassModificationCarModelReferenceType.values(), aItemCode);
	}

}