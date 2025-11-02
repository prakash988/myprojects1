package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPlanningSheetState}
 * </p>
 * <p>
 * Description: Planning sheet state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 4:47 PM
 */
public enum BCnPlanningSheetState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	DRAFT("D", "Draft", BCrgSDBPBundle.PLANNING_ENUM_PLANNINGSHEETSTATE_DRAFT),
	INTERNAL("I", "Internal", BCrgSDBPBundle.PLANNING_ENUM_PLANNINGSHEETSTATE_INTERNAL),
	PUBLISHED(
			"P",
			"Published",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGSHEETSTATE_PUBLISHED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPlanningSheetState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getName() {
		return name();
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPlanningSheetState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPlanningSheetState.values(), aItemCode);
	}
}
