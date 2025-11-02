package com.bcpraha.prj.hdsm.bl.common.planer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnBestellungWertungTyp}
 * </p>
 * <p>
 * Description: Bestellung Wertung TYP
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/28/2019 4:10 PM
 */
public enum BCnBestellungWertungTyp  implements BCiPersistentItem<String> {

	NONE("-",
			"None"),
	GUELTIG(
			"G",
			"Gueltig"),
	IN_KARENZZEIT(
			"K",
			"In Karenzzeit");


	private final String itemCode;
	private final String text;


	BCnBestellungWertungTyp(String aItemCode, String aText) {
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
	public static BCnBestellungWertungTyp findItem(String aItemCode) {
		return BCsCommonUtils.findItem(values(), aItemCode);
	}
}
