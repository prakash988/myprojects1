package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionSectionState}
 * </p>
 * <p>
 * Description: Promote action section state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:38
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionSectionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PROCESSING(
			"P",
			"Processing",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSECTIONSTATE_PROCESSING),
	READY_FOR_RELEASE(
			"F",
			"Ready for release",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSECTIONSTATE_READYFORRE),
	RELEASED(
			"R",
			"Released",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSECTIONSTATE_RELEASED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPromoteActionSectionState(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnPromoteActionSectionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionSectionState.values(), aItemCode);
	}
}
