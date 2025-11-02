package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnRetailForecastUebersichRecht}
 * </p>
 * <p>
 * Description: BCnRetailForecastUebersichRecht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 2/1/2021 1:37 PM
 */
@PlEnum(generateConstants = true)
public enum BCnRetailForecastUebersichRecht implements BCiPersistentItem<String> {
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnRetailForecastUebersichRecht";

	private final String itemCode;

	BCnRetailForecastUebersichRecht(String aItemCode) {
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

	public static BCnRetailForecastUebersichRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnRetailForecastUebersichRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}

}
