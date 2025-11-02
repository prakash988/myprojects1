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
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterDiscriminatorEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterForGridEO}
 * </p>
 * <p>
 * Description: the correction planning parameter for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/19/2021 12:53 PM
 */
@Entity
@Table(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCorrectionPlanningParameterForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME)
	private BCcDataId correctionPlanningParameterId;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CORRECTION_PLANNING_PARAM_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String correctionPlanningParameterCode;

	@Type(type = BCcPlanningParameterDiscriminatorEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME)
	private BCnPlanningParameterDiscriminator parameterDiscriminator;

	@Type(type = BCcPlanningParameterTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.PLANNING_PARAMETER_TYPE_FIELD_NAME)
	private BCnPlanningParameterType parameterType;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.DISCRIMINATOR_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String discriminatorCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CORRECTION_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer correctionInDays;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.IS_IN_EFFECT_FIELD_NAME, insertable = false, updatable = false)
	private boolean inEffect;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CORRECTION_PP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterId();
	}

	/**
	 * Gets correction planning parameter id
	 *
	 * @return the correction planning parameter id
	 */
	public BCcDataId getCorrectionPlanningParameterId() {
		return correctionPlanningParameterId;
	}

	/**
	 * Gets correction planning parameter code
	 *
	 * @return the correction planning parameter code
	 */
	public String getCorrectionPlanningParameterCode() {
		return correctionPlanningParameterCode;
	}

	/**
	 * Gets parameter discriminator
	 *
	 * @return the parameter discriminator
	 */
	public BCnPlanningParameterDiscriminator getParameterDiscriminator() {
		return parameterDiscriminator;
	}

	/**
	 * Gets parameter type
	 *
	 * @return the parameter type
	 */
	public BCnPlanningParameterType getParameterType() {
		return parameterType;
	}

	/**
	 * Gets discriminator codes
	 *
	 * @return the discriminator codes
	 */
	public String getDiscriminatorCodes() {
		return discriminatorCodes;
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
	 * Gets correction in days
	 *
	 * @return the correction in days
	 */
	public Integer getCorrectionInDays() {
		return correctionInDays;
	}

	/**
	 * Is active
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
		return inEffect;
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
