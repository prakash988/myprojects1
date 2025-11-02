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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractSpecialBonusEO}
 * </p>
 * <p>
 * Description: Customer contract special bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 30.12.2015 15:13:58
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractSpecialBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_SPECIAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_SPECIAL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId customerContractSpecialBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	private BCcCustomerContractPeriodEO customerContractPeriod;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE)
	private BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonus;

	@Nullable(BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_NULLABLE)
	private boolean isAvailable;

	/**
	 * Constructs {@link BCcCustomerContractSpecialBonusEO}
	 */
	public BCcCustomerContractSpecialBonusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractSpecialBonusId();
	}

	/**
	 * @return the customerContractSpecialBonusId
	 */
	public BCcDataId getCustomerContractSpecialBonusId() {
		return customerContractSpecialBonusId;
	}

	/**
	 * @return the customerContractPeriod
	 */
	public BCcCustomerContractPeriodEO getCustomerContractPeriod() {
		return customerContractPeriod;
	}

	/**
	 * @param aCustomerContractPeriod the customerContractPeriod to set
	 */
	public void setCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriod) {
		customerContractPeriod = aCustomerContractPeriod;
	}

	/**
	 * @return the customerContractConditionSpecialBonus
	 */
	public BCcCustomerContractConditionSpecialBonusEO getCustomerContractConditionSpecialBonus() {
		return customerContractConditionSpecialBonus;
	}

	/**
	 * @param aCustomerContractConditionSpecialBonus the customerContractConditionSpecialBonus to set
	 */
	public void setCustomerContractConditionSpecialBonus(BCcCustomerContractConditionSpecialBonusEO aCustomerContractConditionSpecialBonus) {
		customerContractConditionSpecialBonus = aCustomerContractConditionSpecialBonus;
	}

	/**
	 * @return the isAvailable
	 */
	public boolean isAvailable() {
		return isAvailable;
	}

	/**
	 * @param aIsAvailable the isAvailable to set
	 */
	public void setAvailable(boolean aIsAvailable) {
		isAvailable = aIsAvailable;
	}

}
