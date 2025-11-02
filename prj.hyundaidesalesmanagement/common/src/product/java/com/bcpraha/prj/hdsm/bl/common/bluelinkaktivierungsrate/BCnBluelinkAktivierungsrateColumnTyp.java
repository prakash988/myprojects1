package com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnBluelinkAktivierungsrateColumnTyp}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */

@PlEnum(generateConstants = true)
public enum BCnBluelinkAktivierungsrateColumnTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	STUFE1_ZULASSUNG("Stufe 1 Zulassung", "NIP", 10),
	STUFE1_AKTIVIERUNG("Stufe 1 Aktivierung", "NIP", 20),
	STUFE1_NICHT_AKTIVIERUNG("Stufe 1 Nicht aktiviert", "NIP", 30),
	STUFE2_ZULASSUNG("Stufe 2 Zulassung", "NIP", 40),
	STUFE2_AKTIVIERUNG("Stufe 2 Aktivierung", "NIP", 50),
	STUFE2_NICHT_AKTIVIERUNG("Stufe 2 Nicht aktiviert", "NIP", 60),

	IST_HDLZUL_KFZ_NICHTAKTIV ("Noch nicht im Fahrzeug aktiviert", "NIP", 60),
	IST_KUNZUL_APP_NICHTAKTIV ("Noch nirgends aktiviert", "NIP", 60),
	IST_KUNZUL_KFZ_NICHTAKTIV ("Noch nicht in der app aktiviert", "NIP", 60);
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnBluelinkAktivierungsrateColumnTyp(final String aText, final String aItemCode, final int aSortIndex) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.sortIndex = aSortIndex;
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
	public int getSortIndex() {
		return sortIndex;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnBluelinkAktivierungsrateColumnTyp findItem(String aItemCode) {
		for (BCnBluelinkAktivierungsrateColumnTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}