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
 * Title: {@link BCcSecurityActionEO}
 * </p>
 * <p>
 * Description:Entity for SecurityActionEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author prakash_gangappa
 * @date 31-03-2023 10:32
 */
@Entity
@Table(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcSecurityActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId securityActionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.APPLICATION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.APPLICATION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.APPLICATION_VERSION_ID_NULLABLE)
	private BCcApplicationVersionEO applicationVersion;

	@Nullable(BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CLASS_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CLASS_LENGTH)
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CLASS_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CLASS_NULLABLE, length = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CLASS_LENGTH)
	private String securityActionClass;

	@Nullable(BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CODE_NULLABLE, length = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_CODE_LENGTH)
	private String securityActionCode;

	@Nullable(BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_NAME_NULLABLE, length = BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.SECURITY_ACTION_NAME_LENGTH)
	private String securityActionName;

	/**
	 * Constructs {@link BCcSecurityActionEO}
	 */
	public BCcSecurityActionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return this.getSecurityActionId();
	}

	/**
	 * @return the securityActionId
	 */
	public BCcDataId getSecurityActionId() {
		return securityActionId;
	}

	/**
	 * @return the applicationVersion
	 */
	public BCcApplicationVersionEO getApplicationVersion() {
		return applicationVersion;
	}

	/**
	 * @param aApplicationVersion the applicationVersion
	 */
	public void setApplicationVersion(BCcApplicationVersionEO aApplicationVersion) {
		applicationVersion = aApplicationVersion;
	}

	/**
	 * @return the securityActionClass
	 */
	public String getSecurityActionClass() {
		return securityActionClass;
	}

	/**
	 * @param aSecurityActionClass the securityActionClass
	 */
	public void setSecurityActionClass(String aSecurityActionClass) {
		securityActionClass = aSecurityActionClass;
	}

	/**
	 * @return the securityActionCode
	 */
	public String getSecurityActionCode() {
		return securityActionCode;
	}

	/**
	 * @param aSecurityActionCode the securityActionCode
	 */
	public void setSecurityActionCode(String aSecurityActionCode) {
		securityActionCode = aSecurityActionCode;
	}

	/**
	 * @return the securityActionName
	 */
	public String getSecurityActionName() {
		return securityActionName;
	}

	/**
	 * @param aSecurityActionName the securityActionName
	 */
	public void setSecurityActionName(String aSecurityActionName) {
		securityActionName = aSecurityActionName;
	}
}
