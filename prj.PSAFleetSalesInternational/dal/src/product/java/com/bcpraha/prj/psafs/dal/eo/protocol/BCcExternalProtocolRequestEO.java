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
 * Title: {@link BCcExternalProtocolRequestEO}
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
 * @date 25.05.2023 14:34
 */
@Entity
@Table(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalProtocolRequestEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalProtocolRequestLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_PROTOCOL_REQUEST_ID_NULLABLE, unique = true)
	private BCcDataId externalProtocolRequestId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalProtocolRequestLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_REQUEST_LOG_EO.EXTERNAL_PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolRequestLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * {@link BCcExternalProtocolRequestEO}
	 */
	public BCcExternalProtocolRequestEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalProtocolRequestId();
	}

	/**
	 * Gets external protocol request id.
	 *
	 * @return the external protocol request id
	 */
	public BCcDataId getExternalProtocolRequestId() {
		return externalProtocolRequestId;
	}

	/**
	 * Gets protocol request.
	 *
	 * @return the protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * Sets protocol request.
	 *
	 * @param aProtocolRequest the  protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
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
	 * @param aExternalDataIdent the  external data ident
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
	 * @param aExternalDataChangedAt the  external data changed at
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
	public BCcExternalProtocolRequestLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	@Override
	public void setLastExternalExportLog(BCcExternalProtocolRequestLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	@Override
	public Collection<BCcExternalProtocolRequestLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
