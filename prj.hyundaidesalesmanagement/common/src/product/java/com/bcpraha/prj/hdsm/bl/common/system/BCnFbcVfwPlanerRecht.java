package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFbcVfwPlanerRecht}
 * </p>
 * <p>
 * Description: Enum representing FBC-VFW planer recht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Vinkler
 * @date 19.10.2021
 */
@PlEnum(generateConstants = true)
public enum BCnFbcVfwPlanerRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnFbcVfwPlanerRecht";

	private final String itemCode;

	BCnFbcVfwPlanerRecht(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return itemCode;
	}

	@Override
	public String getName() {
		return itemCode;
	}

	public static BCnFbcVfwPlanerRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFbcVfwPlanerRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
