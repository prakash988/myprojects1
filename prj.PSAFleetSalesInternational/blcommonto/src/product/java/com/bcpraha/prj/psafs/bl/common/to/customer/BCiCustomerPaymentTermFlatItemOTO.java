package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermFlatItemOTO}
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
@BlTO
public interface BCiCustomerPaymentTermFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return customer payment term id
	 */
	BCcDataId getCustomerPaymentTermId();

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer vat ident
	 */
	String getCustomerVatIdent();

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
	 * @return is default
	 */
	boolean isDefaultPaymentTermLeadType();

	/**
	 * @return payment term type name
	 */
	String getPaymentTermLeadTypeName();

	/**
	 * @return lead time in days
	 */
	Integer getLeadTimeInDays();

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
	 * @return change date
	 */
	Date getChangeDate();

	/**
	 * @return customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalId();
}
