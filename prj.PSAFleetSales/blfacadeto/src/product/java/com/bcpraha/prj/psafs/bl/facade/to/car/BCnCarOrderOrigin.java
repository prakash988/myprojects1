package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCarOrderOrigin}
 * </p>
 * <p>
 * Description: The car order origin.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 342 $
 * @date 9.1.2019 12:08:36
 */
@PlEnum(generateConstants = true)
public enum BCnCarOrderOrigin implements BCiPersistentItem<String> {

	OPV("O", "OPV"),
	MANUAL_ENTRY("M", "Manual entry");

	private final String itemCode;
	private final String text;

	BCnCarOrderOrigin(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCarOrderOrigin findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarOrderOrigin.values(), aItemCode);
	}
}
