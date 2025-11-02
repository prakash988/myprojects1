package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalDialogDataType}
 * </p>
 * <p>
 * Description: The external Dialog data type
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
public enum BCnExternalDialogDataType implements BCiPersistentItem<String> {

	/* @formatter:off */
	D5DF005("D5DF005", "D5DF005"), 
	D5GF049("D5GF049", "D5GF049"),
	D5GF031("D5GF031", "D5GF031"), 
	D5GF051("D5GF051", "D5GF051"), 
	D5GF052("D5GF052", "D5GF052"), 
	D5GF053("D5GF053", "D5GF053"),
	D5UF037("D5UF037", "D5UF037"),
	D5GF041("D5GF041", "D5GF041"),
	D5GF050("D5GF050", "D5GF050");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnExternalDialogDataType}
	 * 
	 * @param aItemCode the item code
	 * @param aText the text
	 */
	BCnExternalDialogDataType(String aItemCode, String aText) {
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
	public static BCnExternalDialogDataType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalDialogDataType.values(), aItemCode);
	}

}
