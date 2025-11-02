package com.bcpraha.prj.psafs.dal.eo.extsys;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemConfigurationEO}
 * </p>
 * <p>
 * Description: External system configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 100 $
 * @date 13.10.2020 17:05:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemConfigurationEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemConfigurationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_LENGTH)
	private String externalMarketCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH)
	private String externalMandantCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH)
	private String externalMandantSubsidiaryCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_LANGUAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_LANGUAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_LANGUAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_LANGUAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_LANGUAGE_CODE_LENGTH)
	private String externalLanguageCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SERVICE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SERVICE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SERVICE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SERVICE_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SERVICE_CODE_LENGTH)
	private String externalServiceCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXTERNAL_SYSTEM_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXTERNAL_SYSTEM_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXTERNAL_SYSTEM_SUPPORTED_NULLABLE)
	private boolean isExternalSystemSupported;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_IMPORT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_IMPORT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_IMPORT_SUPPORTED_NULLABLE)
	private boolean isImportSupported;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_SUPPORTED_NULLABLE)
	private boolean isExportSupported;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_PROCESSING_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_PROCESSING_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_PROCESSING_SUPPORTED_NULLABLE)
	private boolean isExportProcessingSupported;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_LENGTH)
	private String exportFileNamePattern;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_SYSTEM_DATA_CONFIGURATION_EO.EXTERNAL_SYSTEM_CONFIGURATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalSystemDataConfigurationEO> externalSystemDataConfigurationCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcExternalSystemConfigurationEO}
	 */
	public BCcExternalSystemConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSystemConfigurationId();
	}

	/**
	 * @return the externalSystemConfigurationId
	 */
	public BCcDataId getExternalSystemConfigurationId() {
		return externalSystemConfigurationId;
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
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the externalMarketCode
	 */
	public String getExternalMarketCode() {
		return externalMarketCode;
	}

	/**
	 * @param aExternalMarketCode the externalMarketCode
	 */
	public void setExternalMarketCode(String aExternalMarketCode) {
		externalMarketCode = aExternalMarketCode;
	}

	/**
	 * @return the externalMandantCode
	 */
	public String getExternalMandantCode() {
		return externalMandantCode;
	}

	/**
	 * @param aExternalMandantCode the externalMandantCode
	 */
	public void setExternalMandantCode(String aExternalMandantCode) {
		externalMandantCode = aExternalMandantCode;
	}

	/**
	 * @return the externalMandantSubsidiaryCode
	 */
	public String getExternalMandantSubsidiaryCode() {
		return externalMandantSubsidiaryCode;
	}

	/**
	 * @param aExternalMandantSubsidiaryCode the externalMandantSubsidiaryCode
	 */
	public void setExternalMandantSubsidiaryCode(String aExternalMandantSubsidiaryCode) {
		externalMandantSubsidiaryCode = aExternalMandantSubsidiaryCode;
	}

	/**
	 * @return external language code
	 */
	public String getExternalLanguageCode() {
		return externalLanguageCode;
	}

	/**
	 * @param aExternalLanguageCode external language code
	 */
	public void setExternalLanguageCode(String aExternalLanguageCode) {
		externalLanguageCode = aExternalLanguageCode;
	}

	/**
	 * @return the externalServiceCode
	 */
	public String getExternalServiceCode() {
		return externalServiceCode;
	}

	/**
	 * @param aExternalServiceCode the externalServiceCode
	 */
	public void setExternalServiceCode(String aExternalServiceCode) {
		externalServiceCode = aExternalServiceCode;
	}

	/**
	 * @return the externalSystemSupported
	 */
	public boolean isExternalSystemSupported() {
		return isExternalSystemSupported;
	}

	/**
	 * @param aExternalSystemSupported the externalSystemSupported
	 */
	public void setExternalSystemSupported(boolean aExternalSystemSupported) {
		isExternalSystemSupported = aExternalSystemSupported;
	}

	/**
	 * @return the importSupported
	 */
	public boolean isImportSupported() {
		return isImportSupported;
	}

	/**
	 * @param aImportSupported the importSupported
	 */
	public void setImportSupported(boolean aImportSupported) {
		isImportSupported = aImportSupported;
	}

	/**
	 * @return the exportSupported
	 */
	public boolean isExportSupported() {
		return isExportSupported;
	}

	/**
	 * @param aExportSupported the exportSupported
	 */
	public void setExportSupported(boolean aExportSupported) {
		isExportSupported = aExportSupported;
	}

	/**
	 * @return is export processing supported
	 */
	public boolean isExportProcessingSupported() {
		return isExportProcessingSupported;
	}

	/**
	 * @param aExportProcessingSupported export processing supported
	 */
	public void setExportProcessingSupported(boolean aExportProcessingSupported) {
		isExportProcessingSupported = aExportProcessingSupported;
	}

	/**
	 * @return the exportFileNamePattern
	 */
	public String getExportFileNamePattern() {
		return exportFileNamePattern;
	}

	/**
	 * @param aExportFileNamePattern the exportFileNamePattern
	 */
	public void setExportFileNamePattern(String aExportFileNamePattern) {
		exportFileNamePattern = aExportFileNamePattern;
	}

	/**
	 * @return external system data configuration collection
	 */
	public Collection<BCcExternalSystemDataConfigurationEO> getExternalSystemDataConfigurationCollection() {
		return externalSystemDataConfigurationCollection;
	}
}
