package com.bcpraha.prj.hdsm.bl.common.planer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnStichtagPeriodeErgebnisQuelle}
 * </p>
 * <p>
 * Description: Information where the Stichtag Periode Ergebnis comes from.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 28.08 22:09:51
 */
public enum BCnStichtagPeriodeErgebnisQuelle implements BCiPersistentItem<String> {

	CALCULATE_BY_SYSTEM("S", "calculated by the system itself"),
	IMPORTED("I", "imported");

	private final String itemCode;
	private final String text;

	BCnStichtagPeriodeErgebnisQuelle(String aItemCode, String aText) {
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnStichtagPeriodeErgebnisQuelle findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnStichtagPeriodeErgebnisQuelle.values(), aItemCode);
	}
}
