package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcExternalCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelEO}
 * </p>
 * <p>
 * Description: External car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2020 18:00
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelEO extends BCcCommonPersistentEO implements BCiExternalSystemExportableDataEO<BCcExternalCarModelLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;
	
	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_TYPE_NULLABLE)
	@Type(type = BCcExternalCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_CAR_MODEL_TYPE_NULLABLE)
	private BCnExternalCarModelType externalCarModelType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalCarModelLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CAR_MODEL_LOG_EO.EXTERNAL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCarModelLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO}
	 */
	public BCcExternalCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelId();
	}

	/**
	 * @return the externalCarModelId
	 */
	public BCcDataId getExternalCarModelId() {
		return externalCarModelId;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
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
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the externalCarModelType
	 */
	public BCnExternalCarModelType getExternalCarModelType() {
		return externalCarModelType;
	}

	/**
	 * @param aExternalCarModelType the externalCarModelType
	 */
	public void setExternalCarModelType(BCnExternalCarModelType aExternalCarModelType) {
		externalCarModelType = aExternalCarModelType;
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
	public BCcExternalCarModelLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * @param aLastExternalExportLog the lastExternalExportLog
	 */
	public void setLastExternalExportLog(BCcExternalCarModelLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	/**
	 * @return the externalLogCollection
	 */
	public Collection<BCcExternalCarModelLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}