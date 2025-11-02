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
 * Description: Task state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.02.2024 15:14
 */
@PlEnum(generateConstants = true)
public enum BCnTaskState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CREATED("C", "Created", BCrgPSAFSBundle.SYSTEM_ENUM_TASK_CREATED),
	RUNNING("R", "Running", BCrgPSAFSBundle.SYSTEM_ENUM_TASK_INPROCESS),
	WAITING("W", "Waiting", BCrgPSAFSBundle.SYSTEM_ENUM_TASK_WAITING),
	DONE("D", "Done", BCrgPSAFSBundle.SYSTEM_ENUM_TASK_DONE),
	ERROR("E", "Error", BCrgPSAFSBundle.SYSTEM_ENUM_TASK_ERROR);


	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	/**
	 * Constructs {@link BCnTaskState}
	 *
	 * @param aItemCode internal item code
	 * @param aText text
	 * @param aLocalizationKey localization key
	 */
	BCnTaskState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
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
	public static BCnTaskState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTaskState.values(), aItemCode);
	}
}