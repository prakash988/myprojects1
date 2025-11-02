package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalCarModelType}
 * </p>
 * <p>
 * Description: External car model type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2020 11:11
 */
public enum BCnExternalCarModelType implements BCiPersistentItem<String> {

	CAR_MODEL("C", "Car model"),
	CAR_MODEL_VERSION("V", "Car model version");

	private final String itemCode;
	private final String text;

	BCnExternalCarModelType(String aItemCode, String aText) {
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
	public static BCnExternalCarModelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalCarModelType.values(), aItemCode);
	}

}
