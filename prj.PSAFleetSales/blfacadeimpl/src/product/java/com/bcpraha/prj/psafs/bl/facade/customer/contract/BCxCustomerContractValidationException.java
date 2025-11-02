package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractValidationResultType;

/**
 * <p>
 * Title: {@link BCxCustomerContractValidationException}
 * </p>
 * <p>
 * Description: The customer contract validation exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.09.2019 11:10
 */
public class BCxCustomerContractValidationException extends BCxLocalizableException {

	private final BCnCustomerContractValidationResultType validationResultType;

	/**
	 * Constructs {@link BCxCustomerContractValidationException}
	 *
	 * @param aLocalizedMessage the localized message
	 * @param aValidationResultType the validation result type
	 * @param aReasonException the cause
	 * @param aMessageType the message type
	 */
	public BCxCustomerContractValidationException(
			String aLocalizedMessage,
			BCnCustomerContractValidationResultType aValidationResultType,
			Exception aReasonException,
			BCnMessageType aMessageType) {
		super(aLocalizedMessage, aReasonException);
		setMessageType(aMessageType);
		validationResultType = aValidationResultType;
	}

	/**
	 * @return the validationResultType
	 */
	public BCnCustomerContractValidationResultType getValidationResultType() {
		return validationResultType;
	}
}
