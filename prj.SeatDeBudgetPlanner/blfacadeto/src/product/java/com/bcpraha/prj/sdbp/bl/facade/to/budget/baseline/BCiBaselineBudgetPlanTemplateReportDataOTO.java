package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetPlanTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Template Report Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.03.2021 10:57
 */
public interface BCiBaselineBudgetPlanTemplateReportDataOTO extends BCiBaselineBudgetPlanDataOTO {

	/**
	 * @return the baseline budget name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE)
	String getBaselineBudgetName();

	/**
	 * @return the version number
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.VERSION_NUMBER_NULLABLE)
	Integer getVersionNumber();

}
