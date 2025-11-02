package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationDetailOTO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.04.2023 0:37
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return customer payment term approval authorization  id
	 */
	BCcDataId getCustomerPaymentTermApprovalAuthorizationId();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return customer relation type
	 */
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * @return payment term lead time type name
	 */
	String getPaymentTermLeadTimeTypeName();

	/**
	 * @return payment term lead time days
	 */
	Integer getPaymentTermLeadTimeDays();

	/**
	 * @return payment term approval authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * @return authorization state
	 */
	BCnCustomerPaymentTermApprovalAuthorizationState getAuthorizationState();

	/**
	 * @return changed by username
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return comment
	 */
	String getComment();

}
