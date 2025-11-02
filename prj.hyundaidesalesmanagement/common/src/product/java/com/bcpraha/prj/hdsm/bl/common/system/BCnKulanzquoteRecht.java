package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnKulanzquoteRecht}
 * </p>
 * <p>
 * Description: Kulanzquote Recht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 09:28
 */
@PlEnum(generateConstants = true)
public enum BCnKulanzquoteRecht implements BCiPersistentItem<String> {
	BROWSE("BROWSE");

	private static final String RECHT_MODULE_TYPE = "BCnKulanzquoteRecht";

	private final String itemCode;

	BCnKulanzquoteRecht(String aItemCode) {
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

	public static BCnKulanzquoteRecht findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnKulanzquoteRecht.values(), aItemCode);
	}

	/**
	 * @return the rechtType
	 */
	public static String getRechtModuleType() {
		return RECHT_MODULE_TYPE;
	}
}
