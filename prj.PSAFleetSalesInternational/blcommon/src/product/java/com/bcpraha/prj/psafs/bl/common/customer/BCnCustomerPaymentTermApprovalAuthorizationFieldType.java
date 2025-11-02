package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType}
 * </p>
 * <p>
 * Description: The customer payment term approval authorization field type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 02.05.2023 16:08
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerPaymentTermApprovalAuthorizationFieldType {

	AUTHORIZATION_STATE,
	AUTHORIZATION_COMMENT,
	AUTHORIZATION_CHANGED_BY_USER_NAME,
	AUTHORIZATION_CHANGED_AT,

}
