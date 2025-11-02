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
 * <p>
 * Title: {@link BCcProtocolSolicitationCarModelForGridEO}
 * </p>
 * <p>
 * Description: Protocol base condition car model for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2023 13:47
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolSolicitationCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolBaseConditionCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_SOLICITATION_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolSolicitationCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolSolicitationId;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelSortOrder;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CURRENT_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer requestedCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.REQUESTED_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal requestedDiscount;

	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carModelComment;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_SOLICITATION_CAR_MODEL_FOR_GRID_ENTITY.CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date changeDate;

	@Override
	protected Object getBusinessKey() {
		return getCarModelId();
	}

	/**
	 * @return car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return protocol base condition car model id
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * Gets protocol solicitation car model id.
	 *
	 * @return the protocol solicitation car model id
	 */
	public BCcDataId getProtocolSolicitationCarModelId() {
		return protocolSolicitationCarModelId;
	}

	/**
	 * Gets protocol solicitation id.
	 *
	 * @return the protocol solicitation id
	 */
	public BCcDataId getProtocolSolicitationId() {
		return protocolSolicitationId;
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
	 * Gets current car count.
	 *
	 * @return the current car count
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * Gets current discount.
	 *
	 * @return the current discount
	 */
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	/**
	 * Gets requested car count.
	 *
	 * @return the requested car count
	 */
	public Integer getRequestedCarCount() {
		return requestedCarCount;
	}

	/**
	 * Gets requested discount.
	 *
	 * @return the requested discount
	 */
	public BigDecimal getRequestedDiscount() {
		return requestedDiscount;
	}

	/**
	 * @return car model comment
	 */
	public String getCarModelComment() {
		return carModelComment;
	}

	/**
	 * @return change date
	 */
	public Date getChangeDate() {
		return changeDate;
	}
}
