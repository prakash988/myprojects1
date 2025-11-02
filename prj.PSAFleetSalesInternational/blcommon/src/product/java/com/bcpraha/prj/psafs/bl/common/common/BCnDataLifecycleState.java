package com.bcpraha.prj.psafs.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDataLifecycleState}
 * </p>
 * <p>
 * Description: The data lifecycle state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 246 $
 * @date 30.8.2020 19:50:06
 */
@PlEnum(generateConstants = true)
public enum BCnDataLifecycleState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CREATED("C", "Created", BCrgPSAFSBundle.COMMON_ENUM_DATALIFECYCLESTATE_CREATED),
	ACTIVE("A", "Active", BCrgPSAFSBundle.COMMON_ENUM_DATALIFECYCLESTATE_ACTIVE),
	INACTIVE("I", "Inactive", BCrgPSAFSBundle.COMMON_ENUM_DATALIFECYCLESTATE_INACTIVE),
	DELETED("D", "Deleted", BCrgPSAFSBundle.COMMON_ENUM_DATALIFECYCLESTATE_DELETED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnDataLifecycleState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnDataLifecycleState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDataLifecycleState.values(), aItemCode);
	}

}
