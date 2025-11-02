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
 * Title: {@link BCcTransportPlanningParameterForGridEO}
 * </p>
 * <p>
 * Description: Transport planning parameter for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2021 9:47
 */
@Entity
@Table(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcTransportPlanningParameterForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME)
	private BCcDataId transportPlanningParameterId;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String transportPlanningParameterCode;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSSHIP_POINT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String transshipPointCode;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSSHIP_POINT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String transshipPointName;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.CAR_MODEL_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSIT_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer transitInDays;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSSHIP_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer transshipInDays;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer transitToDealerInDays;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.IS_IN_EFFECT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isInEffect;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TRANSPORT_PP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getTransportPlanningParameterId();
	}

	/**
	 * Gets transport planning parameter id.
	 *
	 * @return the transport planning parameter id
	 */
	public BCcDataId getTransportPlanningParameterId() {
		return transportPlanningParameterId;
	}

	/**
	 * Gets transport planning parameter code.
	 *
	 * @return the transport planning parameter code
	 */
	public String getTransportPlanningParameterCode() {
		return transportPlanningParameterCode;
	}

	/**
	 * Gets transship point code.
	 *
	 * @return the transship point code
	 */
	public String getTransshipPointCode() {
		return transshipPointCode;
	}

	/**
	 * Gets transship point name.
	 *
	 * @return the transship point name
	 */
	public String getTransshipPointName() {
		return transshipPointName;
	}

	/**
	 * Gets car model codes.
	 *
	 * @return the car model codes
	 */
	public String getCarModelCodes() {
		return carModelCodes;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets transit in days.
	 *
	 * @return the transit in days
	 */
	public Integer getTransitInDays() {
		return transitInDays;
	}

	/**
	 * Gets transship in days.
	 *
	 * @return the transship in days
	 */
	public Integer getTransshipInDays() {
		return transshipInDays;
	}

	/**
	 * Gets transit to dealer in days.
	 *
	 * @return the transit to dealer in days
	 */
	public Integer getTransitToDealerInDays() {
		return transitToDealerInDays;
	}

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Is in effect boolean.
	 *
	 * @return the boolean
	 */
	public boolean isInEffect() {
		return isInEffect;
	}

	/**
	 * Gets created by user name.
	 *
	 * @return the created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name.
	 *
	 * @return the changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
