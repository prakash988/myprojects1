package com.bcpraha.prj.psafs.bl.core.extsys.pv;

import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCnExternalDialogDataType;

/**
 * <p>
 * Title: {@link BCnExternalPvDataType}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 23-11-2023 10:01
 */
public enum BCnExternalPvDataType {
	D5DF005("D5DF005", "D5DF005"),
	D5GF031("D5GF031", "D5GF031");
	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnExternalDialogDataType}
	 *
	 * @param aItemCode the item code
	 * @param aText the text
	 */
	BCnExternalPvDataType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	/**
	 * @return the itemCode
	 */
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}
}
