package com.bcpraha.prj.sdbp.bl.common.planning.volume;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;

/**
 * <p>
 * Title: {@link BCnPotentialVolumePlanningSheetState}
 * </p>
 * <p>
 * Description: Potential based volume plan state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.09.2021 14:21
 */
@PlEnum(generateConstants = true)
public enum BCnPotentialVolumePlanningSheetState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	NOT_PUBLISHED(
			"G",
			"Not published",
			BCrgSDBPBundle.PLANNING_VOLUME_POTENTIALVOLUMEPLANNINGSHEETSTATE_NOT_PUBLISHED, BCnPlanningSheetState.DRAFT),
	FROZEN(
			"F",
			"Freezed",
			BCrgSDBPBundle.PLANNING_VOLUME_POTENTIALVOLUMEPLANNINGSHEETSTATE_FROZEN, BCnPlanningSheetState.INTERNAL),
	PUBLISHED(
			"P",
			"Published",
			BCrgSDBPBundle.PLANNING_VOLUME_POTENTIALVOLUMEPLANNINGSHEETSTATE_PUBLISHED1, BCnPlanningSheetState.PUBLISHED),
	PREVIOUSLY_PUBLISHED(
			"R",
			"Previously published",
			BCrgSDBPBundle.PLANNING_VOLUME_POTENTIALVOLUMEPLANNINGSHEETSTATE_PREVIOUSLY_PUBLISHED, BCnPlanningSheetState.PUBLISHED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnPlanningSheetState planningSheetState;

	BCnPotentialVolumePlanningSheetState(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnPlanningSheetState aPlanningSheetState) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		planningSheetState = aPlanningSheetState;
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
	 * @return planning sheet state
	 */
	public BCnPlanningSheetState getPlanningSheetState() {
		return planningSheetState;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPotentialVolumePlanningSheetState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPotentialVolumePlanningSheetState.values(), aItemCode);
	}

}
