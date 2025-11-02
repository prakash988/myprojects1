package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSaleBrand}
 * </p>
 * <p>
 * Description: Sales brand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.01.2022 11:06
 */
public enum BCnSaleBrand implements BCiPersistentItem<String> {

	SEAT_AND_CUPRA("G", "Seat and cupra (total for both brands)"),
	SEAT("S", "Seat"),
	CUPRA("C", "Cupra");

	private final String itemCode;
	private final String text;

	BCnSaleBrand(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnSaleBrand findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSaleBrand.values(), aItemCode);
	}

}
