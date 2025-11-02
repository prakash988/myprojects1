package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnRetailForecastErfassungRecht}
 * </p>
 * <p>
 * Description: BCnRetailForecastRecht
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
public enum BCnRetailForecastErfassungRecht implements BCiPersistentItem<String> {
	ACCESS("ACCESS"),
	BROWSE("BROWSE");
	/*
	ABGABE_DLV("ABGABE_DLV"),
	ZURUECK_DLV("ZURUECK_DLV"),
	ABGABE_RL("ABGABE_RL"),
	ZURUECK_RL("ZURUECK_RL"),
	ABSCHLIESSEN("ABSCHLIESSEN");
	*/

	private static final String RECHT_MODULE_TYPE = "BCnRetailForecastErfassungRecht";

	private final String itemCode;

	BCnRetailForecastErfassungRecht(String aItemCode) {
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

	public static BCnRetailForecastErfassungRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnRetailForecastErfassungRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
