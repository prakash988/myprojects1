package com.bcpraha.prj.psafs.bl.core.extsys.dialog.data;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalDialogDataOperationType}
 * </p>
 * <p>
 * Description: The external Dialog data operation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 11. 2015 22:11:22
 */
public enum BCnExternalDialogDataOperationType implements BCiPersistentItem<String> {

	/* @formatter:off */
	INSERT("N", "Insert"), 
	UPDATE("V", "Update"),
	DELETE("L", "Delete");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnExternalDialogDataOperationType}
	 *
	 * @param aItemCode the item code
	 * @param aText the text
	 */
	BCnExternalDialogDataOperationType(String aItemCode, String aText) {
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
	public static BCnExternalDialogDataOperationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalDialogDataOperationType.values(), aItemCode);
	}

}
