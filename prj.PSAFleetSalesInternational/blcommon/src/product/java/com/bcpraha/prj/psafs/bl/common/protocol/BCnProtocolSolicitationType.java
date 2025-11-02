package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnProtocolSolicitationType}
 * </p>
 * <p>
 * Description: Protocol solicitation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 9:25
 */
public enum BCnProtocolSolicitationType implements BCiPersistentItem<String> {
	PROTOCOL_TYPE_BASED("P", "Protocol based"),
	SCORING_GROUP_BASED("S", "Scoring group based");

	private final String itemCode;
	private final String text;

	BCnProtocolSolicitationType(String aItemCode, String aText) {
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
	public static BCnProtocolSolicitationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolSolicitationType.values(), aItemCode);
	}
}
