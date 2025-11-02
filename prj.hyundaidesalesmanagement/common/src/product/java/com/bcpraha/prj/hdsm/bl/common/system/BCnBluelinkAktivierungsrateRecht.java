package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnBluelinkAktivierungsrateRecht}
 * </p>
 * <p>
 * Description: Permission for BROWSE BluelinkAktivierungsrate
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 14.07.2023
 */
@PlEnum(generateConstants = true)
public enum BCnBluelinkAktivierungsrateRecht implements BCiPersistentItem<String> {
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnBluelinkAktivierungsrateRecht";

	private final String itemCode;

	BCnBluelinkAktivierungsrateRecht(String aItemCode) {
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

	public static BCnRetailForecastLimitZielRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnRetailForecastLimitZielRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}