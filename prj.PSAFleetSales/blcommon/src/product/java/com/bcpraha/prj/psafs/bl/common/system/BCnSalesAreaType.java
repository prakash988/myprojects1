package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSalesAreaType}
 * </p>
 * <p>
 * Description: Sales area type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11. 2. 2016 12:38:21
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnSalesAreaType implements BCiPersistentItem<String> {
	/* @formatter:off */
	DEFAULT("D", "Default"), 
	MANUALLY("M", "Manually"); 
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnSalesAreaType(String aItemCode, String aText) {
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
	public static BCnSalesAreaType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesAreaType.values(), aItemCode);
	}

}
