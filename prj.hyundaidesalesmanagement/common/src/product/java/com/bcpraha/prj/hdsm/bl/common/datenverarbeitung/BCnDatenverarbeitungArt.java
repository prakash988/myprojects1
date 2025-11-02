package com.bcpraha.prj.hdsm.bl.common.datenverarbeitung;

import com.bcpraha.common.common.enums.BCiPersistentItem;

/**
 * <p>
 * Title: {@link BCnDatenverarbeitungArt}
 * </p>
 * <p>
 * Description: Enum for classification of the imports, exports or berechnung. The ItemCode corresponds to
 * DATENVERARBEITUNG_TYP.ART.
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
public enum BCnDatenverarbeitungArt implements BCiPersistentItem<String> {

	/* @formatter:off */
  IMPORT("Import", "I"),
  EXPORT("Export", "E"),
	BERECHNUNG("Berechnung", "B");
  /* @formatter:on */

	private final String text;
	private final String itemCode;

	BCnDatenverarbeitungArt(final String aText, final String aItemCode) {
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
	public static BCnDatenverarbeitungArt findItem(String aItemCode) {
		for (BCnDatenverarbeitungArt evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}

}
