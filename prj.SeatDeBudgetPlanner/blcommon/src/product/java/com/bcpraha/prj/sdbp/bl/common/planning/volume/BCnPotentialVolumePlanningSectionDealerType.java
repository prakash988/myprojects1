package com.bcpraha.prj.sdbp.bl.common.planning.volume;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPotentialVolumePlanningSectionDealerType}
 * </p>
 * <p>
 * Description: Potential volume planning section dealer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2023 11:36
 */
@PlEnum(generateConstants = true)
public enum BCnPotentialVolumePlanningSectionDealerType implements BCiPersistentItem<String> {

	SELLING_DEALER(
			"S",
			"Selling dealer"),
	SUPPLIER_DEALER(
			"U",
			"Supplier dealer");

	private final String itemCode;
	private final String text;

	BCnPotentialVolumePlanningSectionDealerType(String aItemCode, String aText) {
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
	public static BCnPotentialVolumePlanningSectionDealerType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPotentialVolumePlanningSectionDealerType.values(), aItemCode);
	}
}
