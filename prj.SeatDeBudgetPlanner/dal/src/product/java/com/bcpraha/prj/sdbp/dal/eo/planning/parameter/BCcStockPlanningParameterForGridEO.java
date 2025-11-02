package com.bcpraha.prj.sdbp.dal.eo.planning.parameter;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterForGridEO}
 * </p>
 * <p>
 * Description: stock planning parameter for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/19/2021 10:29 AM
 */
@Entity
@Table(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcStockPlanningParameterForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME)
	private BCcDataId stockPlanningParameterId;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.STOCK_PLANNING_PARAM_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String stockPlanningParameterCode;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CAR_MODEL_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCodes;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.STOCK_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer stockInDays;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.IS_IN_EFFECT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isInEffect;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_STOCK_PP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterId();
	}

	/**
	 * Gets stock planning parameter id
	 *
	 * @return the stock planning parameter id
	 */
	public BCcDataId getStockPlanningParameterId() {
		return stockPlanningParameterId;
	}

	/**
	 * Gets stock planning parameter code
	 *
	 * @return the stock planning parameter code
	 */
	public String getStockPlanningParameterCode() {
		return stockPlanningParameterCode;
	}

	/**
	 * Gets car model codes
	 *
	 * @return the car model codes
	 */
	public String getCarModelCodes() {
		return carModelCodes;
	}

	/**
	 * Gets customer category codes
	 *
	 * @return the customer category codes
	 */
	public String getCustomerCategoryCodes() {
		return customerCategoryCodes;
	}

	/**
	 * Gets valid since
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets stock in days
	 *
	 * @return the stock in days
	 */
	public Integer getStockInDays() {
		return stockInDays;
	}

	/**
	 * Is active boolean
	 *
	 * @return is active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Is in effect
	 *
	 * @return is in effect
	 */
	public boolean isInEffect() {
		return isInEffect;
	}

	/**
	 * Gets created by user name
	 *
	 * @return the created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name
	 *
	 * @return the changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
