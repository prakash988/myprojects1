package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermItemOTO}
 * </p>
 * <p>
 * Description: Customer payment term item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 11:45
 */
@PlTO(idProperty = "customerPaymentTermId")
@BlTO
public interface BCiCustomerPaymentTermItemOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return customer payment term id
	 */
	BCcDataId getCustomerPaymentTermId();

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return payment term type name
	 */
	String getPaymentTermLeadTypeName();

	/**
	 * @return lead time in days
	 */
	Integer getLeadTimeInDays();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return state
	 */
	BCnCustomerPaymentTermState getState();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalId();

	/* Support fields */

	/**
	 * @return minimal termination date
	 */
	Date getMinimalTerminationDate();

	/**
	 * @return is vat ident warning
	 */
	boolean isCustomerVatIdentWarning();

	/**
	 * @return customer payment term viewing permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermViewingPermissionLevel();

	/**
	 * @return customer payment term approval authorization starting permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermReleasingPermissionLevel();

	/**
	 * @return customer payment term cancellation permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermCancellationPermissionLevel();

	/**
	 * @return customer payment term termination permission level
	 */
	BCnPermissionLevel getCustomerPaymentTermTerminationPermissionLevel();

	/**
	 * @return permission level to view customer payment term approval list
	 */
	BCnPermissionLevel getCustomerPaymentTermApprovalListViewingPermissionLevel();

}
