package com.bcpraha.prj.psafs.bl.common.resource;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;


/**
 * <p>Title: {@link BCnResourceDataFormatType}</p>
 * <p>Description: Resource data format type</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:06:06
 * @version $Rev$
 *
 */
public enum BCnResourceDataFormatType implements BCiPersistentItem<String> {

	BINARY("B", "Binary"),
	ZIP("Z", "Binary compressed");
	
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
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnResourceDataFormatType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnResourceDataFormatType.values(), aItemCode);
	}
	
}
