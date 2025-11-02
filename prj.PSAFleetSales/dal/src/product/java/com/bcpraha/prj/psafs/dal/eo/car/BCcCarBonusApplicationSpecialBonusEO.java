package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationSpecialBonusEO}
 * </p>
 * <p>
 * Description: Car bonus application special bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 21.12.2015 13:36:58
 * @version $Rev: 133 $
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationSpecialBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationSpecialBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE)
	private BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonus;

	/**
	 * Constructs {@link BCcCarBonusApplicationSpecialBonusEO}
	 */
	public BCcCarBonusApplicationSpecialBonusEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationSpecialBonusId();
	}

	/**
	 * @return the carBonusApplicationSpecialBonusId
	 */
	public BCcDataId getCarBonusApplicationSpecialBonusId() {
		return carBonusApplicationSpecialBonusId;
	}

	/**
	 * @return the carBonusApplication
	 */
	public BCcCarBonusApplicationEO getCarBonusApplication() {
		return carBonusApplication;
	}

	/**
	 * @param aCarBonusApplication the carBonusApplication to set
	 */
	public void setCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplication) {
		carBonusApplication = aCarBonusApplication;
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

}
