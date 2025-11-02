package com.bcpraha.prj.psafs.bl.common.task;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnTaskType}
 * </p>
 * <p>
 * Description: Task typeF
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 14:33
 */
public enum BCnTaskType implements BCiPersistentItem<String> {

	PROTOCOL_MASS_CREATION_DATA_CONSISTENCY_STATE_CALCULATION("PMCDCC", "Protocol mass creation data consistency calculation"),
	PROTOCOL_MASS_CREATION_EXECUTION("PMCE", "Protocol mass creation execution"),
	PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION("PMMDCC", "Protocol mass modification data consistency calculation"),
	PROTOCOL_MASS_MODIFICATION_EXECUTION("PMME", "Protocol mass modification execution"),
	DUMMY("DUMMY", "Dummy task");
	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnTaskType}
	 *
	 * @param aItemCode item code
	 * @param aText text
	 */
	BCnTaskType(String aItemCode, String aText) {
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
	public static BCnTaskType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTaskType.values(), aItemCode);
	}

}
