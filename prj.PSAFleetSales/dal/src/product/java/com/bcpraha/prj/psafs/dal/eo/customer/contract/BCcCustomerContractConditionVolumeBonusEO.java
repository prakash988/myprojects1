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
 * Title: {@link BCcCustomerContractConditionVolumeBonusEO}
 * </p>
 * <p>
 * Description: Customer contract condition volume bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.10.2015 13:05:58
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractConditionVolumeBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_VOLUME_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_VOLUME_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_VOLUME_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId customerContractConditionVolumeBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	private BCcCustomerContractConditionEO customerContractCondition;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_FROM_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_FROM_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_FROM_NULLABLE)
	private Integer volumeFrom;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_TO_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_TO_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.VOLUME_TO_NULLABLE)
	private Integer volumeTo;
	
	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.BONUS_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	
	/**
	 * Constructs {@link BCcCustomerContractConditionVolumeBonusEO}
	 */
	public BCcCustomerContractConditionVolumeBonusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionVolumeBonusId();
	}

	/**
	 * @return the customerContractConditionVolumeBonusId
	 */
	public BCcDataId getCustomerContractConditionVolumeBonusId() {
		return customerContractConditionVolumeBonusId;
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
	 * @return the volumeFrom
	 */
	public Integer getVolumeFrom() {
		return volumeFrom;
	}

	/**
	 * @param aVolumeFrom the volumeFrom to set
	 */
	public void setVolumeFrom(Integer aVolumeFrom) {
		volumeFrom = aVolumeFrom;
	}

	/**
	 * @return the volumeTo
	 */
	public Integer getVolumeTo() {
		return volumeTo;
	}

	/**
	 * @param aVolumeTo the volumeTo to set
	 */
	public void setVolumeTo(Integer aVolumeTo) {
		volumeTo = aVolumeTo;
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

}
