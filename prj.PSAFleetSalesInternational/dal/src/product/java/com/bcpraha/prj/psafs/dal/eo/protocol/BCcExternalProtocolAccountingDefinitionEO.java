package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalProtocolAccountingDefinitionEO}
 * </p>
 * <p>
 * Description: External protocol acconting definition log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 10:08
 */
@Entity
@Table(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalProtocolAccountingDefinitionEO
		extends BCcCommonPersistentEO implements BCiExternalSystemExportableDataEO<BCcExternalProtocolAccountingDefinitionLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE, unique = true)
	private BCcDataId externalProtocolAccountingDefinitionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	private BCcProtocolAccountingDefinitionEO protocolAccountingDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalProtocolAccountingDefinitionLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_EO.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolAccountingDefinitionLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * {@link BCcExternalProtocolAccountingDefinitionEO}
	 */
	public BCcExternalProtocolAccountingDefinitionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalProtocolAccountingDefinitionId();
	}

	/**
	 * Gets external protocol accounting definition id.
	 *
	 * @return the external protocol accounting definition id
	 */
	public BCcDataId getExternalProtocolAccountingDefinitionId() {
		return externalProtocolAccountingDefinitionId;
	}

	/**
	 * Gets protocol accounting definition.
	 *
	 * @return the protocol accounting definition
	 */
	public BCcProtocolAccountingDefinitionEO getProtocolAccountingDefinition() {
		return protocolAccountingDefinition;
	}

	/**
	 * Sets protocol accounting definition.
	 *
	 * @param aProtocolAccountingDefinition the protocol accounting definition
	 */
	public void setProtocolAccountingDefinition(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinition) {
		protocolAccountingDefinition = aProtocolAccountingDefinition;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	@Override
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	@Override
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets external data ident.
	 *
	 * @return the external data ident
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * Sets external data ident.
	 *
	 * @param aExternalDataIdent the external data ident
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * Gets external data changed at.
	 *
	 * @return the external data changed at
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * Sets external data changed at.
	 *
	 * @param aExternalDataChangedAt the external data changed at
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	@Override
	public boolean isExportRequired() {
		return isExportRequired;
	}

	@Override
	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	@Override
	public BCcExternalProtocolAccountingDefinitionLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * Sets last external export log.
	 *
	 * @param aLastExternalExportLog the last external export log
	 */
	public void setLastExternalExportLog(BCcExternalProtocolAccountingDefinitionLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	@Override
	public Collection<BCcExternalProtocolAccountingDefinitionLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
