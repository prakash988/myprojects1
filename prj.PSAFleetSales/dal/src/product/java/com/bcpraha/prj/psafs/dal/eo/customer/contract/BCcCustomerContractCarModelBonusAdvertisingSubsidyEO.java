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
 * Title: {@link BCcCustomerContractCarModelBonusAdvertisingSubsidyEO}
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
@Table(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractCarModelBonusAdvertisingSubsidyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_NULLABLE, unique = true)
	private BCcDataId customerContractCarModelBonusAdvertisingSubsidyId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	private BCcCustomerContractCarModelBonusEO customerContractCarModelBonus;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE)
	private BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidy;
	
	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	private BigDecimal advertisingSubsidy;
	
	/**
	 * Constructs {@link BCcCustomerContractCarModelBonusAdvertisingSubsidyEO}
	 */
	public BCcCustomerContractCarModelBonusAdvertisingSubsidyEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractCarModelBonusAdvertisingSubsidyId();
	}

	/**
	 * @return the customerContractCarModelBonusAdvertisingSubsidyId
	 */
	public BCcDataId getCustomerContractCarModelBonusAdvertisingSubsidyId() {
		return customerContractCarModelBonusAdvertisingSubsidyId;
	}

	/**
	 * @return the customerContractCarModelBonus
	 */
	public BCcCustomerContractCarModelBonusEO getCustomerContractCarModelBonus() {
		return customerContractCarModelBonus;
	}

	/**
	 * @param aCustomerContractCarModelBonus the customerContractCarModelBonus to set
	 */
	public void setCustomerContractCarModelBonus(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonus) {
		customerContractCarModelBonus = aCustomerContractCarModelBonus;
	}

	/**
	 * @return the customerContractAdvertisingSubsidy
	 */
	public BCcCustomerContractAdvertisingSubsidyEO getCustomerContractAdvertisingSubsidy() {
		return customerContractAdvertisingSubsidy;
	}

	/**
	 * @param aCustomerContractAdvertisingSubsidy the customerContractAdvertisingSubsidy to set
	 */
	public void setCustomerContractAdvertisingSubsidy(BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidy) {
		customerContractAdvertisingSubsidy = aCustomerContractAdvertisingSubsidy;
	}

	/**
	 * @return the advertisingSubsidy
	 */
	public BigDecimal getAdvertisingSubsidy() {
		return advertisingSubsidy;
	}

	/**
	 * @param aAdvertisingSubsidy the advertisingSubsidy to set
	 */
	public void setAdvertisingSubsidy(BigDecimal aAdvertisingSubsidy) {
		advertisingSubsidy = aAdvertisingSubsidy;
	}


}
