package com.bcpraha.prj.sdbp.bl.common.resource;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnResourceDataFormatType}
 * </p>
 * <p>
 * Description: Resource data com.bcpraha.prj.sdbp.pl.format type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 16.2.2016 21:33:06
 * @version $Rev: 365 $
 */
public enum BCnResourceDataFormatType implements BCiPersistentItem<String> {

	BINARY("A_BIN", "Binary"),
	ZIP("A_ZIP", "Binary compressed");

	private final String itemCode;
	private final String text;

	BCnResourceDataFormatType(String aItemCode, String aText) {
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
	public static BCnResourceDataFormatType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnResourceDataFormatType.values(), aItemCode);
	}

}
