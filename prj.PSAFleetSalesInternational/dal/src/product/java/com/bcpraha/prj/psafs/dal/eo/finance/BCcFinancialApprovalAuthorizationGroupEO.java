package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationGroupTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationGroupEO}
 * </p>
 * <p>
 * Description: financial approval authorization group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 14:05
 */
@Entity
@Table(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationGroupId;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_NULLABLE, length = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_LENGTH, insertable = false, updatable = false)
	private String authorizationGroupName;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationGroupTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_TYPE_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_TYPE_NULLABLE)
	private BCnFinancialApprovalAuthorizationGroupType authorizationGroupType;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationGroupEO}
	 */
	public BCcFinancialApprovalAuthorizationGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationGroupId();
	}

	/**
	 * Gets financial approval authorization group id.
	 *
	 * @return the financialApprovalAuthorizationGroupId
	 */
	public BCcDataId getFinancialApprovalAuthorizationGroupId() {
		return financialApprovalAuthorizationGroupId;
	}

	/**
	 * Gets authorization group name.
	 *
	 * @return authorization group name
	 */
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * Sets authorization group name.
	 *
	 * @param aAuthorizationGroupName authorization group name
	 */
	public void setAuthorizationGroupName(String aAuthorizationGroupName) {
		authorizationGroupName = aAuthorizationGroupName;
	}

	/**
	 * @return the authorizationGroupType
	 */
	public BCnFinancialApprovalAuthorizationGroupType getAuthorizationGroupType() {
		return authorizationGroupType;
	}

	/**
	 * @param aAuthorizationGroupType the authorizationGroupType
	 */
	public void setAuthorizationGroupType(BCnFinancialApprovalAuthorizationGroupType aAuthorizationGroupType) {
		authorizationGroupType = aAuthorizationGroupType;
	}

	/**
	 * Gets authorization level.
	 *
	 * @return the authorization level
	 */
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	/**
	 * Sets authorization level.
	 *
	 * @param aAuthorizationLevel the authorization level
	 */
	public void setAuthorizationLevel(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		authorizationLevel = aAuthorizationLevel;
	}

	/**
	 * Gets user role definition.
	 *
	 * @return user definition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * Sets user role definition.
	 *
	 * @param aUserRoleDefinition user definition
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}
}
