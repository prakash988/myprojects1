package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelDetailOTO}
 * </p>
 * <p>
 * Description: The protocol request car model detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.11.2020 11:49
 */
@PlTO
@BlTO
public interface BCiProtocolRequestCarModelDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the protocol request car model identifier
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return the car model code
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	String getCarModelName();

	/**
	 * @return followup car model code
	 */
	String getFollowupCarModelCode();

	/**
	 * @return followup car model name
	 */
	String getFollowupCarModelName();

	/**
	 * @return the current car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	Integer getCurrentCarCount();

	/**
	 * @return the current discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	BigDecimal getCurrentDiscount();

	/**
	 * @return current dealer rest margin
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_NULLABLE)
	BigDecimal getCurrentDealerRestMargin();

	/**
	 * @return current dealer rest margin amount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	BigDecimal getCurrentDealerRestMarginAmount();

	/**
	 * @return the carModelVersionDataChanged
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_NULLABLE)
	boolean isCarModelVersionDataChanged();

	/**
	 * @return the carModelOptionDataChanged
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_NULLABLE)
	boolean isCarModelOptionDataChanged();

	/**
	 * @return the current discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_CAR_COUNT_NULLABLE)
	Integer getOriginalRequestedCarCount();

	/**
	 * @return the current discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_NULLABLE)
	BigDecimal getOriginalRequestedDiscount();

	/**
	 * @return the requested car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	@Min(0)
	Integer getRequestedCarCount();

	/**
	 * @return the "car count" warning flag
	 */
	boolean isRequestedCarCountWarning();

	/**
	 * @return the requested discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT)
	@Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT)
	BigDecimal getRequestedDiscount();

	/**
	 * @return the default discount
	 */
	BigDecimal getDefaultDiscount();

	/**
	 * @return requested discoun type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	BCnDiscountType getRequestedDiscountType();

	/**
	 * @return requested dealer rest margin
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_NULLABLE)
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN)
	@Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DEALER_REST_MARGIN)
	BigDecimal getRequestedDealerRestMargin();

	/**
	 * @return requested dealer rest margin amount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT)
	BigDecimal getRequestedDealerRestMarginAmount();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the valid since
	 */
	@Nullable(false)
	Date getValidSince();

	/**
	 * @return is valid since manual
	 */
	boolean isValidSinceManual();

	/**
	 * @return the valid until
	 */
	@Nullable(false)
	Date getValidUntil();

	/**
	 * @return the "valid until" warning flag
	 */
	boolean isValidUntilWarning();

	/**
	 * @return (optional) system information and conflict solution
	 */
	@Valid
	BCiProtocolRequestCarModelSystemInfoOTO getSystemInfo();

	/**
	 * @return the current state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_NULLABLE)
	BCnProtocolRequestCarModelState getCurrentState();

	/**
	 * @return the state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_NULLABLE)
	BCnProtocolRequestCarModelState getState();

	/**
	 * @return true if the car count has to be specified before the discount value is defined
	 */
	boolean isCarCountRequired();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return the list of available states
	 */
	List<BCnProtocolRequestCarModelState> getAvailableStateList();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/* Field permissions */

	/**
	 * @return followup car model permission level
	 */
	BCnPermissionLevel getFollowupCarModelPermissionLevel();

	/**
	 * @return the permission level for the "car count" field
	 */
	BCnPermissionLevel getCarCountPermissionLevel();

	/**
	 * @return the permission level for the "discount" field
	 */
	BCnPermissionLevel getDiscountPermissionLevel();

	/**
	 * @return the permission level for the "discount type" field
	 */
	BCnPermissionLevel getDiscountTypePermissionLevel();

	/**
	 * @return the permission level for the "dealer rest margin" field
	 */
	BCnPermissionLevel getDealerRestMarginPermissionLevel();

	/**
	 * @return the permission level for the "dealer rest margin amount" field
	 */
	BCnPermissionLevel getDealerRestMarginAmountPermissionLevel();

	/**
	 * @return the permission level for the "original requested discount" field
	 */
	BCnPermissionLevel getOriginalRequestedCarCountPermissionLevel();

	/**
	 * @return the permission level for the "original requested discount" field
	 */
	BCnPermissionLevel getOriginalRequestedDiscountPermissionLevel();

	/**
	 * @return the permission level for the "validSince" field
	 */
	BCnPermissionLevel getValidSincePermissionLevel();

	/**
	 * @return the permission level for the "validUntil" field
	 */
	BCnPermissionLevel getValidUntilPermissionLevel();

}
