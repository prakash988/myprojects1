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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCentralAccountSystemConfigurationEO}
 * </p>
 * <p>
 * Description: Central Account System configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 08.07.2024 14:21
 */

@Entity
@Table(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCentralAccountSystemConfigurationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId centralAccountSystemConfigurationId;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE)
	private BCcSystemConfigurationEO systemConfiguration;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.ACTOR_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.ACTOR_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY.ACTOR_TYPE_NULLABLE)
	private String actorType;

	/**
	 * Constructs {@link BCcCentralAccountSystemConfigurationEO}
	 */
	public BCcCentralAccountSystemConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCentralAccountSystemConfigurationId();
	}

	/**
	 * Gets central account system configuration id
	 *
	 * @return the central account system configuration id
	 */
	public BCcDataId getCentralAccountSystemConfigurationId() {
		return centralAccountSystemConfigurationId;
	}

	/**
	 * Gets the system configuration
	 *
	 * @return the system configuration
	 */
	public BCcSystemConfigurationEO getSystemConfiguration() {
		return systemConfiguration;
	}

	/**
	 * Sets the system configuration
	 *
	 * @param aSystemConfiguration the systemConfiguration
	 */
	public void setSystemConfiguration(BCcSystemConfigurationEO aSystemConfiguration) {
		systemConfiguration = aSystemConfiguration;
	}

	/**
	 * Gets the actorType
	 *
	 * @return the actorType
	 */
	public String getActorType() {
		return actorType;
	}

	/**
	 * Sets the actorType
	 *
	 * @param aActorType the actorType
	 */
	public void setActorType(String aActorType) {
		actorType = aActorType;
	}
}
