package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnTrophyComparisonType}</p>
 * <p>Description: Trophy comparison type</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 20.2.2013 17:31:06
 */
public enum BCnTrophyComparisonType implements BCiPersistentItem<String> {

	SALE_INCREASE("S", "Increase of sale");

	private final String itemCode;
	private final String text;

	BCnTrophyComparisonType(String aItemCode, String aText) {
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
	public static BCnTrophyComparisonType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophyComparisonType.values(), aItemCode);
	}

}
