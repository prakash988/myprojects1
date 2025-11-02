package com.bcpraha.prj.sdbp.dal.eo.budget.analysis;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisGroupingTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisKpiTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisMonetaryBasisTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisVisibilityTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisEO}
 * </p>
 * <p>
 * Description: Budget Analysis EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 8:42
 */

@Entity
@Table(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisId;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	private BCnCarBrand carBrand;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_TYPE_NULLABLE)
	private BCnBudgetAnalysisType budgetAnalysisType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_LENGTH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_NULLABLE, length = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_LENGTH)
	private String budgetAnalysisName;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VISIBILITY_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisVisibilityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VISIBILITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VISIBILITY_TYPE_NULLABLE)
	private BCnBudgetAnalysisVisibilityType visibilityType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisMonetaryBasisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_NULLABLE)
	private BCnBudgetAnalysisMonetaryBasisType sourceMonetaryBasisType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE)
	private BCcBaselineBudgetEO sourceBaselineBudget;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE)
	private BCcPlanningInstrumentVersionEO sourceVolumeBasisVersion;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_DATA_SOURCE_TYPE_NULLABLE)
	private BCnDataSourceType sourceDataSourceType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_PENETRATION_PERCENTAGE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_PENETRATION_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_PENETRATION_PERCENTAGE_NULLABLE)
	private BigDecimal sourcePenetrationPercentage;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisMonetaryBasisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_NULLABLE)
	private BCnBudgetAnalysisMonetaryBasisType targetMonetaryBasisType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE)
	private BCcBaselineBudgetEO targetBaselineBudget;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE)
	private BCcPlanningInstrumentVersionEO targetVolumeBasisVersion;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_DATA_SOURCE_TYPE_NULLABLE)
	private BCnDataSourceType targetDataSourceType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_PENETRATION_PERCENTAGE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_PENETRATION_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_PENETRATION_PERCENTAGE_NULLABLE)
	private BigDecimal targetPenetrationPercentage;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisGroupingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_NULLABLE)
	private BCnBudgetAnalysisGroupingType groupingType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.KPI_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisKpiTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.KPI_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.KPI_TYPE_NULLABLE)
	private BCnBudgetAnalysisKpiType kpiType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PA_VERSION_SELECTION_TYPE_NULLABLE)
	@Type(type = BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PA_VERSION_SELECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PA_VERSION_SELECTION_TYPE_NULLABLE)
	private BCnBudgetAnalysisPromoteActionVersionSelectionType promoteActionVersionSelectionType;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.BUDGET_ANALYSIS_CAR_MODEL_EO.BUDGET_ANALYSIS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBudgetAnalysisCarModelEO> budgetAnalysisCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BUDGET_ANALYSIS_CUSTOMER_CATEGORY_EO.BUDGET_ANALYSIS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBudgetAnalysisCustomerCategoryEO> budgetAnalysisCustomerCategoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BUDGET_ANALYSIS_PROMOTE_ACTION_EO.BUDGET_ANALYSIS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBudgetAnalysisPromoteActionEO> budgetAnalysisPromoteActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BUDGET_ANALYSIS_PROMOTE_ACTION_TYPE_BUDGET_GROUP_EO.BUDGET_ANALYSIS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO> budgetAnalysisPromoteActionTypeBudgetGroupCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcBudgetAnalysisEO}
	 */
	public BCcBudgetAnalysisEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisId();
	}

	/**
	 * Gets budgetAnalysisId
	 *
	 * @return budgetAnalysisId
	 */
	public BCcDataId getBudgetAnalysisId() {
		return budgetAnalysisId;
	}

	/**
	 * @return the planningYear
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * @param aPlanningYear the planningYear
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @param aCarBrand the carBrand
	 */
	public void setCarBrand(BCnCarBrand aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return analysis type
	 */
	public BCnBudgetAnalysisType getBudgetAnalysisType() {
		return budgetAnalysisType;
	}

	/**
	 * @param aBudgetAnalysisType budget analysis type
	 */
	public void setBudgetAnalysisType(BCnBudgetAnalysisType aBudgetAnalysisType) {
		budgetAnalysisType = aBudgetAnalysisType;
	}

	/**
	 * @return the budget analysis name
	 */
	public String getBudgetAnalysisName() {
		return budgetAnalysisName;
	}

	/**
	 * @param aBudgetAnalysisName the budget analysis name
	 */
	public void setBudgetAnalysisName(String aBudgetAnalysisName) {
		budgetAnalysisName = aBudgetAnalysisName;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return visibility type
	 */
	public BCnBudgetAnalysisVisibilityType getVisibilityType() {
		return visibilityType;
	}

	/**
	 * @param aVisibilityType visibility type
	 */
	public void setVisibilityType(BCnBudgetAnalysisVisibilityType aVisibilityType) {
		visibilityType = aVisibilityType;
	}

	/**
	 * @return the source monetary basis type
	 */
	public BCnBudgetAnalysisMonetaryBasisType getSourceMonetaryBasisType() {
		return sourceMonetaryBasisType;
	}

	/**
	 * @param aSourceMonetaryBasisType the comparisonType
	 */
	public void setSourceMonetaryBasisType(BCnBudgetAnalysisMonetaryBasisType aSourceMonetaryBasisType) {
		sourceMonetaryBasisType = aSourceMonetaryBasisType;
	}

	/**
	 * @return the baselineBudget
	 */
	public BCcBaselineBudgetEO getSourceBaselineBudget() {
		return sourceBaselineBudget;
	}

	/**
	 * @param aSourceBaselineBudget the baselineBudget
	 */
	public void setSourceBaselineBudget(BCcBaselineBudgetEO aSourceBaselineBudget) {
		sourceBaselineBudget = aSourceBaselineBudget;
	}

	/**
	 * @return the volumeBasisVersion
	 */
	public BCcPlanningInstrumentVersionEO getSourceVolumeBasisVersion() {
		return sourceVolumeBasisVersion;
	}

	/**
	 * @param aSourceVolumeBasisVersion the volumeBasisVersion
	 */
	public void setSourceVolumeBasisVersion(BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersion) {
		sourceVolumeBasisVersion = aSourceVolumeBasisVersion;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getSourceDataSourceType() {
		return sourceDataSourceType;
	}

	/**
	 * @param aSourceDataSourceType the dataSourceType
	 */
	public void setSourceDataSourceType(BCnDataSourceType aSourceDataSourceType) {
		sourceDataSourceType = aSourceDataSourceType;
	}

	/**
	 * @return the sourcePenetrationPercentage
	 */
	public BigDecimal getSourcePenetrationPercentage() {
		return sourcePenetrationPercentage;
	}

	/**
	 * @param aSourcePenetrationPercentage the sourcePenetrationPercentage
	 */
	public void setSourcePenetrationPercentage(BigDecimal aSourcePenetrationPercentage) {
		sourcePenetrationPercentage = aSourcePenetrationPercentage;
	}

	/**
	 * @return the targetMonetaryBasisType
	 */
	public BCnBudgetAnalysisMonetaryBasisType getTargetMonetaryBasisType() {
		return targetMonetaryBasisType;
	}

	/**
	 * @param aTargetMonetaryBasisType the targetMonetaryBasisType
	 */
	public void setTargetMonetaryBasisType(BCnBudgetAnalysisMonetaryBasisType aTargetMonetaryBasisType) {
		targetMonetaryBasisType = aTargetMonetaryBasisType;
	}

	/**
	 * @return the targetBaselineBudget
	 */
	public BCcBaselineBudgetEO getTargetBaselineBudget() {
		return targetBaselineBudget;
	}

	/**
	 * @param aTargetBaselineBudget the targetBaselineBudget
	 */
	public void setTargetBaselineBudget(BCcBaselineBudgetEO aTargetBaselineBudget) {
		targetBaselineBudget = aTargetBaselineBudget;
	}

	/**
	 * @return the targetVolumeBasisVersion
	 */
	public BCcPlanningInstrumentVersionEO getTargetVolumeBasisVersion() {
		return targetVolumeBasisVersion;
	}

	/**
	 * @param aTargetVolumeBasisVersion the targetVolumeBasisVersion
	 */
	public void setTargetVolumeBasisVersion(BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersion) {
		targetVolumeBasisVersion = aTargetVolumeBasisVersion;
	}

	/**
	 * @return the targetDataSourceType
	 */
	public BCnDataSourceType getTargetDataSourceType() {
		return targetDataSourceType;
	}

	/**
	 * @param aTargetDataSourceType the targetDataSourceType
	 */
	public void setTargetDataSourceType(BCnDataSourceType aTargetDataSourceType) {
		targetDataSourceType = aTargetDataSourceType;
	}

	/**
	 * @return the targetPenetrationPercentage
	 */
	public BigDecimal getTargetPenetrationPercentage() {
		return targetPenetrationPercentage;
	}

	/**
	 * @param aTargetPenetrationPercentage the targetPenetrationPercentage
	 */
	public void setTargetPenetrationPercentage(BigDecimal aTargetPenetrationPercentage) {
		targetPenetrationPercentage = aTargetPenetrationPercentage;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory the customerCategory
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return the groupingType
	 */
	public BCnBudgetAnalysisGroupingType getGroupingType() {
		return groupingType;
	}

	/**
	 * @param aGroupingType the groupingType
	 */
	public void setGroupingType(BCnBudgetAnalysisGroupingType aGroupingType) {
		groupingType = aGroupingType;
	}

	/**
	 * @return the kpiType
	 */
	public BCnBudgetAnalysisKpiType getKpiType() {
		return kpiType;
	}

	/**
	 * @param aKpiType the kpiType
	 */
	public void setKpiType(BCnBudgetAnalysisKpiType aKpiType) {
		kpiType = aKpiType;
	}

	/**
	 * @return the promoteActionVersionSelectionType
	 */
	public BCnBudgetAnalysisPromoteActionVersionSelectionType getPromoteActionVersionSelectionType() {
		return promoteActionVersionSelectionType;
	}

	/**
	 * @param aPromoteActionVersionSelectionType the promoteActionVersionSelectionType
	 */
	public void setPromoteActionVersionSelectionType(BCnBudgetAnalysisPromoteActionVersionSelectionType aPromoteActionVersionSelectionType) {
		promoteActionVersionSelectionType = aPromoteActionVersionSelectionType;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the budgetAnalysisCarModelCollection
	 */
	public Collection<BCcBudgetAnalysisCarModelEO> getBudgetAnalysisCarModelCollection() {
		return budgetAnalysisCarModelCollection;
	}

	/**
	 * @return the budgetAnalysisCustomerCategoryCollection
	 */
	public Collection<BCcBudgetAnalysisCustomerCategoryEO> getBudgetAnalysisCustomerCategoryCollection() {
		return budgetAnalysisCustomerCategoryCollection;
	}

	/**
	 * @return budgetAnalysisPromoteActionCollection
	 */
	public Collection<BCcBudgetAnalysisPromoteActionEO> getBudgetAnalysisPromoteActionCollection() {
		return budgetAnalysisPromoteActionCollection;
	}

	/**
	 * @return budget analysis promote action type budget group
	 */
	public Collection<BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO> getBudgetAnalysisPromoteActionTypeBudgetGroupCollection() {
		return budgetAnalysisPromoteActionTypeBudgetGroupCollection;
	}
}
