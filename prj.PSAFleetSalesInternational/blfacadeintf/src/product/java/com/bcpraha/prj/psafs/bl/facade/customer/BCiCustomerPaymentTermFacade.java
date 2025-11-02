package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiNewCustomerPaymentTermITO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermFacade}
 * </p>
 * <p>
 * Description: Customer payment term facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 11:42
 */
@Validated
public interface BCiCustomerPaymentTermFacade {

	/**
	 * Get list of currently filtered customer payment terms
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter customer payment term data filter
	 * @return view for customer payment term data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPaymentTermBrowseViewOTO getCustomerPaymentTermBrowseView(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer payment term grid configuration according to given view type.
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aViewType customer payment term view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerPaymentTermGridConfiguration(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerPaymentTermGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId the identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerPaymentTermBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer payment term detail
	 *
	 * @param aCustomerPaymentTermId the identifier of the customer payment term
	 * @return customer payment term detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPaymentTermDetailOTO getCustomerPaymentTermDetail(@NotNull BCcDataId aCustomerPaymentTermId);

	/**
	 * Gets customer payment term detail
	 *
	 * @param aCustomerId customer id
	 * @return customer payment term
	 */
	@NotNull
	@ValidTO
	BCiCustomerPaymentTermDetailOTO getCustomerPaymentTermDetailForNew(@NotNull BCcDataId aCustomerId);

	/**
	 * Creates new customer payment term
	 *
	 * @param aNewCustomerPaymentTermITO the input data
	 * @return identifier of the new customer payment term
	 */
	@NotNull
	BCcDataId createCustomerPaymentTerm(@NotNull @Valid @ValidTO BCiNewCustomerPaymentTermITO aNewCustomerPaymentTermITO);

	/**
	 * Modifies customer payment term
	 *
	 * @param aChangedCustomerPaymentTermITO the input data
	 */
	void modifyCustomerPaymentTerm(@NotNull @Valid @ValidTO BCiChangedCustomerPaymentTermITO aChangedCustomerPaymentTermITO);

	/**
	 * Release (starts authorization process) payment term
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aChangeTimestamp change timestamp
	 */
	void releaseCustomerPaymentTerm(
			@NotNull BCcDataId aCustomerPaymentTermId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Terminates customer payment term
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aTerminationDate termination date
	 * @param aChangeTimestamp change timestamp
	 */
	void terminateCustomerPaymentTerm(
			@NotNull BCcDataId aCustomerPaymentTermId,
			@NotNull Long aChangeTimestamp,
			@NotNull Date aTerminationDate);

	/**
	 * Cancels customer payment term
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aChangeTimestamp change timestamp
	 */
	void cancelCustomerPaymentTerm(@NotNull BCcDataId aCustomerPaymentTermId, @NotNull Long aChangeTimestamp);

	/* Approval process */

	/**
	 * Get list of currently filtered customer payment term approvals and total count of available customer payment term approvals.
	 *
	 * @param aCustomerPaymentTermApprovalId the identifier of the customer payment term approval id
	 * @param aDataFilter customer payment term approval data filter
	 * @return view for customer payment term approval data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPaymentTermApprovalBrowseViewOTO getCustomerPaymentTermApprovalBrowseView(
			BCcDataId aCustomerPaymentTermApprovalId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer payment term approval grid configuration according to the given view type.
	 *
	 * @param aCustomerPaymentTermApprovalId the identifier of the customer payment term approval id
	 * @param aViewType customer payment term approval view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPaymentTermApprovalGridConfigurationOTO modifyCustomerPaymentTermApprovalGridConfiguration(
			BCcDataId aCustomerPaymentTermApprovalId,
			@NotNull BCnCustomerPaymentTermApprovalGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerPaymentTermApprovalId the identifier of the customer payment term approval id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerPaymentTermApprovalBrowseExportAsyncProcess(
			BCcDataId aCustomerPaymentTermApprovalId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer payment term approval authorization detail
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationId customer payment term approval authorization id
	 * @return customer payment term approval authorization detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPaymentTermApprovalAuthorizationDetailOTO getCustomerPaymentTermApprovalDetail(
			@NotNull BCcDataId aCustomerPaymentTermApprovalAuthorizationId);

	/**
	 * Modifies customer payment term approval authorization
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationDetailITO the input data
	 */
	void modifyCustomerPaymentTermApprovalAuthorization(@NotNull @Valid @ValidTO BCiCustomerPaymentTermApprovalAuthorizationITO aCustomerPaymentTermApprovalAuthorizationDetailITO);

	/* Support methods */

	/**
	 * @param aCustomerId customer id
	 * @return available data
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePaymentTermLeadTimeList(@NotNull BCcDataId aCustomerId);

	/**
	 * @param aCustomerId customer id
	 * @return available data
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermLeadTimeTypeList(@NotNull BCcDataId aCustomerId);

}
