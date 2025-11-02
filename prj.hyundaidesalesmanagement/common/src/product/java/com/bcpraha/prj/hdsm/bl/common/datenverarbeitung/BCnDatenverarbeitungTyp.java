package com.bcpraha.prj.hdsm.bl.common.datenverarbeitung;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnDatenverarbeitungTyp}
 * </p>
 * <p>
 * Description: A classification of the individual imports, exports, berechnungen. The ItemCode corresponds to
 * DATENVERARBEITUNG_TYP.PROGRAM_CODE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04.2019 12:34:22
 */
public enum BCnDatenverarbeitungTyp implements BCiPersistentItem<String> {

	/* @formatter:off */
	IMPORT_DWH_DATEN(
			"Import der DWH Daten",
			"IMPORT_DWH_DATEN"),
	BERECHNUNG_LW_PLANER_AKTUELLES_ERGEBNIS(
		"Calculate actual LW planer results",
		"LW_AKTUELLES_ERGEBNIS"),
	BERECHNUNG_VFW_PLANER_AKTUELLES_ERGEBNIS(
			"Calculate actual VFW planer results",
			"VFW_AKTUELLES_ERGEBNIS"),
	BERECHNUNG_LW_PLANER_STICHTAG_PERIODE_ERGEBNIS(
			"Calculate LW planer Stichtag Ergebnis",
			"LW_STICHTAG_PERIODE_ERGEBNIS"),
	BERECHNUNG_VFW_PLANER_STICHTAG_PERIODE_ERGEBNIS(
			"Calculate VFW planer Stichtag Ergebnis",
			"VFW_STICHTAG_PERIODE_ERGEBNIS"),
	EXPORT_KUNDANAUFTRAGSBANK_FAHRZEUG(
			"Export Kundenauftragsbank fahrzeuge",
			"KUNDANAUFTRAGSBANK_FAHRZEUG");
	 /* @formatter:on */

	private final String text;
	private final String itemCode;

	BCnDatenverarbeitungTyp(final String aText, final String aItemCode) {
		this.text = aText;
		this.itemCode = aItemCode;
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

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnDatenverarbeitungTyp findItem(String aItemCode) {
		for (BCnDatenverarbeitungTyp enumItem : values()) {
			if (enumItem.itemCode.equals(aItemCode)) {
				return enumItem;
			}
		}
		return null;
	}
}
