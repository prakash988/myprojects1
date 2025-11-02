package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalProtocolCarModelType}
 * </p>
 * <p>
 * Description: External protocol car model type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 10.12.2021 20:42
 */
public enum BCnExternalProtocolCarModelType implements BCiPersistentItem<String> {

	PROTOCOL_CAR_MODEL("C", "Protocol car model"),
	PROTOCOL_CAR_MODEL_OPTION("O", "Protocol car model option");

	private final String itemCode;
	private final String text;

	BCnExternalProtocolCarModelType(String aItemCode, String aText) {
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
	public static BCnExternalProtocolCarModelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalProtocolCarModelType.values(), aItemCode);
	}

}
