package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnUserOriginType}
 * </p>
 * <p>
 * Description: The user origin type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 10. 5. 2023 21:11:58
 */
@PlEnum(generateConstants = true)
public enum BCnUserOriginType implements BCiPersistentItem<String> {

	PSA("P", "PSA"),
	FCA("F", "FCA");

	private final String itemCode;
	private final String text;

	BCnUserOriginType(String aItemCode, String aText) {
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
	public static BCnUserOriginType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnUserOriginType.values(), aItemCode);
	}

}
