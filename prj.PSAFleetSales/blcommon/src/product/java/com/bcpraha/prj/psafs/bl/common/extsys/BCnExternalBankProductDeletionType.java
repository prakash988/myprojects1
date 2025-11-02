package com.bcpraha.prj.psafs.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalBankProductDeletionType}
 * </p>
 * <p>
 * Description: External bank product deletion type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 30.1.2020 14:40:06
 * @version $Rev: 365 $
 */

public enum BCnExternalBankProductDeletionType implements BCiPersistentItem<String> {

	CANCELLATION("S", "Cancellation"),
	CALCULATED("C", "Calculated");

	private final String itemCode;
	private final String text;

	BCnExternalBankProductDeletionType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getName() {
		return name();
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
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnExternalBankProductDeletionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalBankProductDeletionType.values(), aItemCode);
	}

}
