package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnOpportunityType}
 * </p>
 * <p>
 * Description: Opportunity type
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
public enum BCnOpportunityType implements BCiPersistentItem<String> {

	NEW_PROTOCOL("N", "New protocol"),
	PROTOCOL_EXTENSION("E", "Protocol extension"),
	PROTOCOL_RENEWAL("R", "Protocol renewal"),
	PROTOCOL_CHANGE_REQUEST("C", "Protocol change request");

	private final String itemCode;
	private final String text;

	BCnOpportunityType(String aItemCode, String aText) {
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
	public static BCnOpportunityType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnOpportunityType.values(), aItemCode);
	}

}
