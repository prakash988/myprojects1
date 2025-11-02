package com.bcpraha.prj.psafs.dal.eo.system;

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
 * Title: {@link BCcExternalSalesAreaLogEO}
 * </p>
 * <p>
 * Description: External sales area log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:06
 */
@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSalesAreaLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalSalesAreaLogId;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SALES_AREA_ID_NULLABLE)
	private BCcExternalSalesAreaEO externalSalesArea;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_SALES_AREA_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaLogEO}
	 */
	public BCcExternalSalesAreaLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSalesAreaLogId();
	}

	/**
	 * @return the externalSalesAreaLogId
	 */
	public BCcDataId getExternalSalesAreaLogId() {
		return externalSalesAreaLogId;
	}

	/**
	 * @return the externalSalesArea
	 */
	public BCcExternalSalesAreaEO getExternalSalesArea() {
		return externalSalesArea;
	}

	/**
	 * @param aExternalSalesArea the externalSalesArea
	 */
	public void setExternalSalesArea(BCcExternalSalesAreaEO aExternalSalesArea) {
		externalSalesArea = aExternalSalesArea;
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
