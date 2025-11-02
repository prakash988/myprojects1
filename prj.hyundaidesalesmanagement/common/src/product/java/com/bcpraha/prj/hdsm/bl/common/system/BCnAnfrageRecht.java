package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageRecht}
 * </p>
 * <p>
 * Description: Anfrage Recht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 24-05-2023 16:58
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageRecht implements BCiPersistentItem<String> {
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnAnfrageRecht";

	private final String itemCode;

	BCnAnfrageRecht(String aItemCode) {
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

	public static BCnAnfrageRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnAnfrageRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}

