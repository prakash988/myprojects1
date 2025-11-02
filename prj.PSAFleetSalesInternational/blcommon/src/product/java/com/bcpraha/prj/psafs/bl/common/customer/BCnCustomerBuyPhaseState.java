package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCustomerBuyPhaseState}
 * </p>
 * <p>
 * Description: Customer buy phase state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:24:06
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerBuyPhaseState implements BCiPersistentItem<String> {

	/* @formatter:off */
	UNKNOWN("U", "Unknown"),
	FREE("F", "Free"),
	COLD("C", "Cold"),
	WARM("W", "Warm"),
	HOT("H", "Hot");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnCustomerBuyPhaseState(String aItemCode, String aText) {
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
	public static BCnCustomerBuyPhaseState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerBuyPhaseState.values(), aItemCode);
	}

}
