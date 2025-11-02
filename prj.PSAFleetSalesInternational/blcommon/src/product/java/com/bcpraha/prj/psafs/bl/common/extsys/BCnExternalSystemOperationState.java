package com.bcpraha.prj.psafs.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalSystemOperationState}
 * </p>
 * <p>
 * Description: External system log state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2022 9:42
 */
public enum BCnExternalSystemOperationState implements BCiPersistentItem<String> {

	PROCESS_RUNNING("PR"),
	PROCESS_FINISHED("PF"),

	AFTER_PROCESS_READY_TO_START("AS"),
	AFTER_PROCESS_RUNNING("AR"),
	AFTER_PROCESS_FINISHED("AF");

	private final String itemCode;

	BCnExternalSystemOperationState(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return name();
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
	public static BCnExternalSystemOperationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalSystemOperationState.values(), aItemCode);
	}

}
