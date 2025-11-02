package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 17:33
 */
@BlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return customer payment term approval authorization id
	 */
	BCcDataId getCustomerPaymentTermApprovalAuthorizationId();

	/**
	 * @return customer payment term approval item id
	 */
	BCcDataId getCustomerPaymentTermApprovalItemId();

	/**
	 * @return authorization group id
	 */
	BCcDataId getPaymentTermApprovalAuthorizationGroupId();

	/**
	 * @return state
	 */
	BCnCustomerPaymentTermApprovalAuthorizationState getState();

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

}
