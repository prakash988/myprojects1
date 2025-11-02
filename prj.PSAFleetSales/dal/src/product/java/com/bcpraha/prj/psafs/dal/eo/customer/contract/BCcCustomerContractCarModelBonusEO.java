package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractCarModelBonusEO}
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
@Table(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractCarModelBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId customerContractCarModelBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	private BCcCustomerContractPeriodEO customerContractPeriod;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcCustomerContractConditionCarModelEO customerContractConditionCarModel;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.DISCOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.VOLUME_BONUS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.VOLUME_BONUS_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.VOLUME_BONUS_NULLABLE)
	private BigDecimal volumeBonus;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_NULLABLE)
	private BigDecimal actionBonus;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	private BigDecimal advertisingSubsidy;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	private String carModelComment;

	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_COMMENT_NULLABLE)
	private String bonusComment;

	@Size(max = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_CODE_LENGTH)
	@Nullable(BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_CODE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_CODE_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_CODE_LENGTH)
	private String actionCode;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractCarModelBonusEO}
	 */
	public BCcCustomerContractCarModelBonusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractCarModelBonusId();
	}

	/**
	 * @return the customerContractCarModelBonusId
	 */
	public BCcDataId getCustomerContractCarModelBonusId() {
		return customerContractCarModelBonusId;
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
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount the carCount to set
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount to set
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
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
	 * @return the volumeBonus
	 */
	public BigDecimal getVolumeBonus() {
		return volumeBonus;
	}

	/**
	 * @param aVolumeBonus the volumeBonus to set
	 */
	public void setVolumeBonus(BigDecimal aVolumeBonus) {
		volumeBonus = aVolumeBonus;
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

	/**
	 * @return the carModelComment
	 */
	public String getCarModelComment() {
		return carModelComment;
	}

	/**
	 * @param aCarModelComment the carModelComment to set
	 */
	public void setCarModelComment(String aCarModelComment) {
		carModelComment = aCarModelComment;
	}

	/**
	 * @return the bonusComment
	 */
	public String getBonusComment() {
		return bonusComment;
	}

	/**
	 * @param aBonusComment the bonusComment to set
	 */
	public void setBonusComment(String aBonusComment) {
		bonusComment = aBonusComment;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @param aActionCode the actionCode to set
	 */
	public void setActionCode(String aActionCode) {
		actionCode = aActionCode;
	}

	/**
	 * @return the customerContractCarModelBonusAdvertisingSubsidyCollection
	 */
	public Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> getCustomerContractCarModelBonusAdvertisingSubsidyCollection() {
		return customerContractCarModelBonusAdvertisingSubsidyCollection;
	}

}
