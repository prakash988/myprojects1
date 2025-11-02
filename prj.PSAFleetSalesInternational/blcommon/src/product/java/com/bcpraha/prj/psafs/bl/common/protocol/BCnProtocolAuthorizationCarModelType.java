package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationCarModelType}
 * </p>
 * <p>
 * Description: The protocol authorization car model type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.4.2022 11:10:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationCarModelType implements BCiPersistentItem<String> {

	TOTAL("T", "Total"),
	CAR_MODEL("M", "Car model"),
	CAR_LINE("L", "Car line");

	private final String itemCode;
	private final String text;

	BCnProtocolAuthorizationCarModelType(String aItemCode, String aText) {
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
	public static BCnProtocolAuthorizationCarModelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolAuthorizationCarModelType.values(), aItemCode);
	}
}