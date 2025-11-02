package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelSetForGridEO}
 * </p>
 * <p>
 * Description: Car model set for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/21/2023 2:20 PM
 */
@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelSetForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelSetId;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcPlanningInstrumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.PLANNING_INSTRUMENT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPlanningInstrumentType planningInstrumentType;

	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataSourceType dataSourceType;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isUsed;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getCarModelSetId();
	}

	/**
	 * @return the carModelSetId
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the planningInstrumentType
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the used
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

}
