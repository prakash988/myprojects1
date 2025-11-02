package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnMeineFahrzeugeRecht}
 * </p>
 * <p>
 * Description: Enum represented Meine Fahrzeuge permissions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author 	Stefan Felber
 * @date 		29.10.2019
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFahrzeugeRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnMeineFahrzeugeRecht";

	private final String itemCode;

	BCnMeineFahrzeugeRecht(String aItemCode) {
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

	public static BCnMeineFahrzeugeRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMeineFahrzeugeRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
