package com.bcpraha.prj.psafs.dal.eo.extsys;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemDataConfigurationEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.08.2024 13:22
 */
@Entity
@Table(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemDataConfigurationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_DATA_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_DATA_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_DATA_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemDataConfigurationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_DATA_CONFIGURATION_ID_NULLABLE)
	private BCcExternalSystemConfigurationEO externalSystemConfiguration;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.DATA_CONTEXT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.DATA_CONTEXT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.DATA_CONTEXT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.DATA_CONTEXT_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.DATA_CONTEXT_CODE_LENGTH)
	private String dataContextCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH)
	private String externalMandantCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH)
	private String externalMandantSubsidiaryCode;

	/**
	 * {@link BCcExternalSystemDataConfigurationEO}
	 */
	public BCcExternalSystemDataConfigurationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSystemDataConfigurationId();
	}

	/**
	 * @return external system data configuration id
	 */
	public BCcDataId getExternalSystemDataConfigurationId() {
		return externalSystemDataConfigurationId;
	}

	/**
	 * Gets external system configuration.
	 *
	 * @return the external system configuration
	 */
	public BCcExternalSystemConfigurationEO getExternalSystemConfiguration() {
		return externalSystemConfiguration;
	}

	/**
	 * Sets external system configuration.
	 *
	 * @param aExternalSystemConfiguration the external system configuration
	 */
	public void setExternalSystemConfiguration(BCcExternalSystemConfigurationEO aExternalSystemConfiguration) {
		externalSystemConfiguration = aExternalSystemConfiguration;
	}

	/**
	 * Gets data context code.
	 *
	 * @return the data context code
	 */
	public String getDataContextCode() {
		return dataContextCode;
	}

	/**
	 * Sets data context code.
	 *
	 * @param aDataContextCode the data context code
	 */
	public void setDataContextCode(String aDataContextCode) {
		dataContextCode = aDataContextCode;
	}

	/**
	 * Gets external mandant code.
	 *
	 * @return the external mandant code
	 */
	public String getExternalMandantCode() {
		return externalMandantCode;
	}

	/**
	 * Sets external mandant code.
	 *
	 * @param aExternalMandantCode the external mandant code
	 */
	public void setExternalMandantCode(String aExternalMandantCode) {
		externalMandantCode = aExternalMandantCode;
	}

	/**
	 * Gets external mandant subsidiary code.
	 *
	 * @return the external mandant subsidiary code
	 */
	public String getExternalMandantSubsidiaryCode() {
		return externalMandantSubsidiaryCode;
	}

	/**
	 * Sets external mandant subsidiary code.
	 *
	 * @param aExternalMandantSubsidiaryCode the external mandant subsidiary code
	 */
	public void setExternalMandantSubsidiaryCode(String aExternalMandantSubsidiaryCode) {
		externalMandantSubsidiaryCode = aExternalMandantSubsidiaryCode;
	}
}
