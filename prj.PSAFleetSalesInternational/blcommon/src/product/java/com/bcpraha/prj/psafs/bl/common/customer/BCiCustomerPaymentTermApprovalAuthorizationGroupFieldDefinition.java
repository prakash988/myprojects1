package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 16:38
 */
public interface BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition {

	/**
	 * @return field ident
	 */
	String getFieldIdent();

	/**
	 * @return field type
	 */
	BCnCustomerPaymentTermApprovalAuthorizationFieldType getFieldType();

	/**
	 * @return is field visible
	 */
	boolean isFieldVisible();

	/**
	 * @return authorization group id
	 */
	BCcDataId getPaymentTermApprovalAuthorizationGroupId();

}
