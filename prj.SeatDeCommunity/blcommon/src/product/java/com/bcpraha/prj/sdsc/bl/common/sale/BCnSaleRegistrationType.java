package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSaleRegistrationType}
 * </p>
 * <p>
 * Description: Sale registration type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/21/2018 11:01 AM
 */
@PlEnum(generateConstants = true)
public enum BCnSaleRegistrationType implements BCiPersistentItem<String> {

	NADIN_SALESMAN_CAR("S", "Nadin salesman cars"),
	NADIN_DEALER_CAR("D", "Nadin dealer cars"),
	MANUAL("M", "Manual entry");

	private final String itemCode;
	private final String text;

	BCnSaleRegistrationType(String aItemCode, String aText) {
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
	 * @return Registration type by code
	 */
	public static BCnSaleRegistrationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSaleRegistrationType.values(), aItemCode);
	}
}
