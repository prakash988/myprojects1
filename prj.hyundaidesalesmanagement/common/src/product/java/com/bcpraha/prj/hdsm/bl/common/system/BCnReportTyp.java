package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnReportTyp}
 * </p>
 * <p>
 * Description: Report typ
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/24/2019 6:31 AM
 */
@PlEnum(generateConstants = true)
public enum BCnReportTyp implements BCiPersistentItem<String> {

	LW_REPORT(
			"LW",
			"LW-Report"
	),
	VFW_REPORT(
			"VFW",
			"VFW-Report"
	),
	VFW_FILLIALEN_REPORT(
			"VFW_FILLIALEN",
			"VFW-Filialen-Report"
	),
	FBC_VFW_REPORT(
			"FBC-VFW",
			"FBC-VFW-Report"
	),
	VB_REPORT(
			"VB",
			"VB-Report"
	),
	JAHR_REPORT(
			"PLANER_JAHRESREPORT",
			"Planer-Jahresreport"
	),
	KAB_FAHRZEUGE(
			"KAB_FAHRZEUGE",
			"KAB-FAHRZEUGE-Report"
	);

	private final String itemCode;
	private final String text;

	BCnReportTyp(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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

	/**
	 * @return Bezeichnung
	 */
	public String getBezeichnung() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnReportTyp findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnReportTyp.values(), aItemCode);
	}
}
