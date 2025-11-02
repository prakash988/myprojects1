package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCompetitionGroupType}
 * </p>
 * <p>
 * Description: Types of competitions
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
public enum BCnCompetitionGroupType implements BCiPersistentItem<String> {

	SALESMAN_COMPETITION("S", "Salesman competition"), 
	DEALER_COMPETITION("D", "Dealer competition");

	private final String itemCode;
	private final String text;

	BCnCompetitionGroupType(String aItemCode, String aText) {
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
	public static BCnCompetitionGroupType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCompetitionGroupType.values(), aItemCode);
	}

}
