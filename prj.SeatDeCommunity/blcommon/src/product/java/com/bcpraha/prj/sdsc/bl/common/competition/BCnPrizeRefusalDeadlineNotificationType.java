package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPrizeRefusalDeadlineNotificationType}
 * </p>
 * <p>
 * Description: Prize refusal deadline notification type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 12:55
 */
public enum BCnPrizeRefusalDeadlineNotificationType implements BCiPersistentItem<String> {

	FIRST_REMINDER("R", "First Reminder", 7),
	SECOND_REMINDER("E", "Second Reminder", 3),
	THIRD_REMINDER("M", "Third Reminder", 1);

	private final String itemCode;
	private final String text;
	private final int remainingDaysCount;

	BCnPrizeRefusalDeadlineNotificationType(String aItemCode, String aText, int aRemainingDaysCount) {
		itemCode = aItemCode;
		text = aText;
		remainingDaysCount = aRemainingDaysCount;
	}

	/**
	 * @return the remainingDaysCount
	 */
	public int getRemainingDaysCount() {
		return remainingDaysCount;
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
	public static BCnPrizeRefusalDeadlineNotificationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPrizeRefusalDeadlineNotificationType.values(), aItemCode);
	}
}
