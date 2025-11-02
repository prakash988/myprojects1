package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnBenutzerRecht}
 * </p>
 * <p>
 * Description: Enum represented Admin facade permissions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 12:59 PM
 */
@PlEnum(generateConstants = true)
public enum BCnBenutzerRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnBenutzerRecht";

	private final String itemCode;

	BCnBenutzerRecht(String aItemCode) {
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

	public static BCnBenutzerRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBenutzerRecht.values(), aItemCode);
	}

	/**
	 * @return the RECHT_MODULE_TYPE
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
