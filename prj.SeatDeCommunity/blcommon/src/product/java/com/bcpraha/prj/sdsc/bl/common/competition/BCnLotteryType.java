package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnLotteryType}
 * </p>
 * <p>
 * Description: Types of lottery
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 10.9.2012 12:10:06
 */

public enum BCnLotteryType implements BCiPersistentItem<String> {

	SLOT_MACHINE("S", "Slot machine"),
	SPINNING_WHEEL("W", "Spinning wheel");

	private final String itemCode;
	private final String text;

	BCnLotteryType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnLotteryType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnLotteryType.values(), aItemCode);
	}

}
