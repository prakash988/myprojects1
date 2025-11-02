package com.bcpraha.prj.hdsm.bl.common.datenverarbeitung;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnDatenverarbeitungMeldungTyp}
 * </p>
 * <p>
 * Description: A classification of the individual data exchange messages. The ItemCode corresponds
 * to DATENVERARBEITUNG_MELDUNG.TYP
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04.2019 12:34:22
 */
public enum BCnDatenverarbeitungMeldungTyp implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	/* @formatter:off */
	IGNORED(
			"Ignoriert",
			BCrgHDSMBundle.IGNORIERT,
			"I"), 
	ERROR(
			"Error",
			BCrgHDSMBundle.ERROR,
			"E"),
	WARNING(
			"Warning",
			BCrgHDSMBundle.WARNING,
			"W"),
	INFO(
			"Info",
			BCrgHDSMBundle.INFO,
			"F");
	 /* @formatter:on */

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;

	BCnDatenverarbeitungMeldungTyp(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnDatenverarbeitungMeldungTyp findItem(String aItemCode) {
		for (BCnDatenverarbeitungMeldungTyp enumItem : values()) {
			if (enumItem.itemCode.equals(aItemCode)) {
				return enumItem;
			}
		}
		return null;
	}
}
