package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationCellValueOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization cell
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.04.2023 12:07
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationCellValueOTO<T> extends BCiCellValueOTO<T> {

	/**
	 * @return customer payment term approval authorization id
	 */
	BCcDataId getCustomerPaymentTermApprovalAuthorizationId();

	/**
	 * @return the field type
	 */
	BCnCustomerPaymentTermApprovalAuthorizationFieldType getFieldType();

	/**
	 * @return viewing permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel();

}
