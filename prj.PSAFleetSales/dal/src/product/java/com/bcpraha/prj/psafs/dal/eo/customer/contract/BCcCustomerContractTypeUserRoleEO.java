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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractTypeUserRoleEO}
 * </p>
 * <p>
 * Description: Customer contract type user role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 131 $
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractTypeUserRoleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId customerContractTypeUserRoleId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	private BCcCustomerContractTypeEO customerContractType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;
	
	/**
	 * Constructs {@link BCcCustomerContractTypeUserRoleEO}
	 */
	public BCcCustomerContractTypeUserRoleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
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

	

}
