package com.bcpraha.prj.psafs.bl.facade.finance;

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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 9:49
 */
@Validated
public interface BCiFinancialApprovalTypeFacade {

	/**
	 * Get list of currently filtered financial approval types and total count of available financial approval types.
	 *
	 * @param aDataFilter financial approval type data filter
	 * @return view for financial approval type data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeBrowseViewOTO getFinancialApprovalTypeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval type grid configuration according to the given view type.
	 *
	 * @param aViewType financial approval type view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalTypeGridConfiguration(
			@NotNull BCnFinancialApprovalTypeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalTypeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval type detail
	 *
	 * @param aFinancialApprovalTypeId the identifier of the financial approval type
	 * @return financial approval type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeDetailOTO getFinancialApprovalTypeDetail(@NotNull BCcDataId aFinancialApprovalTypeId);

	/**
	 * Gets financial approval type detail
	 *
	 * @param aSourceFinancialApprovalTypeId the identifier of the financial approval type (if not null the new type is created as a copy)
	 * @return financial approval type detail
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalTypeDetailOTO getFinancialApprovalTypeDetailForNew(BCcDataId aSourceFinancialApprovalTypeId);

	/**
	 * Creates new financial approval type
	 *
	 * @param aNewFinancialApprovalTypeITO the input data
	 * @return identifier of the new financial approval type
	 */
	@NotNull
	BCcDataId createFinancialApprovalType(@NotNull @Valid @ValidTO BCiNewFinancialApprovalTypeITO aNewFinancialApprovalTypeITO);

	/**
	 * Modifies financial approval type
	 *
	 * @param aChangedFinancialApprovalTypeITO the input data
	 */
	void modifyFinancialApprovalType(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalTypeITO aChangedFinancialApprovalTypeITO);

	/**
	 * Deletes financial approval type
	 *
	 * @param aFinancialApprovalTypeId the identifier of the financial approval type
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApprovalType(@NotNull BCcDataId aFinancialApprovalTypeId, @NotNull Long aChangeTimestamp);


	/* Financial approval type authorization */

	/**
	 * Get list of currently filtered financial approval type authorizations and total count of available financial approval type authorizations
	 *
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aTransactionId Identifier of the transaction
	 * @param aAuthorizationLevel authorization level
	 * @param aDataFilter financial approval authorization data filter
	 * @return view for financial approval authorization data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationBrowseViewOTO getFinancialApprovalTypeAuthorizationBrowseView(
			BCcDataId aFinancialApprovalTypeId,
			@NotNull BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval authorization grid configuration according to the given view type
	 *
	 * @param aFinancialApprovalTypeId identifier of the financial approval
	 * @param aAuthorizationLevel authorization level
	 * @param aViewType financial approval authorization view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalTypeAuthorizationGridConfiguration(
			BCcDataId aFinancialApprovalTypeId,
			@NotNull BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@NotNull BCnFinancialApprovalTypeAuthorizationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFinancialApprovalTypeId identifier of the financial approval
	 * @param aAuthorizationLevel authorization level
	 * @param aTransactionId Identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier
	 */
	@NotNull
	String getFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalTypeId,
			@NotNull BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Starts financial approval authorization transaction
	 *
	 * @param aFinancialApprovalTypeId identifier of the financial approval type
	 * @return transaction id
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStartTransactionResultOTO startFinancialApprovalAuthorizationTransaction(@NotNull BCcDataId aFinancialApprovalTypeId);

	/**
	 * Reverts financial approval authorization transaction
	 *
	 * @param aFinancialApprovalTypeId identifier of the financial approval type
	 * @param aTransactionId identifier of the financial approval
	 */
	void rollbackFinancialApprovalAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId);

	/**
	 * Financial approval type authorization detail
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aTransactionId transaction id
	 * @return financial approval authorization detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationDetailOTO getFinancialApprovalTypeAuthorizationDetail(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId);

	/**
	 * Gets default data for new financial approval authorization
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aAuthorizationLevel authorization level
	 * @param aTransactionId transaction id
	 * @return financial approval type authorization detail
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationDetailOTO getFinancialApprovalTypeAuthorizationDetailForNew(
			BCcDataId aFinancialApprovalTypeId,
			@NotNull BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Modifies financial approval type authorization
	 *
	 * @param aNewFinancialApprovalTypeAuthorizationITO financial approval type authorization data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationModificationResultOTO createFinancialApprovalTypeAuthorization(@NotNull @Valid @ValidTO BCiNewFinancialApprovalTypeAuthorizationITO aNewFinancialApprovalTypeAuthorizationITO);

	/**
	 * Modifies financial approval type authorization
	 *
	 * @param aChangedFinancialApprovalTypeAuthorizationITO financial approval type authorization data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationModificationResultOTO modifyFinancialApprovalTypeAuthorization(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalTypeAuthorizationITO aChangedFinancialApprovalTypeAuthorizationITO);

	/**
	 * Financial approval type authorization detail
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aTransactionId transaction id
	 * @return financial approval authorization detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationModificationResultOTO deleteFinancialApprovalTypeAuthorization(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId);

	/**
	 * Gets financial approval type authorization user browse view
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return financial approval type authorization user browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO getFinancialApprovalTypeAuthorizationUserBrowseView(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify user grid configuration according to given view type.
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aTransactionId transaction id
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalTypeAuthorizationUserGridConfiguration(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			@NotNull BCnFinancialApprovalTypeAuthorizationUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalTypeAuthorizationUserBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);


	/* Support methods */

	/**
	 * @param aExcludedMarketIdList excluded market id list
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList(List<BCcDataId> aExcludedMarketIdList);

	/**
	 * @param aMarketId market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId);

	/**
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @return available financial approval type state
	 */
	@NotNull
	List<BCnFinancialApprovalTypeState> getAvailableFinancialApprovalTypeStateList(BCcDataId aFinancialApprovalTypeId);

	/**
	 * @param aMarketId market id
	 * @return available financial approval customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList(BCcDataId aMarketId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantList();

	/**
	 * @return available financial approval customer category name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCustomerCategoryNameList();

	/**
	 * @param aFinancialApprovalTypeId financial approval type ID
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization ID
	 * @param aAuthorizationLevel authorization level
	 * @param aTransactionId transaction ID
	 * @return available financial approval authorization group list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalGroupList(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			@NotNull BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId);

}
