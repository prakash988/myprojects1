package com.bcpraha.prj.sdbp.dal.eo.budget.analysis;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisCustomerCategoryEO}
 * </p>
 * <p>
 * Description: Budget analysis - car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.6.2021 22:08
 */

@Entity
@Table(name = BCcgMetadata.DBU_BA_CC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BA_CC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BA_CC_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DBU_BA_CC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BA_CC_ENTITY.BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BA_CC_ENTITY.BA_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CC_ENTITY.BA_CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisCustomerCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_CC_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_CC_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CC_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	private BCcBudgetAnalysisEO budgetAnalysis;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_CC_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * Constructs {@link BCcBudgetAnalysisCustomerCategoryEO}
	 */
	public BCcBudgetAnalysisCustomerCategoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisCustomerCategoryId();
	}

	/**
	 * @return budget analysis customer category id
	 */
	public BCcDataId getBudgetAnalysisCustomerCategoryId() {
		return budgetAnalysisCustomerCategoryId;
	}

	/**
	 * @return the budgetAnalysis
	 */
	public BCcBudgetAnalysisEO getBudgetAnalysis() {
		return budgetAnalysis;
	}

	/**
	 * @param aBudgetAnalysis the budgetAnalysis
	 */
	public void setBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysis) {
		budgetAnalysis = aBudgetAnalysis;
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
}
