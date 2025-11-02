package com.bcpraha.prj.psafs.dal.eo.protocol;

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
 * Title: {@link BCcExternalProtocolAccountingDefinitionLogEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 10:12
 */
@Entity
@Table(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalProtocolAccountingDefinitionLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalProtocolAccountingDefinitionLogId;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	private BCcExternalProtocolAccountingDefinitionEO externalProtocolAccountingDefinition;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	/**
	 * {@link BCcExternalProtocolAccountingDefinitionLogEO}
	 */
	public BCcExternalProtocolAccountingDefinitionLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalProtocolAccountingDefinitionLogId();
	}

	/**
	 * Gets external protocol accounting definition log id.
	 *
	 * @return the external protocol accounting definition log id
	 */
	public BCcDataId getExternalProtocolAccountingDefinitionLogId() {
		return externalProtocolAccountingDefinitionLogId;
	}

	/**
	 * Gets external protocol accounting definition.
	 *
	 * @return the external protocol accounting definition
	 */
	public BCcExternalProtocolAccountingDefinitionEO getExternalProtocolAccountingDefinition() {
		return externalProtocolAccountingDefinition;
	}

	/**
	 * Sets external protocol accounting definition.
	 *
	 * @param aExternalProtocolAccountingDefinition the external protocol accounting definition
	 */
	public void setExternalProtocolAccountingDefinition(BCcExternalProtocolAccountingDefinitionEO aExternalProtocolAccountingDefinition) {
		externalProtocolAccountingDefinition = aExternalProtocolAccountingDefinition;
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * Sets external system log.
	 *
	 * @param aExternalSystemLog the external system log
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}
}