package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnAusnahmegenehmigungType}
 * </p>
 * <p>
 * Description: Enum defines types for Ausnahmegenehmigung.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 01.03 11:06:16
 */
@PlEnum(generateConstants = true)
public enum BCnAusnahmegenehmigungType implements BCiPersistentItem<String> {

	STICHTAGMESSUNG("STICHTAGMESSUNG", "Stichtagmessung"),
	MODELLSET("MODELLSET", "Modelset");

	private final String itemCode;
	private final String text;


	BCnAusnahmegenehmigungType(String aItemCode, String aText) {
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
	public static BCnAusnahmegenehmigungType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnAusnahmegenehmigungType.values(), aItemCode);
	}

}
