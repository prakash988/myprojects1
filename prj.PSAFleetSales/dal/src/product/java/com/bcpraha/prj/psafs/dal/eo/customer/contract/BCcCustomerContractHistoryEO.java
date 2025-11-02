package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractExtensionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractHistoryEO}
 * </p>
 * <p>
 * Description: Customer contract history EO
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
 * @version $Rev: 269 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId customerContractHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO customerContract;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	private BCcCustomerContractTypeEO contractType;

	@Column(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_USAGE_TYPE_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_USAGE_TYPE_LENGTH)
	private String contractUsageType;
	
	@Type(type = BCcCustomerContractStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_LENGTH)
	private BCnCustomerContractState contractState;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO contractStateChangedBy;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_AT_NULLABLE)
	private Date contractStateChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.RESPONSIBLE_USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO responsibleUserRoleDefinition;

	@Column(name = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.NEW_CONTRACT_NOT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.NEW_CONTRACT_NOT_REQUIRED_NULLABLE)
	private boolean newContractNotRequired;

	/*
	 * There is the type Object because of error in the
	 * org.hibernate.cfg.annotations.SimpleValueBinder.setType(XProperty, XClass).
	 * https://hibernate.onjira.com/browse/HHH-6347
	 */
	@Type(type = BCcCustomerContractExtensionTypeEnumUserType.PATH)
	@Formula("(select dbo.resolveContractExtensionType((select c." + BCcgMetadata.DCU_CONTRACT_ENTITY.FOLLOW_UP_CONTRACT_ID_FIELD_NAME
			+ " from " + BCcgMetadata.DCU_CONTRACT_ENTITY.ENTITY_NAME + " c where c." + BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_FIELD_NAME + " = " + BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_ID_FIELD_NAME + " ),"
			+ BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_FIELD_NAME + ", "
			+ BCcgMetadata.DCU_CONTRACT_HISTORY_ENTITY.NEW_CONTRACT_NOT_REQUIRED_FIELD_NAME + "))")
	private Object contractExtensionType;

	/**
	 * Constructs {@link BCcCustomerContractHistoryEO}
	 */
	public BCcCustomerContractHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractHistoryId();
	}

	/**
	 * @return the customerContractHistoryId
	 */
	public BCcDataId getCustomerContractHistoryId() {
		return customerContractHistoryId;
	}

	/**
	 * @return the customerContract
	 */
	public BCcCustomerContractEO getCustomerContract() {
		return customerContract;
	}

	/**
	 * @param aCustomerContract the customerContract to set
	 */
	public void setCustomerContract(BCcCustomerContractEO aCustomerContract) {
		customerContract = aCustomerContract;
	}

	/**
	 * @return the contractType
	 */
	public BCcCustomerContractTypeEO getContractType() {
		return contractType;
	}

	/**
	 * @param aContractType the contractType to set
	 */
	public void setContractType(BCcCustomerContractTypeEO aContractType) {
		contractType = aContractType;
	}

	/**
	 * @return the contractUsageType
	 */
	public String getContractUsageType() {
		return contractUsageType;
	}

	/**
	 * @param aContractUsageType the contractUsageType to set
	 */
	public void setContractUsageType(String aContractUsageType) {
		contractUsageType = aContractUsageType;
	}

	/**
	 * @return the contractState
	 */
	public BCnCustomerContractState getContractState() {
		return contractState;
	}

	/**
	 * @param aContractState the contractState to set
	 */
	public void setContractState(BCnCustomerContractState aContractState) {
		contractState = aContractState;
	}

	/**
	 * @return the contractStateChangedBy
	 */
	public BCcUserEO getContractStateChangedBy() {
		return contractStateChangedBy;
	}

	/**
	 * @param aContractStateChangedBy the contractStateChangedBy to set
	 */
	public void setContractStateChangedBy(BCcUserEO aContractStateChangedBy) {
		contractStateChangedBy = aContractStateChangedBy;
	}

	/**
	 * @return the contractStateChangedAt
	 */
	public Date getContractStateChangedAt() {
		return contractStateChangedAt;
	}

	/**
	 * @param aContractStateChangedAt the contractStateChangedAt to set
	 */
	public void setContractStateChangedAt(Date aContractStateChangedAt) {
		contractStateChangedAt = aContractStateChangedAt;
	}

	/**
	 * @return the responsibleUserRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getResponsibleUserRoleDefinition() {
		return responsibleUserRoleDefinition;
	}

	/**
	 * @param aResponsibleUserRoleDefinition the responsibleUserRoleDefinition to set
	 */
	public void setResponsibleUserRoleDefinition(BCcUserRoleDefinitionEO aResponsibleUserRoleDefinition) {
		responsibleUserRoleDefinition = aResponsibleUserRoleDefinition;
	}

	/**
	 * @return the newContractNotRequired
	 */
	public boolean isNewContractNotRequired() {
		return newContractNotRequired;
	}

	/**
	 * @param aNewContractNotRequired the newContractNotRequired to set
	 */
	public void setNewContractNotRequired(boolean aNewContractNotRequired) {
		newContractNotRequired = aNewContractNotRequired;
	}

	/**
	 * @return contract extension type
	 */
	public BCnCustomerContractExtensionType getContractExtensionType() {
		return (BCnCustomerContractExtensionType) contractExtensionType;
	}

}
