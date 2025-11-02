package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractPeriodEO}
 * </p>
 * <p>
 * Description: Customer contract period EO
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
@Table(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractPeriodEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_PERIOD_ID_NULLABLE, unique = true)
	private BCcDataId customerContractPeriodId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO customerContract;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	private BCcCustomerContractConditionEO customerContractCondition;

	@Nullable(BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_SPECIAL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractPeriodEO}
	 */
	public BCcCustomerContractPeriodEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractPeriodId();
	}

	/**
	 * @return the customerContractPeriodId
	 */
	public BCcDataId getCustomerContractPeriodId() {
		return customerContractPeriodId;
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
	 * @return the identifier of the customer contract
	 */
	public BCcDataId getCustomerContractId() {
		if (customerContract == null) {
			return null;
		}
		else {
			return customerContract.getCustomerContractId();
		}
	}
	
	/**
	 * @return the customerContractCondition
	 */
	public BCcCustomerContractConditionEO getCustomerContractCondition() {
		return customerContractCondition;
	}

	/**
	 * @param aCustomerContractCondition the customerContractCondition to set
	 */
	public void setCustomerContractCondition(BCcCustomerContractConditionEO aCustomerContractCondition) {
		customerContractCondition = aCustomerContractCondition;
	}

	/**
	 * @return the identifier of the customer contract condition
	 */
	public BCcDataId getCustomerContractConditionId() {
		if (customerContractCondition == null) {
			return null;
		}
		else {
			return customerContractCondition.getCustomerContractConditionId();
		}
	}
	
	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince to set
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the customerContractCarModelBonusCollection
	 */
	public Collection<BCcCustomerContractCarModelBonusEO> getCustomerContractCarModelBonusCollection() {
		return customerContractCarModelBonusCollection;
	}

	/**
	 * @return the customerContractSpecialBonusCollection
	 */
	public Collection<BCcCustomerContractSpecialBonusEO> getCustomerContractSpecialBonusCollection() {
		return customerContractSpecialBonusCollection;
	}

}
