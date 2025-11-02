package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBudgetAnalysisITO}
 * </p>
 * <p>
 * Description: Changed budget analysis ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.3.2021 11:47
 */
@PlTO
public interface BCiChangedBudgetAnalysisITO extends BCiBudgetAnalysisITO, BCiVersionable {

	/**
	 * @return the identifier of the budget analysis
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	BCcDataId getBudgetAnalysisId();
}
