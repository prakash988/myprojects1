package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnBonusValueType}
 * </p>
 * <p>
 * Description: Bonus value type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.08.2021 17:04
 */
@PlEnum(generateConstants = true)
public enum BCnBonusValueType implements BCiPersistentItem<String> {

	PERCENTAGE("P", "Percentage"),
	AMOUNT("A", "Amount");

	private final String itemCode;
	private final String text;

	BCnBonusValueType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBonusValueType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusValueType.values(), aItemCode);
	}

}
