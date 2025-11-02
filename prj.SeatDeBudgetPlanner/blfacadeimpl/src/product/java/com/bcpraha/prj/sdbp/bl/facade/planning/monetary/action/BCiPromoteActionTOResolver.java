package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCiPromoteActionTOResolver}
 * </p>
 * <p>
 * Description: promote action TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.08.2019 14:12
 */
public interface BCiPromoteActionTOResolver {

	/**
	 * Resolves the promote action plan template report data
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @return promote action plan template report data
	 */
	BCiPromoteActionBudgetPlanTemplateReportDataOTO resolvePromoteActionBudgetPlanTemplateReportData(BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves promote action toc document report data
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aDocumentType document type
	 * @return promote action toc document report data
	 */
	BCiPromoteActionTocDocumentReportDataOTO resolvePromoteActionTocDocumentReportData(BCcDataId aPromoteActionVersionId, BCnPromoteActionSectionDocumentType aDocumentType);

	/**
	 * Parses the document and updates the promote action budget plan data accordingly
	 *
	 * @param aPromoteActionVersionId promote action version id
	 */
	void updatePromoteActionBudgetPlanData(BCcDataId aPromoteActionVersionId);

	/**
	 * @param aPromoteActionVersionEO promote action version
	 * @return volume planning sheet
	 */
	BCcVolumePlanningSheetEO resolveVolumePlanningSheet(BCcPromoteActionVersionEO aPromoteActionVersionEO);

	/**
	 * @param aPromoteActionVersionEO promote action version
	 * @return car model list resolved from promote action version
	 */
	List<BCcCarModelEO> resolveCarModelList(BCcPromoteActionVersionEO aPromoteActionVersionEO);
}
