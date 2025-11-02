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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcExternalProtocolCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalProtocolCarModelEO}
 * </p>
 * <p>
 * Description: External protocol dealer access EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:09
 */
@Entity
@Table(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalProtocolCarModelEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalProtocolCarModelLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId externalProtocolCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_TYPE_NULLABLE)
	@Type(type = BCcExternalProtocolCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_PROTOCOL_CAR_MODEL_TYPE_NULLABLE)
	private BCnExternalProtocolCarModelType externalProtocolCarModelType;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalProtocolCarModelLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_CAR_MODEL_LOG_EO.EXTERNAL_PROTOCOL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolCarModelLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcExternalProtocolCarModelEO}
	 */
	public BCcExternalProtocolCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalProtocolCarModelId();
	}

	/**
	 * @return the externalProtocolCarModelId
	 */
	public BCcDataId getExternalProtocolCarModelId() {
		return externalProtocolCarModelId;
	}

	/**
	 * @return the protocolCarModel
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * @param aProtocolCarModel the protocolCarModel to set
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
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
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	@Override
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the externalProtocolCarModelType
	 */
	public BCnExternalProtocolCarModelType getExternalProtocolCarModelType() {
		return externalProtocolCarModelType;
	}

	/**
	 * @param aExternalProtocolCarModelType the externalProtocolCarModelType
	 */
	public void setExternalProtocolCarModelType(BCnExternalProtocolCarModelType aExternalProtocolCarModelType) {
		externalProtocolCarModelType = aExternalProtocolCarModelType;
	}

	/**
	 * @return the externalDataIdent
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * @param aExternalDataIdent the externalDataIdent
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * @return the externalDataChangedAt
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * @param aExternalDataChangedAt the externalDataChangedAt
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	/**
	 * @return the exportRequired
	 */
	public boolean isExportRequired() {
		return isExportRequired;
	}

	/**
	 * @param aExportRequired the exportRequired
	 */
	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	/**
	 * @return the lastExternalExportLog
	 */
	public BCcExternalProtocolCarModelLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * @param aLastExternalExportLog the lastExternalExportLog
	 */
	public void setLastExternalExportLog(BCcExternalProtocolCarModelLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	/**
	 * @return the externalLogCollection
	 */
	public Collection<BCcExternalProtocolCarModelLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
