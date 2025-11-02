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
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisPromoteActionEO}
 * </p>
 * <p>
 * Description: Budget analysis promote action EO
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
@Table(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisPromoteActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BA_PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BA_PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BA_PROMOTE_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisPromoteActionId;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	private BCcBudgetAnalysisEO budgetAnalysis;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PREFERRED_PA_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO preferredPromoteActionVersion;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	/**
	 * Constructs {@link BCcBudgetAnalysisPromoteActionEO}
	 */
	public BCcBudgetAnalysisPromoteActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisPromoteActionId();
	}

	/**
	 * Gets budgetAnalysisPromoteActionId
	 *
	 * @return budgetAnalysisPromoteActionId budget analysis promote action id
	 */
	public BCcDataId getBudgetAnalysisPromoteActionId() {
		return budgetAnalysisPromoteActionId;
	}

	/**
	 * Gets budget analysis.
	 *
	 * @return budgetAnalysis budget analysis
	 */
	public BCcBudgetAnalysisEO getBudgetAnalysis() {
		return budgetAnalysis;
	}

	/**
	 * Sets budget analysis.
	 *
	 * @param aBudgetAnalysis budgetAnalysis
	 */
	public void setBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysis) {
		budgetAnalysis = aBudgetAnalysis;
	}

	/**
	 * Gets promote action.
	 *
	 * @return promoteAction promote action
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * Sets promote action.
	 *
	 * @param aPromoteAction promoteAction
	 */
	public void setPromoteAction(BCcPromoteActionEO aPromoteAction) {
		promoteAction = aPromoteAction;
	}

	/**
	 * @return preferred promote action version
	 */
	public BCcPromoteActionVersionEO getPreferredPromoteActionVersion() {
		return preferredPromoteActionVersion;
	}

	/**
	 * @param aPreferredPromoteActionVersion preferred promote action version
	 */
	public void setPreferredPromoteActionVersion(BCcPromoteActionVersionEO aPreferredPromoteActionVersion) {
		preferredPromoteActionVersion = aPreferredPromoteActionVersion;
	}

	/**
	 * @return is selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * @param aIsSelected selected
	 */
	public void setSelected(boolean aIsSelected) {
		isSelected = aIsSelected;
	}
}
