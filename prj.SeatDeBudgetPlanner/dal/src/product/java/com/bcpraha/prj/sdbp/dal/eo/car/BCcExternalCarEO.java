package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarEO}
 * </p>
 * <p>
 * Description: The external car entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/27/2021 7:50 AM
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_NULLABLE, unique = true)
	private BCcDataId externalCarId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE, insertable = false, updatable = false)
	private BCcDataId externalSystemId;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_CHANGED_AT_NULLABLE)
	private Date externalCarChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.LAST_EXTERNAL_CAR_IMPORT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.LAST_EXTERNAL_CAR_IMPORT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.LAST_EXTERNAL_CAR_IMPORT_ID_NULLABLE)
	private BCcExternalCarLogEO lastExternalCarImport;

	/**
	 * Constructs {@link BCcExternalCarEO}
	 */
	public BCcExternalCarEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarId();
	}

	/**
	 * @return the externalCarId
	 */
	public BCcDataId getExternalCarId() {
		return externalCarId;
	}

	/**
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * @param aCar the car to set
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
		externalSystemId = externalSystem == null ? null : externalSystem.getExternalSystemId();
	}

	/**
	 * @return the identifier of the external system
	 */
	public BCcDataId getExternalSystemId() {
		return externalSystemId;
	}

	/**
	 * @return the externalCarChangedAt
	 */
	public Date getExternalCarChangedAt() {
		return externalCarChangedAt;
	}

	/**
	 * @param aExternalCarChangedAt the externalCarChangedAt to set
	 */
	public void setExternalCarChangedAt(Date aExternalCarChangedAt) {
		externalCarChangedAt = aExternalCarChangedAt;
	}

	/**
	 * @return the lastExternalCarImport
	 */
	public BCcExternalCarLogEO getLastExternalCarImport() {
		return lastExternalCarImport;
	}

	/**
	 * @param aLastExternalCarImport the lastExternalCarImport to set
	 */
	public void setLastExternalCarImport(BCcExternalCarLogEO aLastExternalCarImport) {
		lastExternalCarImport = aLastExternalCarImport;
	}
}
