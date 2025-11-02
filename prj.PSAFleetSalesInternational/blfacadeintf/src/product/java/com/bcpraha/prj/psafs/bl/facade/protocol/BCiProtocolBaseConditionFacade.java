package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionOptionGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiChangedProtocolBaseConditionBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCnProtocolBaseConditionSplitType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionFacade}
 * </p>
 * <p>
 * Description: protocol base condition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/16/2020 1:36 PM
 */
@Validated
public interface BCiProtocolBaseConditionFacade {

	/**
	 * Get list of currently filtered protocol base condition and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return protocol base condition browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionBrowseViewOTO getProtocolBaseConditionBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol base condition grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolBaseConditionGridConfiguration(
			@NotNull BCnProtocolBaseConditionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting protocol base condition data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolBaseConditionBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets protocol base condition detail
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return protocol base condition detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionDetailOTO getProtocolBaseConditionDetail(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Gets protocol base condition detail
	 *
	 * @param aSourceProtocolBaseConditionId the identifier of the source protocol base condition
	 * @param aProtocolBaseConditionSplitType protocol base conditions split type (is mandatory if aSourceProtocolBaseConditionId is not null )
	 * @return protocol base condition detail
	 */
	@NotNull
	@ValidTO
	BCiProtocolBaseConditionDetailOTO getProtocolBaseConditionDetailForNew(
			BCcDataId aSourceProtocolBaseConditionId,
			BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType);

	/**
	 * Creates new protocol base condition
	 *
	 * @param aNewProtocolBaseConditionITO the input data
	 * @return identifier of the new protocol base condition
	 */
	@NotNull
	BCcDataId createProtocolBaseCondition(@NotNull @Valid @ValidTO BCiNewProtocolBaseConditionITO aNewProtocolBaseConditionITO);

	/**
	 * Deletes protocol base condition
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteProtocolBaseCondition(@NotNull BCcDataId aProtocolBaseConditionId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets protocol base condition base data
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return protocol base condition base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionBaseDataOTO getProtocolBaseConditionBaseData(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Gets protocol base condition base data
	 *
	 * @param aSourceProtocolBaseConditionId the identifier of the source protocol base condition
	 * @param aProtocolBaseConditionSplitType split type
	 * @return protocol base condition base data
	 */
	@NotNull
	@ValidTO
	BCiProtocolBaseConditionBaseDataOTO getProtocolBaseConditionBaseDataForNew(
			BCcDataId aSourceProtocolBaseConditionId,
			BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType);

	/**
	 * Modifies protocol base condition base data
	 *
	 * @param aChangedProtocolBaseConditionBaseDataITO the input data
	 */
	void modifyProtocolBaseConditionBaseData(@NotNull @Valid @ValidTO BCiChangedProtocolBaseConditionBaseDataITO aChangedProtocolBaseConditionBaseDataITO);

	/**
	 * Validates the protocol base condition attributes
	 *
	 * @param aMarketId The identifier of the market
	 * @param aMandantId The identifier of the mandant
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition (<code>null</code> if the
	 * 		new protocol base condition is being created)
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aDefaultPromoCodeList the list of default promo code identifiers
	 * @param aAvailablePromoCodeList the list of available promo code identifiers
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aLeaserIdList leaser id list
	 * @param aTcoUsageType tco usage type
	 * @param aTcoCodeList tco code list
	 * @param aCcbUsageType ccb usage type
	 * @param aCashCcbCodeList cash ccb code list
	 * @param aLeaserCcbCodeList leaser ccb code list
	 * @param aSourceProtocolBaseConditionId the identifier of the source protocol base condition
	 * @return The result of the validation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionValidationResultOTO validateProtocolBaseConditionAttributes(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			BCcDataId aProtocolTypeId,
			List<BCcDataId> aDefaultPromoCodeList,
			List<BCcDataId> aAvailablePromoCodeList,
			BCcDataId aCarModelSetId,
			List<BCcDataId> aLeaserIdList,
			BCnProtocolBaseConditionTcoUsageType aTcoUsageType,
			List<String> aTcoCodeList,
			BCnProtocolBaseConditionCcbUsageType aCcbUsageType,
			List<String> aCashCcbCodeList,
			List<String> aLeaserCcbCodeList,
			BCcDataId aSourceProtocolBaseConditionId);

	/**
	 * Gets the protocol behavior info
	 *
	 * @param aProtocolTypeId the identifier o the protocol type
	 * @return the protocol behavior info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBehaviorInfoOTO getProtocolBehaviorInfo(@NotNull BCcDataId aProtocolTypeId);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDocumentId the identifier of the document
	 * @param aChangeTimestamp change time stamp
	 */
	void uploadProtocolBaseConditionData(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCcDataId aDocumentId,
			@NotNull Long aChangeTimestamp);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getProtocolBaseConditionTemplate(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return process ID
	 */
	@NotNull
	String getProtocolBaseConditionTemplateAsyncProcess(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Get identifier to the generated protocol base condition data export
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getProtocolBaseConditionDataExport(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return process ID
	 */
	@NotNull
	String getProtocolBaseConditionDataExportAsyncProcess(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aProtocolBaseConditionState state
	 * @param aChangeTimeStamp change timestamp
	 * @param aConfirmedMessageCodeList
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProcessAwareModificationResultOTO modifyProtocolBaseConditionState(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCnProtocolBaseConditionState aProtocolBaseConditionState,
			@NotNull Long aChangeTimeStamp, List<String> aConfirmedMessageCodeList);

	/* Protocol base condition car Model */

	/**
	 * Get list of currently filtered protocol base condition car models and their total count.
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter protocol base condition car model data filter
	 * @return view for protocol base condition model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelBrowseViewOTO getProtocolBaseConditionCarModelBrowseView(
			@NotNull BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol base condition car model grid configuration according to given view type.
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aViewType protocol base condition car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolBaseConditionCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCnProtocolBaseConditionCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId the identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolBaseConditionCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Starts the transaction for the protocol base condition car model modification
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return the unique identifier of the protocol base condition car model transaction
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStartTransactionResultOTO startProtocolBaseConditionCarModelTransaction(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Modifies protocol base condition car model default discount
	 *
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDefaultDiscount default discount
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDiscount(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT) BigDecimal aDefaultDiscount,
			Long aChangeTimestamp);

	/**
	 * Modifies protocol base condition car model default dealer rest margin
	 *
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDefaultDealerRestMargin default dealer rest margin
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DEALER_REST_MARGIN) BigDecimal aDefaultDealerRestMargin,
			Long aChangeTimestamp);

	/**
	 * Modifies protocol base condition car model default default dealer rest margin amount
	 *
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDefaultDealerRestMarginAmount default dealer rest margin amount
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT) BigDecimal aDefaultDealerRestMarginAmount,
			Long aChangeTimestamp);

	/**
	 * Adds new car model to the base condition (model set)
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aCarModelId the identifier of the new car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO addCarModel(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets available car models
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId the identifier of the transaction
	 * @param aSearchPattern search pattern
	 * @return available car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCcDataId aTransactionId, String aSearchPattern);

	/**
	 * Removes car model
	 *
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO removeCarModel(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId, Long aChangeTimestamp);


	/* Protocol base condition car Model Version */

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId the identifier of the transaction
	 * @return car model version list detail OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionListDetailOTO getProtocolBaseConditionCarModelVersionListDetail(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter data filter
	 * @return car model version browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionBrowseViewOTO getProtocolBaseConditionCarModelVersionBrowseView(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aViewType protocol base condition car model version view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolBaseConditionCarModelVersionGridConfiguration(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCnProtocolBaseConditionCarModelVersionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId the identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier
	 */
	@NotNull
	String getProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionId car model version id
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionCarModelModificationResultOTO modifyDefaultProtocolBaseConditionCarModelVersion(
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId,
			BCcDataId aCarModelVersionId,
			Long aChangeTimestamp);

	/**
	 * Commits changes
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId the identifier of the transaction
	 */
	void commitProtocolBaseConditionCarModelTransaction(@NotNull BCcDataId aProtocolBaseConditionId, @NotNull BCcDataId aTransactionId);

	/**
	 * Roll-backs  changes
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId the identifier of the transaction
	 */
	void rollbackProtocolBaseConditionCarModelTransaction(@NotNull BCcDataId aProtocolBaseConditionId, @NotNull BCcDataId aTransactionId);


	/* Protocol base condition option */

	/**
	 * Get list of currently filtered protocol base condition options and their total count.
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDataFilter protocol base condition option data filter
	 * @return view for protocol base condition model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionOptionBrowseViewOTO getProtocolBaseConditionOptionBrowseView(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol base condition option grid configuration according to given view type.
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aViewType protocol base condition option view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolBaseConditionOptionGridConfiguration(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull BCnProtocolBaseConditionOptionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolBaseConditionOptionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets protocol base condition option detail
	 *
	 * @param aProtocolBaseConditionOptionId protocol base condition option id
	 * @return protocol base condition option detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseConditionOptionDetailOTO getProtocolBaseConditionOptionDetail(@NotNull BCcDataId aProtocolBaseConditionOptionId);

	/**
	 * Modifies protocol base condition option data
	 *
	 * @param aProtocolBaseConditionOptionITO data
	 */
	void modifyProtocolBaseConditionOption(@NotNull @Valid @ValidTO BCiProtocolBaseConditionOptionITO aProtocolBaseConditionOptionITO);

	/**
	 * Gets protocol base condition history
	 *
	 * @param aProtocolBaseConditionId the protocol base condition id
	 * @return protocol base condition history
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBaseConditionHistoryItemOTO> getProtocolBaseConditionHistoryList(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Updates protocol base conditions
	 */
	void updateProtocolBaseConditions();

	/* Support methods */

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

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
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @return available state list
	 */
	@NotNull
	List<BCnProtocolBaseConditionState> getAvailableProtocolBaseConditionStateList(BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return available promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);

	/**
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aSearchPattern search pattern
	 * @return available promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			String aSearchPattern);

	/**
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolTypeId protocol type id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return available car model set list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(
			BCcDataId aProtocolBaseConditionId,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);

	/**
	 * Finds leasers for the protocol base condition leaser according to search pattern.
	 *
	 * @param aMarketId market id
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBaseConditionLeaserItemOTO> getAvailableProtocolBaseConditionLeaserList(
			@NotNull BCcDataId aMarketId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

}
