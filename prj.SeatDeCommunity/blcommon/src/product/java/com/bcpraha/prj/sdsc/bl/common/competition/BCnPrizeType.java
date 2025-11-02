package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPrizeType}
 * </p>
 * <p>
 * Description: The prize type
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
 * @date 13.5.2019 9:19:06
 */

@PlEnum(generateConstants = true)
public enum BCnPrizeType implements BCiPersistentItem<String> {

	LOTTERY("L", "Lottery"),
	TROPHY("T", "Trophy"),
	OTHER("O", "Other");

	private final String itemCode;
	private final String text;

	BCnPrizeType(String aItemCode, String aText) {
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
	public static BCnPrizeType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPrizeType.values(), aItemCode);
	}

}
