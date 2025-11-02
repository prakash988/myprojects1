package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnScoringGroupPromoCodeSelectionType}
 * </p>
 * <p>
 * Description: BCnPromoCodeSelectionType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 11:55
 */
@PlEnum(generateConstants = true)
public enum BCnScoringGroupPromoCodeSelectionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	AUTOMATIC("A", "Automatic selection of all standard Promo Codes",
			BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPPROMOCODESELECTIONTYPE_AUTOMATIC),
	MANUAL("M", "Manual Promo Code selection in Solicitation",
			BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPPROMOCODESELECTIONTYPE_MANUAL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnScoringGroupPromoCodeSelectionType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnScoringGroupPromoCodeSelectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnScoringGroupPromoCodeSelectionType.values(), aItemCode);
	}
}