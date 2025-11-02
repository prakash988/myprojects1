package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestCarModelStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTransformTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelForGridEO}
 * </p>
 * <p>
 * Description: protocol request car model for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 11:23 PM
 */

@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolRequestCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolRequestCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolRequestId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolRequestCarModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentDiscount;

	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_DISCOUNT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDiscountType currentDiscountType;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentDealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentDealerRestMarginAmount;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date originalValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date originalValidUntil;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolRequestTransformTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.TRANSFORM_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestTransformType transformType;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarModelOptionDataChanged;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.IS_CAR_MODEL_VERSION_DATA_CHANGED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarModelVersionDataChanged;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_REQUESTED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer originalRequestedCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal originalRequestedDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer requestedCarCount;

	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DISCOUNT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDiscountType requestedDiscountType;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal requestedDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DISCOUNT_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal requestedDiscountAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal requestedDealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal requestedDealerRestMarginAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal estimatedRbcvPerCarPercentage;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal estimatedRbcvPerCarAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROFITABILITY_STUDY_CURRENCY_SYMBOL_FIELD_NAME, insertable = false, updatable = false)
	private String profitabilityStudyCurrencySymbol;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_VERSION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelVersionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolRequestCarModelVersionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelOptionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolRequestCarModelOptionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.IS_FLEET_SALES_INCONSISTENCY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isFleetSalesInconsistency;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.IS_PROFLEETS_INCONSISTENCY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProfleetsInconsistency;

	@Type(type = BCcProtocolRequestCarModelStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestCarModelState state;

	/**
	 * Constructs {@link BCcProtocolRequestCarModelForGridEO}
	 */
	public BCcProtocolRequestCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelId();
	}

	/**
	 * @return protocol request car model id
	 */
	public BCcDataId getProtocolRequestCarModelId() {
		return protocolRequestCarModelId;
	}

	/**
	 * @return protocol request id
	 */
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	/**
	 * @return protocol request car model code
	 */
	public String getProtocolRequestCarModelCode() {
		return protocolRequestCarModelCode;
	}

	/**
	 * @return car model code
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return car model name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return current car count
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * @return current discount
	 */
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	/**
	 * @return the currentDiscountType
	 */
	public BCnDiscountType getCurrentDiscountType() {
		return currentDiscountType;
	}

	/**
	 * @return the currentDealerRestMargin
	 */
	public BigDecimal getCurrentDealerRestMargin() {
		return currentDealerRestMargin;
	}

	/**
	 * @return the currentDealerRestMarginAmount
	 */
	public BigDecimal getCurrentDealerRestMarginAmount() {
		return currentDealerRestMarginAmount;
	}

	/**
	 * @return the originalValidSince
	 */
	public Date getOriginalValidSince() {
		return originalValidSince;
	}

	/**
	 * @return the originalValidUntil
	 */
	public Date getOriginalValidUntil() {
		return originalValidUntil;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return transform type
	 */
	public BCnProtocolRequestTransformType getTransformType() {
		return transformType;
	}

	/**
	 * @return the carModelOptionDataChanged
	 */
	public boolean isCarModelOptionDataChanged() {
		return isCarModelOptionDataChanged;
	}

	/**
	 * @return the carModelVersionDataChanged
	 */
	public boolean isCarModelVersionDataChanged() {
		return isCarModelVersionDataChanged;
	}

	/**
	 * @return the originalRequestedCarCount
	 */
	public Integer getOriginalRequestedCarCount() {
		return originalRequestedCarCount;
	}

	/**
	 * @return the originalRequestedDiscount
	 */
	public BigDecimal getOriginalRequestedDiscount() {
		return originalRequestedDiscount;
	}

	/**
	 * @return requested car count
	 */
	public Integer getRequestedCarCount() {
		return requestedCarCount;
	}

	/**
	 * @return requested discount type
	 */
	public BCnDiscountType getRequestedDiscountType() {
		return requestedDiscountType;
	}

	/**
	 * @return requested discount
	 */
	public BigDecimal getRequestedDiscount() {
		return requestedDiscount;
	}

	/**
	 * @return requested discount amount
	 */
	public BigDecimal getRequestedDiscountAmount() {
		return requestedDiscountAmount;
	}

	/**
	 * @return default discount
	 */
	public BigDecimal getDefaultDiscount() {
		return defaultDiscount;
	}

	/**
	 * @return the requestedDealerRestMargin
	 */
	public BigDecimal getRequestedDealerRestMargin() {
		return requestedDealerRestMargin;
	}

	/**
	 * @return the requestedDealerRestMarginAmount
	 */
	public BigDecimal getRequestedDealerRestMarginAmount() {
		return requestedDealerRestMarginAmount;
	}

	/**
	 * @return the estimatedRbcvPerCarPercentage
	 */
	public BigDecimal getEstimatedRbcvPerCarPercentage() {
		return estimatedRbcvPerCarPercentage;
	}

	/**
	 * @return the estimatedRbcvPerCarAmount
	 */
	public BigDecimal getEstimatedRbcvPerCarAmount() {
		return estimatedRbcvPerCarAmount;
	}

	/**
	 * @return the profitabilityStudyCurrencySymbol
	 */
	public String getProfitabilityStudyCurrencySymbol() {
		return profitabilityStudyCurrencySymbol;
	}

	/**
	 * @return car model version count
	 */
	public Integer getCarModelVersionCount() {
		return carModelVersionCount;
	}

	/**
	 * @return protocol request car model version count
	 */
	public Integer getProtocolRequestCarModelVersionCount() {
		return protocolRequestCarModelVersionCount;
	}

	/**
	 * @return car model option count
	 */
	public Integer getCarModelOptionCount() {
		return carModelOptionCount;
	}

	/**
	 * @return protocol request car model option count
	 */
	public Integer getProtocolRequestCarModelOptionCount() {
		return protocolRequestCarModelOptionCount;
	}

	/**
	 * @return comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @return the fleetSalesInconsistency
	 */
	public boolean isFleetSalesInconsistency() {
		return isFleetSalesInconsistency;
	}

	/**
	 * @return the profleetsInconsistency
	 */
	public boolean isProfleetsInconsistency() {
		return isProfleetsInconsistency;
	}

	/**
	 * @return state
	 */
	public BCnProtocolRequestCarModelState getState() {
		return state;
	}
}
