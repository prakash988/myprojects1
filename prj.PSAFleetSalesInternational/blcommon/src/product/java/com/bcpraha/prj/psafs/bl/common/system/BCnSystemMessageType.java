package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSystemMessageType}
 * </p>
 * <p>
 * Description: The system message type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 22. 5. 2018 15:44:58
 */
@PlEnum(generateConstants = true)
public enum BCnSystemMessageType implements BCiPersistentItem<String> {

	DIALOG("D", "Dialog"),
	POP_UP("P", "Pop up");

	private final String itemCode;
	private final String text;

	BCnSystemMessageType(String aItemCode, String aText) {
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
	public static BCnSystemMessageType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSystemMessageType.values(), aItemCode);
	}

}
