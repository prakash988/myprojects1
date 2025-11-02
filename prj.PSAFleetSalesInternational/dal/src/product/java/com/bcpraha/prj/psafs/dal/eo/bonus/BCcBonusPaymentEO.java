package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.math.BigDecimal;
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
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusPaymentEO}
 * </p>
 * <p>
 * Description: The bonus payment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.3.2022 0:11
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusPaymentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_NULLABLE, unique = true)
	private BCcDataId bonusPaymentId;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_SALE_EVALUATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_SALE_EVALUATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_SALE_EVALUATION_ID_NULLABLE)
	private BCcBonusSaleEvaluationEO bonusSaleEvaluation;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_LEVEL_ID_NULLABLE)
	private BCcBonusLevelEO bonusLevel;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.EVALUATED_SALE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.EVALUATED_SALE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.EVALUATED_SALE_COUNT_NULLABLE)
	private Integer evaluatedSaleCount;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_PRECISION, scale = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_NULLABLE)
	private BigDecimal bonusCalculationBaseAmount;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_PRECISION, scale = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_NULLABLE)
	private BigDecimal bonusCalculationBasePercentage;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAYMENT_TYPE_NULLABLE)
	@Type(type = BCcBonusPaymentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAYMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAYMENT_TYPE_NULLABLE)
	private BCnBonusPaymentType paymentType;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.AMOUNT_PRECISION, scale = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.AMOUNT_NULLABLE)
	private BigDecimal amount;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.IS_PAID_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.IS_PAID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.IS_PAID_NULLABLE)
	private boolean isPaid;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_BY_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_BY_NULLABLE)
	private BCcUserEO paidBy;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.PAID_AT_NULLABLE)
	private Date paidAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_PAYMENT_EO.BONUS_PAYMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusPaymentEO> externalBonusPaymentCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcBonusPaymentEO}
	 */
	public BCcBonusPaymentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusPaymentId();
	}

	/**
	 * @return bonus protocol id
	 */
	public BCcDataId getBonusPaymentId() {
		return bonusPaymentId;
	}

	/**
	 * @return bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return the bonusSaleEvaluation
	 */
	public BCcBonusSaleEvaluationEO getBonusSaleEvaluation() {
		return bonusSaleEvaluation;
	}

	/**
	 * @param aBonusSaleEvaluation the bonusSaleEvaluation
	 */
	public void setBonusSaleEvaluation(BCcBonusSaleEvaluationEO aBonusSaleEvaluation) {
		bonusSaleEvaluation = aBonusSaleEvaluation;
	}

	/**
	 * @return the bonusLevel
	 */
	public BCcBonusLevelEO getBonusLevel() {
		return bonusLevel;
	}

	/**
	 * @param aBonusLevel the bonusLevel
	 */
	public void setBonusLevel(BCcBonusLevelEO aBonusLevel) {
		bonusLevel = aBonusLevel;
	}

	/**
	 * @return the evaluatedSaleCount
	 */
	public Integer getEvaluatedSaleCount() {
		return evaluatedSaleCount;
	}

	/**
	 * @param aEvaluatedSaleCount the evaluatedSaleCount
	 */
	public void setEvaluatedSaleCount(Integer aEvaluatedSaleCount) {
		evaluatedSaleCount = aEvaluatedSaleCount;
	}

	/**
	 * @return bonus calculation base amount
	 */
	public BigDecimal getBonusCalculationBaseAmount() {
		return bonusCalculationBaseAmount;
	}

	/**
	 * @param aBonusCalculationBaseAmount bonus calculation base amount
	 */
	public void setBonusCalculationBaseAmount(BigDecimal aBonusCalculationBaseAmount) {
		bonusCalculationBaseAmount = aBonusCalculationBaseAmount;
	}

	/**
	 * @return bonus calculation base percentage
	 */
	public BigDecimal getBonusCalculationBasePercentage() {
		return bonusCalculationBasePercentage;
	}

	/**
	 * @param aBonusCalculationBasePercentage bonus calculation base percentage
	 */
	public void setBonusCalculationBasePercentage(BigDecimal aBonusCalculationBasePercentage) {
		bonusCalculationBasePercentage = aBonusCalculationBasePercentage;
	}

	/**
	 * @return the paymentType
	 */
	public BCnBonusPaymentType getPaymentType() {
		return paymentType;
	}

	/**
	 * @param aPaymentType the paymentType
	 */
	public void setPaymentType(BCnBonusPaymentType aPaymentType) {
		paymentType = aPaymentType;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param aAmount the amount
	 */
	public void setAmount(BigDecimal aAmount) {
		amount = aAmount;
	}

	/**
	 * @return the paid
	 */
	public boolean isPaid() {
		return isPaid;
	}

	/**
	 * @param aPaid the paid
	 */
	public void setPaid(boolean aPaid) {
		isPaid = aPaid;
	}

	/**
	 * @return the paidBy
	 */
	public BCcUserEO getPaidBy() {
		return paidBy;
	}

	/**
	 * @param aPaidBy the paidBy
	 */
	public void setPaidBy(BCcUserEO aPaidBy) {
		paidBy = aPaidBy;
	}

	/**
	 * @return the paidAt
	 */
	public Date getPaidAt() {
		return paidAt;
	}

	/**
	 * @param aPaidAt the paidAt
	 */
	public void setPaidAt(Date aPaidAt) {
		paidAt = aPaidAt;
	}

	/**
	 * @return external bonus payment collection
	 */
	public Collection<BCcExternalBonusPaymentEO> getExternalBonusPaymentCollection() {
		return externalBonusPaymentCollection;
	}
}
