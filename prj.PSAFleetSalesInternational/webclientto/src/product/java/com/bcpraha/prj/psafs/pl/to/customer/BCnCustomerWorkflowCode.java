package com.bcpraha.prj.psafs.pl.to.customer;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnCustomerWorkflowCode}
 * </p>
 * <p>
 * Description: Specific code for the customer tabs
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 21. 1. 2014 8:57:27
 * @version $Rev$
 */

@PlEnum(generateConstants = true)
public enum BCnCustomerWorkflowCode {

	CUSTOMER_CONTRACT,
	CUSTOMER_CAR_BONUS_APPLICATION,
	CUSTOMER_CAR_BONUS_APPLICATION_CREATION,
	CUSTOMER_CAR_BONUS_APPLICATION_DETAIL,
	CUSTOMER_DIALOG_CREATION,
	CUSTOMER_SUBSIDIARY,
	CUSTOMER_PERSON,
	CUSTOMER_PERSON_DETAIL

}
