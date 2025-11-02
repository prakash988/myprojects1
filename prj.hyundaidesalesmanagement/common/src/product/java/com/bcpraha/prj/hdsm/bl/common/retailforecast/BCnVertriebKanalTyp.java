package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnVertriebKanalTyp}
 * </p>
 * <p>
 *  Description: Enum for type of the vertrieb kanal. The ItemCode corresponds to
 *  VERTRIEB_KANAL.TYP
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 11:34
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnVertriebKanalTyp implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	/* @formatter:off */
	STANDARD("Standard", "S", BCrgHDSMBundle.RETAILFORECAST_ENUM_VERTRIEBKANALTYP_STANDARD),
	OPTIONAL("Optional", "O", BCrgHDSMBundle.RETAILFORECAST_ENUM_VERTRIEBKANALTYP_OPTIONAL);
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;

	BCnVertriebKanalTyp(final String aText, final String aItemCode, BCiResourceKey aLocalizationKey) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.localizationKey = aLocalizationKey;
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
	public String getName() {
		return name();
	}
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnVertriebKanalTyp findItem(String aItemCode) {
		for (BCnVertriebKanalTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}
