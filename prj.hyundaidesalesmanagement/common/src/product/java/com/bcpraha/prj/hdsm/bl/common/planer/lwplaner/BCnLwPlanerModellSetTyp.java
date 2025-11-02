package com.bcpraha.prj.hdsm.bl.common.planer.lwplaner;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnLwPlanerModellSetTyp}
 * </p>
 * <p>
 * Description: Enum which define LW planer modell set typ
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/28/2019 2:40 PM
 */
@PlEnum(generateConstants = true)
public enum BCnLwPlanerModellSetTyp implements BCiEnumItem {

	GESAMT("G"), // There is a spacial functionality connected with the ModellSet "Gesamt inkl. frei wählbar"
	MODELL_SET("S");

	private final String itemCode;

	/**
	 * Constructor
	 * @param aItemCode item code
	 */
	BCnLwPlanerModellSetTyp(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getText() {
		return itemCode;
	}

	@Override
	public String getName() {
		return itemCode;
	}

	/**
	 * @return item code
	 */
	public String getItemCode() {
		return itemCode;
	}

}
