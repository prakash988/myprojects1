package com.bcpraha.prj.sdbp.bl.common.resource;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnVirusScanResultType}
 * </p>
 * <p>
 * Description: The virus scan result type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 26.5.2022 17:42:06
 * @version $Rev: 365 $
 */
public enum BCnVirusScanResultType implements BCiPersistentItem<String> {

	UNKNOWN("U", "Unknown"),
	OK("O", "OK"),
	INFECTED("I", "Infected");

	private final String itemCode;
	private final String text;

	BCnVirusScanResultType(String aItemCode, String aText) {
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
	public static BCnVirusScanResultType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnVirusScanResultType.values(), aItemCode);
	}

}
