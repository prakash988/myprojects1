package com.bcpraha.prj.psafs.dal.eo.protocol;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelEO}
 * </p>
 * <p>
 * Description: profitability study car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/14/2021 12:41 AM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProfitabilityStudyCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId profitabilityStudyCarModelId;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	private BCcProfitabilityStudyEO profitabilityStudy;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_TYPE_LENGTH)
	private BCnDiscountType discountType;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_PERCENTAGE_NULLABLE)
	private BigDecimal estimatedRbcvPerCarPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	private BigDecimal estimatedRbcvPerCarAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TARGETED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TARGETED_RBCV_PER_CAR_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TARGETED_RBCV_PER_CAR_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TARGETED_RBCV_PER_CAR_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TARGETED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	private BigDecimal targetedRbcvPerCarAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_NULLABLE)
	private BigDecimal f2mRestMargin;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.F2M_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal f2mRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE)
	private Integer minimalRetentionInMonths;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MAXIMAL_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MAXIMAL_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.MAXIMAL_MILEAGE_NULLABLE)
	private Integer maximalMileage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.RESIDUAL_VALUE_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.RESIDUAL_VALUE_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.RESIDUAL_VALUE_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.RESIDUAL_VALUE_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.RESIDUAL_VALUE_PERCENTAGE_NULLABLE)
	private BigDecimal residualValuePercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SPECIFIC_DEGRADATION_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SPECIFIC_DEGRADATION_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SPECIFIC_DEGRADATION_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SPECIFIC_DEGRADATION_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SPECIFIC_DEGRADATION_PERCENTAGE_NULLABLE)
	private BigDecimal specificDegradationPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ORIGINALLY_FORECASTED_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ORIGINALLY_FORECASTED_PRICE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ORIGINALLY_FORECASTED_PRICE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ORIGINALLY_FORECASTED_PRICE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.ORIGINALLY_FORECASTED_PRICE_NULLABLE)
	private BigDecimal originallyForecastedPrice;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_AMOUNT_NULLABLE)
	private BigDecimal provisionAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PROVISION_PERCENTAGE_NULLABLE)
	private BigDecimal provisionPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SUBSIDING_OF_FINANCING_RATE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SUBSIDING_OF_FINANCING_RATE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SUBSIDING_OF_FINANCING_RATE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SUBSIDING_OF_FINANCING_RATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SUBSIDING_OF_FINANCING_RATE_NULLABLE)
	private BigDecimal subsidingOfFinancingRate;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SERVICE_CONTRACT_MAINTENANCE_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SERVICE_CONTRACT_MAINTENANCE_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SERVICE_CONTRACT_MAINTENANCE_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SERVICE_CONTRACT_MAINTENANCE_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.SERVICE_CONTRACT_MAINTENANCE_AMOUNT_NULLABLE)
	private BigDecimal serviceContractMaintenanceAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.WARRANTY_CONDITIONS_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.WARRANTY_CONDITIONS_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.WARRANTY_CONDITIONS_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.WARRANTY_CONDITIONS_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.WARRANTY_CONDITIONS_AMOUNT_NULLABLE)
	private BigDecimal warrantyConditionsAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_PERCENTAGE_NULLABLE)
	private BigDecimal otherSubsidiaryBonusPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.OTHER_SUBSIDIARY_BONUS_AMOUNT_NULLABLE)
	private BigDecimal otherSubsidiaryBonusAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_PERCENTAGE_NULLABLE)
	private BigDecimal performancePrimePercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.PERFORMANCE_PRIME_AMOUNT_NULLABLE)
	private BigDecimal performancePrimeAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TRANSPORTATION_COST_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TRANSPORTATION_COST_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TRANSPORTATION_COST_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TRANSPORTATION_COST_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.TRANSPORTATION_COST_NULLABLE)
	private BigDecimal transportationCost;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_NULLABLE)
	private BigDecimal variedPrice;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_NULLABLE)
	private BigDecimal variedPriceDiscount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY.VARIED_PRICE_DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal variedPriceDiscountAmount;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_CAR_MODEL_VERSION_EO.PROFITABILITY_STUDY_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyCarModelVersionEO> profitabilityStudyCarModelVersionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolCarModelEO}
	 */
	public BCcProfitabilityStudyCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProfitabilityStudyCarModelId();
	}

	/**
	 * @return profitability study car model id
	 */
	public BCcDataId getProfitabilityStudyCarModelId() {
		return profitabilityStudyCarModelId;
	}

	/**
	 * @return profitability study
	 */
	public BCcProfitabilityStudyEO getProfitabilityStudy() {
		return profitabilityStudy;
	}

	/**
	 * @param aProfitabilityStudy profitability study
	 */
	public void setProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudy) {
		profitabilityStudy = aProfitabilityStudy;
	}

	/**
	 * @return car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount car count
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

	/**
	 * @return discount type
	 */
	public BCnDiscountType getDiscountType() {
		return discountType;
	}

	/**
	 * @param aDiscountType discount type
	 */
	public void setDiscountType(BCnDiscountType aDiscountType) {
		discountType = aDiscountType;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return discount amount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount discount amount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}

	/**
	 * @return the estimatedRbcvPerCarPercentage
	 */
	public BigDecimal getEstimatedRbcvPerCarPercentage() {
		return estimatedRbcvPerCarPercentage;
	}

	/**
	 * @param aEstimatedRbcvPerCarPercentage the estimatedRbcvPerCarPercentage
	 */
	public void setEstimatedRbcvPerCarPercentage(BigDecimal aEstimatedRbcvPerCarPercentage) {
		estimatedRbcvPerCarPercentage = aEstimatedRbcvPerCarPercentage;
	}

	/**
	 * @return the estimatedRbcvPerCarAmount
	 */
	public BigDecimal getEstimatedRbcvPerCarAmount() {
		return estimatedRbcvPerCarAmount;
	}

	/**
	 * @param aEstimatedRbcvPerCarAmount the estimatedRbcvPerCarAmount
	 */
	public void setEstimatedRbcvPerCarAmount(BigDecimal aEstimatedRbcvPerCarAmount) {
		estimatedRbcvPerCarAmount = aEstimatedRbcvPerCarAmount;
	}

	/**
	 * @return targeted rbcv per car amount
	 */
	public BigDecimal getTargetedRbcvPerCarAmount() {
		return targetedRbcvPerCarAmount;
	}

	/**
	 * @param aTargetedRbcvPerCarAmount targeted rbcv per car amount
	 */
	public void setTargetedRbcvPerCarAmount(BigDecimal aTargetedRbcvPerCarAmount) {
		targetedRbcvPerCarAmount = aTargetedRbcvPerCarAmount;
	}

	/**
	 * @return f2m rest margin
	 */
	public BigDecimal getF2mRestMargin() {
		return f2mRestMargin;
	}

	/**
	 * @param aF2mRestMargin f2m rest margin
	 */
	public void setF2mRestMargin(BigDecimal aF2mRestMargin) {
		f2mRestMargin = aF2mRestMargin;
	}

	/**
	 * @return f2m rest margin amount
	 */
	public BigDecimal getF2mRestMarginAmount() {
		return f2mRestMarginAmount;
	}

	/**
	 * @param aF2mRestMarginAmount f2m rest margin amount
	 */
	public void setF2mRestMarginAmount(BigDecimal aF2mRestMarginAmount) {
		f2mRestMarginAmount = aF2mRestMarginAmount;
	}

	/**
	 * @return minimal retention in months
	 */
	public Integer getMinimalRetentionInMonths() {
		return minimalRetentionInMonths;
	}

	/**
	 * @param aMinimalRetentionInMonths minimal retention in months
	 */
	public void setMinimalRetentionInMonths(Integer aMinimalRetentionInMonths) {
		minimalRetentionInMonths = aMinimalRetentionInMonths;
	}

	/**
	 * @return maximal mileage
	 */
	public Integer getMaximalMileage() {
		return maximalMileage;
	}

	/**
	 * @param aMaximalMileage maximal mileage
	 */
	public void setMaximalMileage(Integer aMaximalMileage) {
		maximalMileage = aMaximalMileage;
	}

	/**
	 * @return the residualValuePercentage
	 */
	public BigDecimal getResidualValuePercentage() {
		return residualValuePercentage;
	}

	/**
	 * @param aResidualValuePercentage the residualValuePercentage
	 */
	public void setResidualValuePercentage(BigDecimal aResidualValuePercentage) {
		residualValuePercentage = aResidualValuePercentage;
	}

	/**
	 * @return specific degradation
	 */
	public BigDecimal getSpecificDegradationPercentage() {
		return specificDegradationPercentage;
	}

	/**
	 * @param aSpecificDegradation specific degradation
	 */
	public void setSpecificDegradationPercentage(BigDecimal aSpecificDegradation) {
		specificDegradationPercentage = aSpecificDegradation;
	}

	/**
	 * @return originally forecasted price
	 */
	public BigDecimal getOriginallyForecastedPrice() {
		return originallyForecastedPrice;
	}

	/**
	 * @param aOriginallyForecastedPrice originally forecasted price
	 */
	public void setOriginallyForecastedPrice(BigDecimal aOriginallyForecastedPrice) {
		originallyForecastedPrice = aOriginallyForecastedPrice;
	}

	/**
	 * @return provision amount
	 */
	public BigDecimal getProvisionAmount() {
		return provisionAmount;
	}

	/**
	 * @param aProvisionAmount provision amount
	 */
	public void setProvisionAmount(BigDecimal aProvisionAmount) {
		provisionAmount = aProvisionAmount;
	}

	/**
	 * @return provision percentage
	 */
	public BigDecimal getProvisionPercentage() {
		return provisionPercentage;
	}

	/**
	 * @param aProvisionPercentage provision percentage
	 */
	public void setProvisionPercentage(BigDecimal aProvisionPercentage) {
		provisionPercentage = aProvisionPercentage;
	}

	/**
	 * @return subsiding of financing rate
	 */
	public BigDecimal getSubsidingOfFinancingRate() {
		return subsidingOfFinancingRate;
	}

	/**
	 * @param aSubsidingOfFinancingRate subsiding of financing rate
	 */
	public void setSubsidingOfFinancingRate(BigDecimal aSubsidingOfFinancingRate) {
		subsidingOfFinancingRate = aSubsidingOfFinancingRate;
	}

	/**
	 * @return the serviceContractMaintenanceAmount
	 */
	public BigDecimal getServiceContractMaintenanceAmount() {
		return serviceContractMaintenanceAmount;
	}

	/**
	 * @param aServiceContractMaintenanceAmount the serviceContractMaintenanceAmount
	 */
	public void setServiceContractMaintenanceAmount(BigDecimal aServiceContractMaintenanceAmount) {
		serviceContractMaintenanceAmount = aServiceContractMaintenanceAmount;
	}

	/**
	 * @return the warrantyConditionsAmount
	 */
	public BigDecimal getWarrantyConditionsAmount() {
		return warrantyConditionsAmount;
	}

	/**
	 * @param aWarrantyConditionsAmount the warrantyConditionsAmount
	 */
	public void setWarrantyConditionsAmount(BigDecimal aWarrantyConditionsAmount) {
		warrantyConditionsAmount = aWarrantyConditionsAmount;
	}

	/**
	 * @return other subsidiary bonus percentage
	 */
	public BigDecimal getOtherSubsidiaryBonusPercentage() {
		return otherSubsidiaryBonusPercentage;
	}

	/**
	 * @param aOtherSubsidiaryBonusPercentage other subsidiary bonus percentage
	 */
	public void setOtherSubsidiaryBonusPercentage(BigDecimal aOtherSubsidiaryBonusPercentage) {
		otherSubsidiaryBonusPercentage = aOtherSubsidiaryBonusPercentage;
	}

	/**
	 * @return other subsidiary bonus amount
	 */
	public BigDecimal getOtherSubsidiaryBonusAmount() {
		return otherSubsidiaryBonusAmount;
	}

	/**
	 * @param aOtherSubsidiaryBonusAmount other subsidiary bonus amount
	 */
	public void setOtherSubsidiaryBonusAmount(BigDecimal aOtherSubsidiaryBonusAmount) {
		otherSubsidiaryBonusAmount = aOtherSubsidiaryBonusAmount;
	}

	/**
	 * @return performance prime percentage
	 */
	public BigDecimal getPerformancePrimePercentage() {
		return performancePrimePercentage;
	}

	/**
	 * @param aPerformancePrimePercentage performance prime percentage
	 */
	public void setPerformancePrimePercentage(BigDecimal aPerformancePrimePercentage) {
		performancePrimePercentage = aPerformancePrimePercentage;
	}

	/**
	 * @return performance prime amount
	 */
	public BigDecimal getPerformancePrimeAmount() {
		return performancePrimeAmount;
	}

	/**
	 * @param aPerformancePrimeAmount performance prime amount
	 */
	public void setPerformancePrimeAmount(BigDecimal aPerformancePrimeAmount) {
		performancePrimeAmount = aPerformancePrimeAmount;
	}

	/**
	 * @return transportation cost
	 */
	public BigDecimal getTransportationCost() {
		return transportationCost;
	}

	/**
	 * @param aTransportationCost transportation cost
	 */
	public void setTransportationCost(BigDecimal aTransportationCost) {
		transportationCost = aTransportationCost;
	}

	/**
	 * @return varied price
	 */
	public BigDecimal getVariedPrice() {
		return variedPrice;
	}

	/**
	 * @param aVariedPrice varied price
	 */
	public void setVariedPrice(BigDecimal aVariedPrice) {
		variedPrice = aVariedPrice;
	}

	/**
	 * @return varied price discount
	 */
	public BigDecimal getVariedPriceDiscount() {
		return variedPriceDiscount;
	}

	/**
	 * @param aVariedPriceDiscount varied price discount
	 */
	public void setVariedPriceDiscount(BigDecimal aVariedPriceDiscount) {
		variedPriceDiscount = aVariedPriceDiscount;
	}

	/**
	 * @return varied price discount amount
	 */
	public BigDecimal getVariedPriceDiscountAmount() {
		return variedPriceDiscountAmount;
	}

	/**
	 * @param aVariedPriceDiscountAmount varied price discount amount
	 */
	public void setVariedPriceDiscountAmount(BigDecimal aVariedPriceDiscountAmount) {
		variedPriceDiscountAmount = aVariedPriceDiscountAmount;
	}

	/**
	 * Gets profitability study car model version collection.
	 *
	 * @return the profitability study car model version collection
	 */
	public Collection<BCcProfitabilityStudyCarModelVersionEO> getProfitabilityStudyCarModelVersionCollection() {
		return profitabilityStudyCarModelVersionCollection;
	}
}
