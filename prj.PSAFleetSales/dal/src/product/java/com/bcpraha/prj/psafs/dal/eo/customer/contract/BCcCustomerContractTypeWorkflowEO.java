package com.bcpraha.prj.psafs.dal.eo.customer.contract;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractTypeWorkflowEO}
 * </p>
 * <p>
 * Description: Customer contract type workflow EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 131 $
 * @date 30.5.2018 17:42:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractTypeWorkflowEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_WORKFLOW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_WORKFLOW_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_WORKFLOW_ID_NULLABLE, unique = true)
	private BCcDataId customerContractTypeUserRoleId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	private BCcCustomerContractTypeEO customerContractType;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_STATE_NULLABLE)
	@Type(type = BCcCustomerContractStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_STATE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.CONTRACT_STATE_NULLABLE)
	private BCnCustomerContractState contractState;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.IS_ONLY_ONE_YEAR_CONTRACT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.IS_ONLY_ONE_YEAR_CONTRACT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_WORKFLOW_ENTITY.IS_ONLY_ONE_YEAR_CONTRACT_NULLABLE)
	private boolean isOnlyOneYearContract;

	/**
	 * Constructs {@link BCcCustomerContractTypeWorkflowEO}
	 */
	public BCcCustomerContractTypeWorkflowEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractTypeUserRoleId();
	}

	/**
	 * @return the customerContractTypeUserRoleId
	 */
	public BCcDataId getCustomerContractTypeUserRoleId() {
		return customerContractTypeUserRoleId;
	}

	/**
	 * @return the customerContractType
	 */
	public BCcCustomerContractTypeEO getCustomerContractType() {
		return customerContractType;
	}

	/**
	 * @param aCustomerContractType the customerContractType to set
	 */
	public void setCustomerContractType(BCcCustomerContractTypeEO aCustomerContractType) {
		customerContractType = aCustomerContractType;
	}

	/**
	 * @return the contract state
	 */
	public BCnCustomerContractState getContractState() {
		return contractState;
	}

	/**
	 * @param aContractState the contract state
	 */
	public void setContractState(BCnCustomerContractState aContractState) {
		contractState = aContractState;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	/**
	 * @return the only one year contract flag
	 */
	public boolean isOnlyOneYearContract() {
		return isOnlyOneYearContract;
	}

	/**
	 * @param aOnlyOneYearContract the only one year contract flag
	 */
	public void setOnlyOneYearContract(boolean aOnlyOneYearContract) {
		isOnlyOneYearContract = aOnlyOneYearContract;
	}
}
