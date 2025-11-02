package com.bcpraha.prj.sdbp.dal.eo.car;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarLogEO}
 * </p>
 * <p>
 * Description: The external car log entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/27/2021 7:52 AM
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarLogEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalCarLogId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LOG_ENTITY.EXTERNAL_CAR_ID_NULLABLE)
	private BCcExternalCarEO externalCar;

	/**
	 * Constructs {@link BCcExternalCarLogEO}
	 */
	public BCcExternalCarLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarLogId();
	}

	/**
	 * @return the externalCarLogId
	 */
	public BCcDataId getExternalCarLogId() {
		return externalCarLogId;
	}

	/**
	 * @return the externalSystemLog
	 */
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * @param aExternalSystemLog the externalSystemLog to set
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}

	/**
	 * @return the externalCar
	 */
	public BCcExternalCarEO getExternalCar() {
		return externalCar;
	}

	/**
	 * @param aExternalCar the externalCar to set
	 */
	public void setExternalCar(BCcExternalCarEO aExternalCar) {
		externalCar = aExternalCar;
	}
}
