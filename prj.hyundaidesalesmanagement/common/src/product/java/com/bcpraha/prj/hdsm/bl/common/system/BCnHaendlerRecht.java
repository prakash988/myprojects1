package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnHaendlerRecht}
 * </p>
 * <p>
 * Description: BCnHaendlerRecht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 3:19 PM
 */
@PlEnum(generateConstants = true)
public enum BCnHaendlerRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnHaendlerRecht";

	private final String itemCode;

	BCnHaendlerRecht(String aItemCode) {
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

	public static BCnHaendlerRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnHaendlerRecht.values(), aItemCode);
	}

	/**
	 * @return the RECHT_MODULE_TYPE
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
