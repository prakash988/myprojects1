package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;

/**
 * <p>
 * Title: {@link BCiProtocolDiscountFacade}
 * </p>
 * <p>
 * Description: protocol discount facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:03 AM
 */
@Validated
public interface BCiProtocolDiscountFacade {

	/**
	 * Gets the protocol discount data
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @return the protocol discount data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDiscountDataOTO getProtocolDiscountData(@NotNull BCcDataId aProtocolId);

	/* Protocol car model */

	/**
	 * Get list of currently filtered protocol car model and total count of available protocol car models.
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aReferenceDate Optional - the reference date (e.g. today). All car models with the validity period between the reference date are considered.
	 * 		It can be NOT NULL for read-only mode (TransactionId is NULL)
	 * @param aTransactionId the identifier of the transaction (optional)
	 * @param aDataFilter protocol car model data filter
	 * @return view for protocol model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelBrowseViewOTO getProtocolCarModelBrowseView(
			@NotNull BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model grid configuration according to given view type.
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCnProtocolCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolId the identifier of the protocol
	 * @param aReferenceDate Optional - the reference date (e.g. today). All car models with the validity period between the reference date are considered
	 * @param aTransactionId the identifier of the transaction (optional)
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Starts the transaction for the protocol car model modification
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @return the unique identifier of the protocol car model transaction
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelStartTransactionResultOTO startProtocolCarModelTransaction(@NotNull BCcDataId aProtocolId);

	/**
	 * Modifies the protocol car model "car count"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarCount the new number of cars
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelCarCount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT) Integer aCarCount,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "discount"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscount the new discount
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDiscount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT) BigDecimal aDiscount,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "discount"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscountType discount type
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDiscountType(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnDiscountType aDiscountType,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "discount"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDealerRestMargin the new dealer rest margin
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDealerRestMargin(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DEALER_REST_MARGIN) BigDecimal aDealerRestMargin,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "discount"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDealerRestMarginAmount the new dealer rest margin amount
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelDealerRestMarginAmount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT) BigDecimal aDealerRestMarginAmount,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "car model comment"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelComment the new car model comment
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelCarModelComment(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			String aCarModelComment,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "car model comment"
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aPremiumComment the new premium comment
	 * @param aChangeTimestamp the change timestamp
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelPremiumComment(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			String aPremiumComment,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Commits the protocol car model transaction
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @return the transaction result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelTransactionResultOTO commitProtocolCarModelTransaction(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Roll-backs the protocol car model transaction
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 */
	void rollbackProtocolCarModelTransaction(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets car model detail for the car model in the context of the protocol
	 *
	 * @param aProtocolCarModelId Identifier of the protocol car model
	 * @param aTransactionId Identifier of the transaction (optional)
	 * @return car model detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetail(@NotNull BCcDataId aProtocolCarModelId, BCcDataId aTransactionId);

	/**
	 * Gets car model detail for creation of a new car model in the context of the protocol
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @param aTransactionId Identifier of the transaction
	 * @return car model detail for new car model
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetailForNew(@NotNull BCcDataId aProtocolId, @NotNull BCcDataId aTransactionId);

	/**
	 * Creates new car model
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelITO the data for the new car model
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO createCarModel(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiCarModelITO aCarModelITO);

	/**
	 * Modifies car model
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aChangeTimestamp change time stamp
	 * @param aCarModelITO the data for the new car model
	 * @param aCarModelChangeTimestamp car model change timestamp
	 * @param aDataFilter data filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO modifyCarModel(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiCarModelITO aCarModelITO,
			Long aCarModelChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Adds new car model
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO addCarModel(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aProtocolBaseConditionCarModelId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets available car model list
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @param aTransactionId Identifier of the transaction
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aSearchPattern the search pattern
	 * @return car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBaseConditionCarModelOTO> getAvailableCarModelList(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			String aSearchPattern);

	/**
	 * @param aProtocolId Identifier of the protocol
	 * @param aTransactionId Identifier of the transaction
	 * @param aProtocolBaseConditionCarModelIdList the list of the protocol base condition car model identifiers
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO addCarModelList(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @NotNull List<BCcDataId> aProtocolBaseConditionCarModelIdList);

	/**
	 * @param aProtocolId Identifier of the protocol
	 * @param aTransactionId Identifier of the transaction
	 * @return available detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAvailableProtocolBaseConditionCarModelDetailOTO getAvailableCarModelDetail(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Removes the car model
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aRemovalType the car model removal type
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO removeCarModel(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnProtocolCarModelRemovalType aRemovalType);

	/* Car model option assignment */

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aTransactionId transaction id
	 * @return protocol car model option assignment detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentDetailOTO getProtocolCarModelOptionAssignmentDetail(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentBrowseViewOTO getProtocolCarModelOptionBrowseView(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model option assignment grid configuration according to given view type.
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolCarModelOptionGridConfiguration(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCnProtocolCarModelOptionAssignmentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolCarModelOptionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aIsSelected is selected
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionSelection(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelOptionAssignmentTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aDiscount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionDiscount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelOptionAssignmentTransactionId,
			BigDecimal aDiscount,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aDiscountAmount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolCarModelOptionDiscountAmount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelOptionAssignmentTransactionId,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp);

	/**
	 * Commits car model option assignment transaction
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter data filter
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelModificationResultOTO commitProtocolCarModelOptionAssignmentTransaction(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelOptionAssignmentTransactionId,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Rollbacks car model option assignment transaction
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionAssignmentTransactionId the identifier of the car model option assignment transaction
	 */
	void rollbackProtocolCarModelOptionAssignmentTransaction(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelOptionAssignmentTransactionId);

	/* Car model version assignment */

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aTransactionId transaction id
	 * @return protocol car model version assignment detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentDetailOTO getProtocolCarModelVersionAssignmentDetail(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentBrowseViewOTO getProtocolCarModelVersionBrowseView(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model version assignment grid configuration according to given view type.
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolCarModelVersionGridConfiguration(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCnProtocolCarModelVersionAssignmentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolCarModelVersionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aIsSelected changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolCarModelVersionSelection(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aCarModelVersionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelVersionAssignmentTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aCarCount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolCarModelVersionCarCount(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aCarModelVersionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelVersionAssignmentTransactionId,
			Integer aCarCount,
			Long aChangeTimestamp);

	/**
	 * Commits car model version assignment transaction
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter data filter
	 * @param aForceUpdate The "force update" flag
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCarModelVersionAssignmentCommitResultOTO commitProtocolCarModelVersionAssignmentTransaction(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelVersionAssignmentTransactionId,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter,
			boolean aForceUpdate);

	/**
	 * Rollbacks car model version assignment transaction
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 */
	void rollbackProtocolCarModelVersionAssignmentTransaction(
			@NotNull BCcDataId aProtocolCarModelId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarModelVersionAssignmentTransactionId);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @return the profitability study car model detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProfitabilityStudyCarModelDetailOTO getProfitabilityStudyCarModelDetail(@NotNull BCcDataId aProtocolCarModelId);

}
