package com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;

/**
 * <p>
 * Title: {@link BCnModellSetWerk}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 27.10.2022 9:09
 */
@PlEnum(generateConstants = true)
public enum BCnModellSetWerk implements BCiPersistentItem<String> {

	HMC("HMC"),
	HMMC("HMMC"),
	HAOS("HAOS"),
	SONSTIGE("SONSTIGE");

	private final String itemCode;

	BCnModellSetWerk(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getText() {
		return itemCode;
	}

	@Override
	public String getName() {
		return itemCode;
	}

	/**
	 * @return item code
	 */
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnModellSetWerk findItem(String aItemCode) {
		return BCsCommonUtils.findItem(values(), aItemCode);
	}

}
