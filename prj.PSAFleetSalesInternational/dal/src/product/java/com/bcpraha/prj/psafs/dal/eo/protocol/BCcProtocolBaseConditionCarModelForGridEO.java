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
 * <p>Title: {@link BCcProtocolBaseConditionCarModelForGridEO}</p>
 * <p>Description: The protocol base condition car model for grid EO</p>
 * <p>Copyright: Copyright (c) 2022 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 04.03.2022 18:25:58
 */

@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolBaseConditionCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolBaseConditionCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME)
	private BCcDataId protocolBaseConditionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelSortOrder;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal defaultDealerRestMarginAmount;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME)
	private BCcDataId defaultCarModelVersionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String defaultCarModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.DEFAULT_CAR_MODEL_VERSION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String defaultCarModelVersionName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_CAR_MODEL_FOR_GRID_ENTITY.CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date changeDate;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelForGridEO}
	 */
	public BCcProtocolBaseConditionCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionCarModelId();
	}

	/**
	 * @return the protocolBaseConditionCarModelId
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * @return the protocolBaseConditionId
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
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
	 * @return the defaultDiscount
	 */
	public BigDecimal getDefaultDiscount() {
		return defaultDiscount;
	}

	/**
	 * @return the defaultDealerRestMargin
	 */
	public BigDecimal getDefaultDealerRestMargin() {
		return defaultDealerRestMargin;
	}

	/**
	 * @return the defaultDealerRestMarginAmount
	 */
	public BigDecimal getDefaultDealerRestMarginAmount() {
		return defaultDealerRestMarginAmount;
	}

	/**
	 * @return the defaultCarModelVersionId
	 */
	public BCcDataId getDefaultCarModelVersionId() {
		return defaultCarModelVersionId;
	}

	/**
	 * @return the defaultCarModelVersionCode
	 */
	public String getDefaultCarModelVersionCode() {
		return defaultCarModelVersionCode;
	}

	/**
	 * @return the defaultCarModelVersionName
	 */
	public String getDefaultCarModelVersionName() {
		return defaultCarModelVersionName;
	}

	/**
	 * @return change date
	 */
	public Date getChangeDate() {
		return changeDate;
	}
}
