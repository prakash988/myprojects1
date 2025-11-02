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
 * Title: {@link BCcSecurityActionUserRoleEO}
 * </p>
 * <p>
 * Description:Entity for SecurityActionUserRole
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author prakash_gangappa
 * @date 31-03-2023 10:33
 */
@Entity
@Table(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcSecurityActionUserRoleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId securityActionUserRoleId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.SECURITY_ACTION_ID_NULLABLE)
	private BCcSecurityActionEO securityAction;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@Nullable(BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.IS_ENABLED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.IS_ENABLED_FIELD_NAME, nullable = BCcgMetadata.DSY_SECURITY_ACTION_USER_ROLE_ENTITY.IS_ENABLED_NULLABLE)
	private boolean isEnabled;

	/**
	 * Constructs {@link BCcSecurityActionUserRoleEO}
	 */
	public BCcSecurityActionUserRoleEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return this.getSecurityActionUserRoleId();
	}

	/**
	 * @return the securityActionUserRoleId
	 */
	public BCcDataId getSecurityActionUserRoleId() {
		return securityActionUserRoleId;
	}

	/**
	 * @return the securityAction
	 */
	public BCcSecurityActionEO getSecurityAction() {
		return securityAction;
	}

	/**
	 * @param aSecurityAction the securityAction
	 */
	public void setSecurityAction(BCcSecurityActionEO aSecurityAction) {
		securityAction = aSecurityAction;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	/**
	 * @return the enabled
	 */
	public boolean isEnabled() {
		return isEnabled;
	}

	/**
	 * @param aEnabled the enabled
	 */
	public void setEnabled(boolean aEnabled) {
		isEnabled = aEnabled;
	}

}
