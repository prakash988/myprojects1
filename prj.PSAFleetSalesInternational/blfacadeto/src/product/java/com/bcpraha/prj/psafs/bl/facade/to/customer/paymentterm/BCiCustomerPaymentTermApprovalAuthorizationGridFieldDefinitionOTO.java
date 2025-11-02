package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: The customer payment term approval grid field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 02.05.2023 16:24
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO extends BCiGridFieldDefinitionOTO {

	/**
	 * @return the field type
	 */
	BCnCustomerPaymentTermApprovalAuthorizationFieldType getFieldType();

}
