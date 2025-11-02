package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiScoringGroupKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationFacade}
 * </p>
 * <p>
 * Description: Protocol soliciation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:14
 */
@Validated
public interface BCiProtocolSolicitationFacade {

	/**
	 * Gets protocol solicitation data
	 *
	 * @param aCustomerId customer id
	 * @param aDealerId dealer id
	 * @return solicitation data
	 */
	@NotNull
	@ValidTO
	BCiProtocolSolicitationDataOTO getProtocolSolicitationDataForNew(@NotNull BCcDataId aCustomerId, BCcDataId aDealerId);

	/**
	 * Apply base data changes
	 *
	 * @param aProtocolSolicitationITO protocol solicitation data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationModificationResultOTO applyProtocolSolicitationSelectionData(@NotNull @Valid @ValidTO BCiProtocolSolicitationITO aProtocolSolicitationITO);

	/**
	 * Gets protocol solicitation car pool data
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @return car pool data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarPoolDataOTO getProtocolSolicitationCarPoolData(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aTransactionId transaction id
	 * @param aCarPoolType car pool type
	 * @param aResetCarPool reset car pool
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarPoolModificationResultOTO modifyProtocolSolicitationCarPool(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnProtocolSolicitationCarPoolType aCarPoolType,
			boolean aResetCarPool);

	/**
	 * Modify protocol solicitation car pool car count
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarSegmentId the identifier of the car segment
	 * @param aBrandIdent the brand ident
	 * @param aCarCount car count
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarPoolModificationResultOTO modifyProtocolSolicitationCarPoolCarCount(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aCarSegmentId,
			@NotNull String aBrandIdent,
			Integer aCarCount);

	/**
	 * Applies changes in car pool data
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aConfirmedMessageCodeList confirmed message code list
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarPoolModificationResultOTO applyProtocolSolicitationCarPoolData(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			List<String> aConfirmedMessageCodeList);

	/**
	 * Get list of currently filtered protocol car model and total count of available protocol car models.
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter protocol car model data filter
	 * @return view for protocol model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelBrowseViewOTO getProtocolSolicitationCarModelBrowseView(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model grid configuration according to given view type.
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolSolicitationCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnProtocolSolicitationCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolSolicitationCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Modifies the requested "car count"
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarCount the new number of cars
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedOtherCarModelsCarCount(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT) Integer aCarCount,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the requested "car count"
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarCount the new number of cars
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelCarCount(
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT) Integer aCarCount,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the requested "discount"
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscount the new discount
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelDiscount(
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT) BigDecimal aDiscount,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies the protocol car model "car model comment"
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aComment the new premium comment
	 * @param aDataFilter the current protocol car model browse filter
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelComment(
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			String aComment,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Applies changes in car models data
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aProtocolSolicitationCommentDataITO comment
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationCarModelDataModificationResultOTO applyProtocolSolicitationCarModelData(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO);

	/**
	 * Commits the protocol solicitation transaction
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aProtocolSolicitationCommentDataITO comment
	 * @return the transaction result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCcDataId submitProtocolSolicitation(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO);

	/**
	 * Roll-backs the protocol solicitation transaction
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 */
	void rollbackProtocolSolicitationTransaction(
			@NotNull BCcDataId aProtocolSolicitationId,
			@NotNull BCcDataId aTransactionId);

	/* Support method */

	/**
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @return available protocol type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeList(@NotNull BCcDataId aProtocolSolicitationId);

	/**
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @return available scoring groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiScoringGroupKeyValueOTO> getAvailableScoringGroupList(@NotNull BCcDataId aProtocolSolicitationId);

	/**
	 * Available promo codes
	 *
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aProtocolTypeId protocol type id
	 * @param aScoringGroupId scoring group id
	 * @return promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			@NotNull BCcDataId aProtocolSolicitationId,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId);

}
