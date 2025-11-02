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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO}
 * </p>
 * <p>
 * Description: Budget analysis promote action type budget group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2021 15:06
 */
@Entity
@Table(name = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BA_PAT_BUDGET_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BA_PAT_BUDGET_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BA_PAT_BUDGET_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisPromoteActionTypeBudgetGroupId;

	@Nullable(BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	private BCcBudgetAnalysisEO budgetAnalysis;

	@Nullable(value = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_NULLABLE)
	private BCcPromoteActionTypeBudgetGroupEO promoteActionTypeBudgetGroup;

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisPromoteActionTypeBudgetGroupId();
	}

	/**
	 * Gets budget analysis promote action type budget group id.
	 *
	 * @return the budget analysis promote action type budget group id
	 */
	public BCcDataId getBudgetAnalysisPromoteActionTypeBudgetGroupId() {
		return budgetAnalysisPromoteActionTypeBudgetGroupId;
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
	 * Gets promote action type budget group.
	 *
	 * @return the promote action type budget group
	 */
	public BCcPromoteActionTypeBudgetGroupEO getPromoteActionTypeBudgetGroup() {
		return promoteActionTypeBudgetGroup;
	}

	/**
	 * Sets promote action type budget group.
	 *
	 * @param aPromoteActionTypeBudgetGroup the promote action type budget group
	 */
	public void setPromoteActionTypeBudgetGroup(BCcPromoteActionTypeBudgetGroupEO aPromoteActionTypeBudgetGroup) {
		promoteActionTypeBudgetGroup = aPromoteActionTypeBudgetGroup;
	}

}
