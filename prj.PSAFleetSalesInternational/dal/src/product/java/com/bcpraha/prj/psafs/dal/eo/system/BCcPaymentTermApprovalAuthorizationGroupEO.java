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
 * Title: {@link BCcPaymentTermApprovalAuthorizationGroupEO}
 * </p>
 * <p>
 * Description: Payment term approval authorization group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.04.2023 13:14
 */
@Entity
@Table(name = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermApprovalAuthorizationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermApprovalAuthorizationGroupId;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_NULLABLE, length = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.AUTHORIZATION_GROUP_NAME_LENGTH, insertable = false, updatable = false)
	private String authorizationGroupName;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	/**
	 * {@link BCcPaymentTermApprovalAuthorizationGroupEO}
	 */
	public BCcPaymentTermApprovalAuthorizationGroupEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermApprovalAuthorizationGroupId();
	}

	/**
	 * Gets payment term approval authorization group id.
	 *
	 * @return the payment term approval authorization group id
	 */
	public BCcDataId getPaymentTermApprovalAuthorizationGroupId() {
		return paymentTermApprovalAuthorizationGroupId;
	}

	/**
	 * Gets authorization group name.
	 *
	 * @return the authorization group name
	 */
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * Sets authorization group name.
	 *
	 * @param aAuthorizationGroupName the authorization group name
	 */
	public void setAuthorizationGroupName(String aAuthorizationGroupName) {
		authorizationGroupName = aAuthorizationGroupName;
	}

	/**
	 * Gets user role definition.
	 *
	 * @return the user role definition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * Sets user role definition.
	 *
	 * @param aUserRoleDefinition the user role definition
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}
}
