package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalItemOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 13:54
 */
@PlTO(idProperty = "customerPaymentTermApprovalItemId")
@BlTO
public interface BCiCustomerPaymentTermApprovalItemOTO extends BCiOutputDataObject {

	/**
	 * Gets customer payment term approval item id.
	 *
	 * @return the customer payment term approval item id
	 */
	BCcDataId getCustomerPaymentTermApprovalItemId();

	/**
	 * Gets customer payment term approval id.
	 *
	 * @return the customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalId();

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	String getMarketName();

	/**
	 * Gets customer payment term approval code.
	 *
	 * @return the customer payment term approval code
	 */
	String getCustomerPaymentTermApprovalCode();

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer vat ident.
	 *
	 * @return the customer vat ident
	 */
	String getCustomerVatIdent();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	String getCity();

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	String getZip();

	/**
	 * Gets customer relation type.
	 *
	 * @return the customer relation type
	 */
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * Gets master customer id.
	 *
	 * @return the master customer id
	 */
	BCcDataId getMasterCustomerId();

	/**
	 * Gets master customer national ident.
	 *
	 * @return the master customer national ident
	 */
	String getMasterCustomerNationalIdent();

	/**
	 * Gets master customer legal name
	 *
	 * @return the master customer legal name
	 */
	String getMasterCustomerLegalName();

	/**
	 * Gets payment term lead time type name.
	 *
	 * @return the payment term lead time type name
	 */
	String getPaymentTermLeadTimeTypeName();

	/**
	 * Gets lead time in days.
	 *
	 * @return the lead time in days
	 */
	Integer getLeadTimeInDays();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets customer payment term approval state.
	 *
	 * @return the customer payment term approval state
	 */
	BCnCustomerPaymentTermApprovalState getCustomerPaymentTermApprovalState();

	/**
	 * @return is vat ident warning
	 */
	boolean isCustomerVatIdentWarning();

	/* Dynamic fields */

	/**
	 * @return authorization comment field map
	 */
	Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> getAuthorizationCommentFieldMap();

	/**
	 * @return authorization state field map
	 */
	Map<String, BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO> getAuthorizationStateFieldMap();

	/**
	 * @return authorization change at field map
	 */
	Map<String, BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO> getAuthorizationChangedAtFieldMap();

	/**
	 * @return authorization changed by username field map
	 */
	Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> getAuthorizationChangedByUserNameFieldMap();

}
