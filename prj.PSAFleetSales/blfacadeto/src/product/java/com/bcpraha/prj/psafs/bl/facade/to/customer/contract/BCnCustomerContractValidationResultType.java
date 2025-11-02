package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCustomerContractValidationResultType}
 * </p>
 * <p>
 * Description: Customer contract validation result type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 246 $
 * @date 9.9.2019 10:52:06
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerContractValidationResultType implements BCiPersistentItem<String> {

	UNKNOWN("U", "Unknown"),
	NO_CUSTOMER_CONTRACT_CONDITIONS("C", "No customer contract condition for given customer contract type and the contract period");

	private final String itemCode;
	private final String text;

	BCnCustomerContractValidationResultType(String aItemCode, String aText) {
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
	public static BCnCustomerContractValidationResultType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerContractValidationResultType.values(), aItemCode);
	}

}
