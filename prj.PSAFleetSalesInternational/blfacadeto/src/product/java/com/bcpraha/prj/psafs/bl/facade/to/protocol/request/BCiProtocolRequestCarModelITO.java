package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelITO}
 * </p>
 * <p>
 * Description: The protocol request car model ITO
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
public interface BCiProtocolRequestCarModelITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the protocol request car model identifier
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return the requested car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	@Min(0)
	Integer getRequestedCarCount();

	/**
	 * @return the requested discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT)
	@Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT)
	BigDecimal getRequestedDiscount();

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
	 * @return the valid until
	 */
	@Nullable(true)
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
	 * @return the solution for the conflict (optional)
	 */
	BCnProtocolRequestCarModelConflictSolutionType getConflictSolutionType();

	/**
	 * @return the state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_NULLABLE)
	BCnProtocolRequestCarModelState getState();

}
