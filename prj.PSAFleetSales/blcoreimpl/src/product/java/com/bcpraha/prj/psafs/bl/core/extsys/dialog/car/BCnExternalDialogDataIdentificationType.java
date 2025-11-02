package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalDialogDataIdentificationType}
 * </p>
 * <p>
 * Description: The external Dialog data identification type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17. 11. 2015 22:11:22
 * @version $Rev$
 */
public enum BCnExternalDialogDataIdentificationType implements BCiPersistentItem<String> {

	/* @formatter:off */
	NO_DATA("00", "No data"), 
	VIN("01", "The car with VIN"),
	NO_VIN("02", "The car without VIN");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnExternalDialogDataIdentificationType}
	 * 
	 * @param aItemCode the item code
	 * @param aText the text
	 */
	BCnExternalDialogDataIdentificationType(String aItemCode, String aText) {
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
	public static BCnExternalDialogDataIdentificationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalDialogDataIdentificationType.values(), aItemCode);
	}

}
