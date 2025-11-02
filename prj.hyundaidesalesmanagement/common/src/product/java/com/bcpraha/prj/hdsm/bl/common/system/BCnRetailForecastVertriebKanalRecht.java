package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnRetailForecastVertriebKanalRecht}
 * </p>
 * <p>
 * Description: BCnRetailForecastVertriebKanalRecht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/4/2020 3:05 PM
 */
@PlEnum(generateConstants = true)
public enum BCnRetailForecastVertriebKanalRecht implements BCiPersistentItem<String> {
	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnRetailForecastVertriebKanalRecht";

	private final String itemCode;

	BCnRetailForecastVertriebKanalRecht(String aItemCode) {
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

	public static BCnRetailForecastVertriebKanalRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnRetailForecastVertriebKanalRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
