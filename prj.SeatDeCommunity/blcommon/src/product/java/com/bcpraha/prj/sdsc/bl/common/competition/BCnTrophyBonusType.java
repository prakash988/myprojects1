package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnTrophyBonusType}</p>
 * <p>Description: Types of trophy bonus</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 26.1.2011 22:15:06
 */
public enum BCnTrophyBonusType implements BCiPersistentItem<String> {

	BONUS_PER_CAR("C", "Bonus per car"),
	BONUS_PER_TROPHY_STEP("S", "Bonus per trophy step");

	private final String itemCode;
	private final String text;

	BCnTrophyBonusType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnTrophyBonusType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophyBonusType.values(), aItemCode);
	}

}
