package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnProfitabilityStudyType}
 * </p>
 * <p>
 * Description: Profitability study type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2022 17:23
 */
public enum BCnProfitabilityStudyType implements BCiPersistentItem<String> {

	HISTORICAL("H", "Historical"),
	AUTOMATIC("A", "Automatic"),
	MANUAL("M", "Manual");

	private final String itemCode;
	private final String text;

	BCnProfitabilityStudyType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	public static BCnProfitabilityStudyType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProfitabilityStudyType.values(), aItemCode);
	}
}
