package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelSetEO}
 * </p>
 * <p>
 * Description: car model set
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 2:27 PM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelSetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE, unique = true)
	private BCcDataId carModelSetId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	@Type(type = BCcPlanningInstrumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_LENGTH)
	private BCnPlanningInstrumentType planningInstrumentType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.DATA_SOURCE_TYPE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.DATA_SOURCE_TYPE_LENGTH)
	private BCnDataSourceType dataSourceType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE)
	private Boolean active;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_CONTEXT_EO.CAR_MODEL_SET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelContextEO> carModelContextCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarModelSetEO}
	 */
	public BCcCarModelSetEO() {
	}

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
	 * @param aYear the year to set
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the planningInstrumentType
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	/**
	 * @param aPlanningInstrumentType the planningInstrumentType to set
	 */
	public void setPlanningInstrumentType(BCnPlanningInstrumentType aPlanningInstrumentType) {
		planningInstrumentType = aPlanningInstrumentType;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @param aDataSourceType the dataSourceType to set
	 */
	public void setDataSourceType(BCnDataSourceType aDataSourceType) {
		dataSourceType = aDataSourceType;
	}

	/**
	 * @return the active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return car model context collection
	 */
	public Collection<BCcCarModelContextEO> getCarModelContextCollection() {
		return carModelContextCollection;
	}
}
