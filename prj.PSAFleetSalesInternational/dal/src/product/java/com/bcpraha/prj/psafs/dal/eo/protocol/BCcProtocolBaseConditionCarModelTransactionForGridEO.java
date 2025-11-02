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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcProtocolBaseConditionCarModelTransactionForGridEO}</p>
 * <p>Description: The protocol base condition car model tranasction for grid EO</p>
 * <p>Copyright: Copyright (c) 2022 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author simon.kohout
 * @date 10.12.2022 00:38
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolBaseConditionCarModelTransactionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolBaseConditionCarModelTransactionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME)
	private BCcDataId protocolBaseConditionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME)
	private BCcDataId protocolBaseConditionCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.TRANSACTION_ID_FIELD_NAME)
	private BCcDataId transactionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.CAR_MODEL_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelSortOrder;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDealerRestMarginAmount;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME)
	private BCcDataId defaultCarModelVersionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String defaultCarModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String defaultCarModelVersionName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.IS_DELETED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDeleted;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_FOR_GRID_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelTransactionForGridEO}
	 */
	public BCcProtocolBaseConditionCarModelTransactionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionCarModelId();
	}

	/**
	 * Gets protocol base condition car model transaction id.
	 *
	 * @return the protocol base condition car model transaction id
	 */
	public BCcDataId getProtocolBaseConditionCarModelTransactionId() {
		return protocolBaseConditionCarModelTransactionId;
	}

	/**
	 * Gets protocol base condition id.
	 *
	 * @return the protocol base condition id
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * Gets protocol base condition car model id.
	 *
	 * @return the protocol base condition car model id
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * Gets transaction id.
	 *
	 * @return the transaction id
	 */
	public BCcDataId getTransactionId() {
		return transactionId;
	}

	/**
	 * Gets car model id.
	 *
	 * @return the car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the carModelSortOrder
	 */
	public Integer getCarModelSortOrder() {
		return carModelSortOrder;
	}

	/**
	 * Gets default discount.
	 *
	 * @return the default discount
	 */
	public BigDecimal getDefaultDiscount() {
		return defaultDiscount;
	}

	/**
	 * Gets default dealer rest margin.
	 *
	 * @return the default dealer rest margin
	 */
	public BigDecimal getDefaultDealerRestMargin() {
		return defaultDealerRestMargin;
	}

	/**
	 * Gets default dealer rest margin amount.
	 *
	 * @return the default dealer rest margin amount
	 */
	public BigDecimal getDefaultDealerRestMarginAmount() {
		return defaultDealerRestMarginAmount;
	}

	/**
	 * Gets default car model version id.
	 *
	 * @return the default car model version id
	 */
	public BCcDataId getDefaultCarModelVersionId() {
		return defaultCarModelVersionId;
	}

	/**
	 * Gets default lcdv code.
	 *
	 * @return the default lcdv code
	 */
	public String getDefaultCarModelVersionCode() {
		return defaultCarModelVersionCode;
	}

	/**
	 * Gets default car model version name.
	 *
	 * @return the default car model version name
	 */
	public String getDefaultCarModelVersionName() {
		return defaultCarModelVersionName;
	}

	/**
	 * @return is deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Gets original change date.
	 *
	 * @return the original change date
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}
}
