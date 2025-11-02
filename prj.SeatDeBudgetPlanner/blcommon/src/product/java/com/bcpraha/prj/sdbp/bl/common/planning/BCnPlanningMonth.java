package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnPlanningMonth}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.6$
 */
public enum BCnPlanningMonth implements BCiPersistentItem<String> {

	JANUARY("01", "Jan", "Januar", 0, BCnMonth.JANUARY),
	FEBRUARY("02", "Feb", "Februar", 1, BCnMonth.FEBRUARY),
	MARCH("03", "Mar", "März", 2, BCnMonth.MARCH),
	APRIL("04", "Apr", "April", 3, BCnMonth.APRIL),
	MAY("05", "Mai", "Mai", 4, BCnMonth.MAY),
	JUNE("06", "Jun", "Juni", 5, BCnMonth.JUNE),
	JULY("07", "Jul", "Juli", 6, BCnMonth.JULY),
	AUGUST("08", "Aug", "August", 7, BCnMonth.AUGUST),
	SEPTEMBER("09", "Sep", "September", 8, BCnMonth.SEPTEMBER),
	OCTOBER("10", "Okt", "Oktober", 9, BCnMonth.OCTOBER),
	NOVEMBER("11", "Nov", "November", 10, BCnMonth.NOVEMBER),
	DECEMBER("12", "Dez", "Dezember", 11, BCnMonth.DECEMBER);

	private final String itemCode;
	private final String shortName;
	private final String text;
	private final int arrayIndex;
	private final BCnMonth month;

	BCnPlanningMonth(String aItemCode, String aShortName, String aText, int aArrayIndex, BCnMonth aMonth) {
		itemCode = aItemCode;
		shortName = aShortName;
		text = aText;
		arrayIndex = aArrayIndex;
		month = aMonth;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Gets short name of the month
	 *
	 * @return short name of the month
	 */
	public String getShortName() {
		return shortName;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Gets array index of the month
	 *
	 * @return array index of the month
	 */
	public int getArrayIndex() {
		return arrayIndex;
	}

	/**
	 * Gets month number (January - 1, February - 2, ...)
	 *
	 * @return month number
	 */
	public int getMonthNumber() {
		return arrayIndex + 1;
	}

	/**
	 * Gets the month
	 *
	 * @return the month
	 */
	public BCnMonth getMonth() {
		return month;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPlanningMonth findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPlanningMonth.values(), aItemCode);
	}

	/**
	 * Finds item according to the index
	 *
	 * @param aIndex Array index
	 * @return found month
	 */
	public static BCnPlanningMonth findMonth(int aIndex) {
		BCnPlanningMonth[] values = values();
		return values[aIndex];
	}

	/**
	 * Finds a month by its short name
	 *
	 * @param aShortName to find
	 * @return a {@link BCnPlanningMonth}
	 */
	public static BCnPlanningMonth findMonthByShortName(String aShortName) {
		for (BCnPlanningMonth month : BCnPlanningMonth.values()) {
			if (BCsObjectUtils.objectsEqual(aShortName, month.getShortName())) {
				return month;
			}
		}
		throw new IllegalArgumentException("No month exists with short name [" + aShortName + "]");
	}

}
