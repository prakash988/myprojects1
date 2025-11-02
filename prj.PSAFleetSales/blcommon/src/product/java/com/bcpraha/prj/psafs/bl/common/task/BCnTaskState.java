package com.bcpraha.prj.psafs.bl.common.task;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnTaskState}
 * </p>
 * <p>
 * Description: Task state type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:24:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnTaskState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	OPEN("O", "Open", BCrgPSAFSBundle.TASK_ENUM_STATE_OPEN), 
	IN_PROGRESS("P", "In progress",	BCrgPSAFSBundle.TASK_ENUM_STATE_IN_PROGRESS), 
	CANCELED("C", "Canceled", BCrgPSAFSBundle.TASK_ENUM_STATE_CANCELED), 
	DONE("D", "Done", BCrgPSAFSBundle.TASK_ENUM_STATE_DONE);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnTaskState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnTaskState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTaskState.values(), aItemCode);
	}

}
