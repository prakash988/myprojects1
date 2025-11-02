package com.bcpraha.prj.hdsm.bl.common.anfrage;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageBezugType}
 * </p>
 * <p>
 * Description: BCnAnfrageBezugType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 21-09-2023 12:48
 */
 @PlEnum(generateConstants = true)
public enum BCnAnfrageBezugType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	/* @formatter:off */
	PRAEMIENANTRAG("Prämienantrag", BCsResourceManagementUtils.createDummyResourceKey("$$PRAMIENANTRAG##"), "PRAEMIENANTRAG"),
	VFW("VFW", BCsResourceManagementUtils.createDummyResourceKey("$$VFW##"), "VFW"),
	LW("LW", BCsResourceManagementUtils.createDummyResourceKey("$$LW##"),"LW");
			/* @formatter:on */

	private final String text;
	private final BCiResourceKey localizationKey;
	private final String itemCode;

	/**
	 * @param aText text
	 * @param aLocalizationKey localization key
	 * @param aItemCode item code (for database mapping)
	 */
	BCnAnfrageBezugType(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
		this.text = aText;
		this.localizationKey = aLocalizationKey;
		this.itemCode = aItemCode;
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
		return localizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnAnfrageBezugType findItem(String aItemCode) {
		for (BCnAnfrageBezugType programCode : values()) {
			if (programCode.itemCode.equals(aItemCode)) {
				return programCode;
			}
		}
		return null;
	}

}
