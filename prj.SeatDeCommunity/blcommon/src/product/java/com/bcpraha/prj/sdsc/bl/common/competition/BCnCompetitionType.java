package com.bcpraha.prj.sdsc.bl.common.competition;

import java.util.ArrayList;
import java.util.List;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCompetitionType}
 * </p>
 * <p>
 * Description: Types of competition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.12.2010 16:35:06
 * @version $Rev: 2672 $
 */

@PlEnum(generateConstants = true)
public enum BCnCompetitionType implements BCiPersistentItem<String> {

	SALESMAN_CLUB("C", "Salesman club", BCnCompetitionGroupType.SALESMAN_COMPETITION),
	SALESMAN_SEASONAL("S", "Salesman seasonal", BCnCompetitionGroupType.SALESMAN_COMPETITION),
	SALESMAN_TIP("T", "Salesman tip game", BCnCompetitionGroupType.SALESMAN_COMPETITION),
	DEALER_AWARD("A", "Dealer award", BCnCompetitionGroupType.DEALER_COMPETITION),
	DEALER_SEASONAL("D", "Dealer seasonal", BCnCompetitionGroupType.DEALER_COMPETITION);

	private final String itemCode;
	private final String text;
	private final BCnCompetitionGroupType competitionGroupType;

	 BCnCompetitionType(String aItemCode, String aText, BCnCompetitionGroupType aCompetitionGroupType) {
		itemCode = aItemCode;
		text = aText;
		competitionGroupType = aCompetitionGroupType;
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
	 * @return the competitionGroupType
	 */
	public BCnCompetitionGroupType getCompetitionGroupType() {
		return competitionGroupType;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnCompetitionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCompetitionType.values(), aItemCode);
	}

	/**
	 * Finds items according to the competition group type
	 * 
	 * @param aCompetitionGroupType Competition group type
	 * @return Array of competition types
	 */
	public static BCnCompetitionType[] findItems(BCnCompetitionGroupType aCompetitionGroupType) {
		BCnCompetitionType[] locItems = values();

		List<BCnCompetitionType> locCompetitionTypeList = new ArrayList<>(locItems.length);
		for (BCnCompetitionType locItem : locItems) {
			if (locItem.getCompetitionGroupType().equals(aCompetitionGroupType)) {
				locCompetitionTypeList.add(locItem);
			}
		}

		return locCompetitionTypeList.toArray(new BCnCompetitionType[0]);
	}
}
