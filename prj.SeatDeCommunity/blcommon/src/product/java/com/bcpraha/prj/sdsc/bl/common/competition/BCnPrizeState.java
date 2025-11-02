package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPrizeState}
 * </p>
 * <p>
 * Description: The prize state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 15.5.2019 22:41:06
 */

@PlEnum(generateConstants = true)
public enum BCnPrizeState implements BCiPersistentItem<String> {

	FREE("F", "Free"),
	NEW("N", "New"),
	ACCEPTED("A", "Accepted"),
	REFUSED("R", "Refused");

	private final String itemCode;
	private final String text;

	BCnPrizeState(String aItemCode, String aText) {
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
	public static BCnPrizeState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPrizeState.values(), aItemCode);
	}

}
