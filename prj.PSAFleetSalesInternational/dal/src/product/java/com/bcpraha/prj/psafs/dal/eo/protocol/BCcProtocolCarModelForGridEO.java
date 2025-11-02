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
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelForGridEO}
 * </p>
 * <p>
 * Description: protocol car model for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 6:38 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolBaseConditionCarModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCarModelCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataLifecycleState state;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.DISCOUNT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDiscountType discountType;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discountAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerRestMarginAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.IS_PROFITABILITY_STUDY_CAR_MODEL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProfitabilityStudyCarModel;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal estimatedRbcvPerCarPercentage;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal estimatedRbcvPerCarAmount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROFITABILITY_STUDY_CURRENCY_SYMBOL_FIELD_NAME, insertable = false, updatable = false)
	private String profitabilityStudyCurrencySymbol;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_VERSION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelVersionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_VERSION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolCarModelVersionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelOptionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolCarModelOptionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carModelComment;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PREMIUM_COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String premiumComment;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.IS_FLEET_SALES_INCONSISTENCY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isFleetSalesInconsistency;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.IS_PROFLEETS_INCONSISTENCY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProfleetsInconsistency;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.REQUEST_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer requestCount;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolCarModelChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelForGridEO}
	 */
	public BCcProtocolCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelId();
	}

	/**
	 * @return protocol car model id
	 */
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
	}

	/**
	 * @return protocol id
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolBaseConditionCarModelId
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * @return the protocolCarModelCode
	 */
	public String getProtocolCarModelCode() {
		return protocolCarModelCode;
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
	 * @return the state
	 */
	public BCnDataLifecycleState getState() {
		return state;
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
	 * @return lcdv code
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * @return car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @return discount type
	 */
	public BCnDiscountType getDiscountType() {
		return discountType;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return discount amount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @return the dealerRestMargin
	 */
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	/**
	 * @return the dealerRestMarginAmount
	 */
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

	/**
	 * @return the profitabilityStudyCarModel
	 */
	public boolean isProfitabilityStudyCarModel() {
		return isProfitabilityStudyCarModel;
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
	 * @return protocol car model version count
	 */
	public Integer getProtocolCarModelVersionCount() {
		return protocolCarModelVersionCount;
	}

	/**
	 * @return car model option count
	 */
	public Integer getCarModelOptionCount() {
		return carModelOptionCount;
	}

	/**
	 * @return protocol car model option count
	 */
	public Integer getProtocolCarModelOptionCount() {
		return protocolCarModelOptionCount;
	}

	/**
	 * @return car model comment
	 */
	public String getCarModelComment() {
		return carModelComment;
	}

	/**
	 * @return premium comment
	 */
	public String getPremiumComment() {
		return premiumComment;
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
	 * @return the requestCount
	 */
	public Integer getRequestCount() {
		return requestCount;
	}

	/**
	 * @return protocol car model change date
	 */
	public Date getProtocolCarModelChangeDate() {
		return protocolCarModelChangeDate;
	}
}
