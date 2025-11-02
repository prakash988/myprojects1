package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnDepartment}
 * </p>
 * <p>
 * Description: Department
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.09.2020 13:04
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnDepartment implements BCiPersistentItem<String> {
	NEW_CARS("N", "New cars"),
	AFTER_SALES("A", "After sales");

	private final String itemCode;
	private final String text;

	BCnDepartment(String aItemCode, String aText) {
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
	public static BCnDepartment findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDepartment.values(), aItemCode);
	}
}
