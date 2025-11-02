package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnOpportunityState}
 * </p>
 * <p>
 * Description: External opportunity state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2022 15:18
 */
@PlEnum(generateConstants = true)
public enum BCnOpportunityState implements BCiPersistentItem<String> {

	INIT("I", "Init"),
	OPEN("O", "Open"),
	CLOSED("C", "Closed");

	private final String itemCode;
	private final String text;

	BCnOpportunityState(String aItemCode, String aText) {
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
	public static BCnOpportunityState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnOpportunityState.values(), aItemCode);
	}

}
