package com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnKundenauftragsbankColumnTyp}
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
 * @author vaclav.pustejovsky
 * @date 25.11.2022 13:25
 */

@PlEnum(generateConstants = true)
public enum BCnKundenauftragsbankColumnTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	NW_IN_PRODUKTION("NW in Produktion", "NIP", 10),
	NW_IM_TRANSIT("NW IM TRANSIT", "NIT", 20),
	NW_IM_HMD_LAGER("NW IM HMD LAGER", "NIHL", 30),
	NW_IM_HAENDLERBESTAND_FAKTURIERT("NW_IM_HAENDLERBESTAND_FAKTURIERT", "NIHF", 40),
	VFW_IM_HAENDLERBESTAND("VFW IM HAENDLERBESTAND", "VIH", 50),
	KUNDENAUFTRAGSBESTAND("VFW IM HAENDLERBESTAND", "K", 60),
	KUNDENAUFTRAGSBANK_TOTAL("KUNDENAUFTRAGSBANK_TOTAL", "KT", 70),
	NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT("NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT", "NIHB", 80),;
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnKundenauftragsbankColumnTyp(final String aText, final String aItemCode, final int aSortIndex) {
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
	public static BCnKundenauftragsbankColumnTyp findItem(String aItemCode) {
		for (BCnKundenauftragsbankColumnTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}