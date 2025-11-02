package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionCustomerCategoryApprovalUserRoleEO}
 * </p>
 * <p>
 * Description: Promote action customer category approval user role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:43
 */
@Entity
@Table(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionCustomerCategoryApprovalUserRoleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PACC_APPROVAL_USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PACC_APPROVAL_USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PACC_APPROVAL_USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionCustomerCategoryApprovalUserRoleId;

	@Nullable(BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PROMOTE_ACTION_PARAMETER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PROMOTE_ACTION_PARAMETER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PROMOTE_ACTION_PARAMETER_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.PROMOTE_ACTION_PARAMETER_ID_NULLABLE)
	private BCcPromoteActionParameterEO promoteActionParameter;

	@Nullable(BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	private BCcCustomerCategoryStructureItemEO customerCategoryStructureItem;

	@Nullable(BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PACC_APPROVAL_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	/**
	 * Constructs {@link BCcPromoteActionCustomerCategoryApprovalUserRoleEO}
	 */
	public BCcPromoteActionCustomerCategoryApprovalUserRoleEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionCustomerCategoryApprovalUserRoleId();
	}

	/**
	 * Gets promoteActionCustomerCategoryApprovalUserRoleId
	 *
	 * @return promoteActionCustomerCategoryApprovalUserRoleId
	 */
	public BCcDataId getPromoteActionCustomerCategoryApprovalUserRoleId() {
		return promoteActionCustomerCategoryApprovalUserRoleId;
	}

	/**
	 * @return the promoteActionParameter
	 */
	public BCcPromoteActionParameterEO getPromoteActionParameter() {
		return promoteActionParameter;
	}

	/**
	 * @param aPromoteActionParameter the promoteActionParameter
	 */
	public void setPromoteActionParameter(BCcPromoteActionParameterEO aPromoteActionParameter) {
		promoteActionParameter = aPromoteActionParameter;
	}

	/**
	 * @return the customerCategoryStructureItem
	 */
	public BCcCustomerCategoryStructureItemEO getCustomerCategoryStructureItem() {
		return customerCategoryStructureItem;
	}

	/**
	 * @param aCustomerCategoryStructureItem the customerCategoryStructureItem
	 */
	public void setCustomerCategoryStructureItem(BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItem) {
		customerCategoryStructureItem = aCustomerCategoryStructureItem;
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
}
