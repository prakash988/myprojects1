package com.bcpraha.prj.hdsm.bl.common.system.reportschablone;

import com.bcpraha.common.common.enums.BCiPersistentItem;

/**
 * <p>
 * Title: {@link BCnReportSchabloneProgramCode}
 * </p>
 * <p>
 * Description: BCnReportSchabloneProgramCode
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 11:49 AM
 */
public enum BCnReportSchabloneProgramCode implements BCiPersistentItem<String> {

	/* @formatter:off */
	PLANER_JAHRESREPORT("Planer Jahresreport", "PLANER_JAHRESREPORT"),
	RF_UBERSICHT("RF Ubersicht", "RF_UBERSICHT"),
	RF_LIMITSZIELE("RF Limit Ziele", "RF_LIMITSZIELE"),
	RF_ERFASSUNG("RF Erfassung", "RF_ERFASSUNG"),
	KUNDENAUFTRAGSBANK("Kundenauftragsbank","KUNDENAUFTRAGSBANK"),
	KUNDENAUFTRAGSBANK_FAHRZEUG("Kundenauftragsbank fahrzeuge","KUNDENAUFTRAGSBANK_FAHRZEUG"),
	KUNDENAUFTRAGSBANK_FAHRZEUG_BROWSE_EXPORT("Kundenauftragsbank fahrzeuge browse export","KUNDENAUFTRAGSBANK_FAHRZEUG_BROWSE_EXPORT"),
	MEINE_FAHRZEUG_BROWSE_EXPORT("Meine fahrzeuge browse export","MEINE_FAHRZEUG_BROWSE_EXPORT"),
	KULANZQUOTE_BROWSE_EXPORT("Kulanzquote browse export","KULANZQUOTE_BROWSE_EXPORT"),
	BLUELINK_REPORT("Excel export for Bluelink","BLUELINK"),
	BLUELINK_FAHRZEUG_BROWSE_EXPORT("Bluelink Aktivierungsrate fahrzeuge browse export","BLUELINK_FAHRZEUG_BROWSE_EXPORT"),
	PENETRATION_REPORT("Excel export for PENETRATION","PENETRATION"),
	PENETRATION_FAHRZEUG_BROWSE_EXPORT("PenetrationsRatee fahrzeuge browse export","PENETRATION_FAHRZEUG_BROWSE_EXPORT"),
	KULANZ_BEZUG_IMPORT("Kulanz Bezug import","KULANZ_BEZUG_IMPORT");
	/* @formatter:on */


	private final String text;
	private final String itemCode;

	BCnReportSchabloneProgramCode(final String aText, final String aItemCode) {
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
	public static BCnReportSchabloneProgramCode findItem(String aItemCode) {
		for (BCnReportSchabloneProgramCode programCode : values()) {
			if (programCode.itemCode.equals(aItemCode)) {
				return programCode;
			}
		}
		return null;
	}
}
