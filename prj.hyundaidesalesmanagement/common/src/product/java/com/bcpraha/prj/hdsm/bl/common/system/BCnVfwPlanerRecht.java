package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnVfwPlanerRecht}
 * </p>
 * <p>
 * Description: Enum representing VFW planer recht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/7/2019 12:20 PM
 */
@PlEnum(generateConstants = true)
public enum BCnVfwPlanerRecht implements BCiPersistentItem<String> {

	ACCESS("ACCESS"),
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnVfwPlanerRecht";

	private final String itemCode;

	BCnVfwPlanerRecht(String aItemCode) {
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

	public static BCnVfwPlanerRecht findItem(String aItemCode) {

		return BCsCommonUtils.findItem(BCnVfwPlanerRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
