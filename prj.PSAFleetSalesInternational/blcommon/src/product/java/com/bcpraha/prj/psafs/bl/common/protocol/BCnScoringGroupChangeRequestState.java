package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnScoringGroupChangeRequestState}
 * </p>
 * <p>
 * Description: Scoring group change request state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 9:33
 */
public enum BCnScoringGroupChangeRequestState implements BCiPersistentItem<String> {

	IN_PROCESS("P", "In process"),
	EXECUTED("E", "Executed"),
	CANCELED("C", "Canceled");

	private final String itemCode;
	private final String text;

	BCnScoringGroupChangeRequestState(String aItemCode, String aText) {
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
	public static BCnScoringGroupChangeRequestState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnScoringGroupChangeRequestState.values(), aItemCode);
	}
}
