package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCustomerRelationKind}
 * </p>
 * <p>
 * Description: Customer relation kind
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.3.2021 19:36:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerRelationKind implements BCiPersistentItem<String> {

	CUSTOMER_SUBSIDIARY("C", "Customer subsidiary"),
	NATIONAL_SUBSIDIARY("N", "National subsidiary");

	private final String itemCode;
	private final String text;

	BCnCustomerRelationKind(String aItemCode, String aText) {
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
	public static BCnCustomerRelationKind findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerRelationKind.values(), aItemCode);
	}

}
