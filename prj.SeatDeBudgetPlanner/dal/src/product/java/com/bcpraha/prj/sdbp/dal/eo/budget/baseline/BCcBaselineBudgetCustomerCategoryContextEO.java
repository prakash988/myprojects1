package com.bcpraha.prj.sdbp.dal.eo.budget.baseline;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetCustomerCategoryContextEO}
 * </p>
 * <p>
 * Description: Baseline Budget Customer Category Context EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 08.03.2021 15:41
 */
@Entity
@Table(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcBaselineBudgetCustomerCategoryContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.BASELINE_BUDGET_CC_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.BASELINE_BUDGET_CC_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.BASELINE_BUDGET_CC_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId baselineBudgetCustomerCategoryContextId;

	@Nullable(BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.IS_DEFAULT_NULLABLE)
	private Boolean isDefault;

	@Nullable(BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LBU_BB_CC_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcBaselineBudgetCustomerCategoryContextEO}
	 */
	public BCcBaselineBudgetCustomerCategoryContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getBaselineBudgetCustomerCategoryContextId();
	}

	/**
	 * Gets baselineBudgetId
	 *
	 * @return baselineBudgetId
	 */
	public BCcDataId getBaselineBudgetCustomerCategoryContextId() {
		return baselineBudgetCustomerCategoryContextId;
	}

	/**
	 * @return planning year EO
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * @param aPlanningYear planning year EO
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * @return customer category structure EO
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure customer category structure EO
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return customer category EO
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory customer category EO
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return is default
	 */
	public Boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault is default
	 */
	public void setDefault(Boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * @return sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
