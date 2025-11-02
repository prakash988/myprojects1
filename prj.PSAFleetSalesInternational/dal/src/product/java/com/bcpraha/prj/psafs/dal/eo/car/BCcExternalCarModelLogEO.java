package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelLogEO}
 * </p>
 * <p>
 * Description: External car model log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2020 11:07
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelLogId;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE)
	private BCcExternalCarModelEO externalCarModel;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelLogEO}
	 */
	public BCcExternalCarModelLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelLogId();
	}

	/**
	 * @return the externalCarModelLogId
	 */
	public BCcDataId getExternalCarModelLogId() {
		return externalCarModelLogId;
	}

	/**
	 * @return the externalCarModel
	 */
	public BCcExternalCarModelEO getExternalCarModel() {
		return externalCarModel;
	}

	/**
	 * @param aExternalCarModel the externalCarModel
	 */
	public void setExternalCarModel(BCcExternalCarModelEO aExternalCarModel) {
		externalCarModel = aExternalCarModel;
	}

	/**
	 * @return the externalSystemLog
	 */
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * @param aExternalSystemLog the externalSystemLog
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}
}
