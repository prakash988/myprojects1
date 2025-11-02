package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;

/**
 * <p>Title: {@link BCnCompetitionOverviewType}</p>
 * <p>Description: Types of competition view</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 4.10.2012 21:13:06
 */

@PlEnum(generateConstants = true, generateFields = true)
public enum BCnCompetitionOverviewType implements BCiPersistentItem<String> {

	INTRODUCTION("N", "Intro view", BCnViewType.COMPETITION_INTRODUCTION),
	INFORMATION("I", "Information view", BCnViewType.COMPETITION_INFORMATION),
	RULES("L", "Rules view", BCnViewType.COMPETITION_RULES),
	RANKING_LIST("R", "Ranking list view", BCnViewType.COMPETITION_RANKING_LIST),
	SALE_REGISTRATIONS("S", "Sale registrations view", BCnViewType.SALE_REGISTRATION_LIST),
	TROPHIES("T", "Trophy view", BCnViewType.COMPETITION_SALESMAN_TROPHIES),
	SLOT_MACHINE("M", "Slot machine lottery view", null);

	private final String itemCode;
	private final String text;
	private final BCnViewType viewType;

	BCnCompetitionOverviewType(String aItemCode, String aText, BCnViewType aViewType) {
		itemCode = aItemCode;
		text = aText;
		viewType = aViewType;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * Gets viewType
	 *
	 * @return viewType
	 */
	public BCnViewType getViewType() {
		return viewType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return item by code
	 */
	public static BCnCompetitionOverviewType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCompetitionOverviewType.values(), aItemCode);
	}

}
