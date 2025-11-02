package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.math.BigDecimal;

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
 * Title: {@link BCcCustomerContractConditionCarModelBonusEO}
 * </p>
 * <p>
 * Description: Customer contract condition car model bonus EO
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
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractConditionCarModelBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId customerContractConditionCarModelBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcCustomerContractConditionCarModelEO customerContractConditionCarModel;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_FROM_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_FROM_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_FROM_NULLABLE)
	private BigDecimal dependentValueFrom;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_TO_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_TO_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.DEPENDENT_VALUE_TO_NULLABLE)
	private BigDecimal dependentValueTo;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.BONUS_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_NULLABLE)
	private BigDecimal actionBonus;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	/**
	 * Constructs {@link BCcCustomerContractConditionCarModelBonusEO}
	 */
	public BCcCustomerContractConditionCarModelBonusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionCarModelBonusId();
	}

	/**
	 * @return the customerContractConditionCarModelBonusId
	 */
	public BCcDataId getCustomerContractConditionCarModelBonusId() {
		return customerContractConditionCarModelBonusId;
	}

	/**
	 * @return the customerContractConditionCarModel
	 */
	public BCcCustomerContractConditionCarModelEO getCustomerContractConditionCarModel() {
		return customerContractConditionCarModel;
	}

	/**
	 * @param aCustomerContractConditionCarModel the customerContractConditionCarModel to set
	 */
	public void setCustomerContractConditionCarModel(BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModel) {
		customerContractConditionCarModel = aCustomerContractConditionCarModel;
	}

	/**
	 * @return the dependentValueFrom
	 */
	public BigDecimal getDependentValueFrom() {
		return dependentValueFrom;
	}

	/**
	 * @param aDependentValueFrom the dependentValueFrom to set
	 */
	public void setDependentValueFrom(BigDecimal aDependentValueFrom) {
		dependentValueFrom = aDependentValueFrom;
	}

	/**
	 * @return the dependentValueTo
	 */
	public BigDecimal getDependentValueTo() {
		return dependentValueTo;
	}

	/**
	 * @param aDependentValueTo the dependentValueTo to set
	 */
	public void setDependentValueTo(BigDecimal aDependentValueTo) {
		dependentValueTo = aDependentValueTo;
	}

	/**
	 * @return the bonus
	 */
	public BigDecimal getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus to set
	 */
	public void setBonus(BigDecimal aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return the actionBonus
	 */
	public BigDecimal getActionBonus() {
		return actionBonus;
	}

	/**
	 * @param aActionBonus the actionBonus to set
	 */
	public void setActionBonus(BigDecimal aActionBonus) {
		actionBonus = aActionBonus;
	}

	/**
	 * @return the isDefault
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aIsDefault the isDefault to set
	 */
	public void setDefault(boolean aIsDefault) {
		isDefault = aIsDefault;
	}

}
