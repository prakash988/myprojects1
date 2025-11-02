package com.bcpraha.prj.sdsc.bl.common.participation;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;

/**
 * <p>
 * Title: {@link BCnAgreementType}
 * </p>
 * <p>
 * Description: Agreement type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.06.2024 17:25
 */
public enum BCnAgreementType implements BCiPersistentItem<String> {

	USER("U", "User agreement"),
	DEALER("D", "Dealer agreement");

	private final String itemCode;
	private final String text;

	BCnAgreementType(String aItemCode, String aText) {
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
	public static BCnAgreementType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnAgreementType.values(), aItemCode);
	}
}