package com.bcpraha.prj.psafs.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnEmailSupportLinkDataType}
 * </p>
 * <p>
 * Description: E-mail support link data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 10. 3. 2014 12:59:51
 * @version $Rev$
 *
 */
public enum BCnEmailSupportLinkDataType implements BCiPersistentItem<String> {
	
	CUSTOMER("C", "Customer"), 
	CUSTOMER_PERSON("CP", "CustomerPerson");
	
	BCnEmailSupportLinkDataType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}
	
	private final String itemCode;
	private final String text;

	@Override
	public String getText() {
		return this.text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getItemCode() {
		return this.itemCode;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnEmailSupportLinkDataType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnEmailSupportLinkDataType.values(), aItemCode);
	}
	
}
