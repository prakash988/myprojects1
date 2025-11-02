package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisReportDataOTO}
 * </p>
 * <p>
 * Description: Promote Action Analysis Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.04.2023 8:58
 */
public interface BCiPromoteActionAnalysisReportDataOTO extends BCiOutputDataObject {

	/**
	 * Gets promote action analysis type
	 *
	 * @return promote action analysis type
	 */
	@NotNull
	BCnPromoteActionAnalysisType getPromoteActionAnalysisType();

	/**
	 * @return the analysis item list
	 */
	@NotNull
	@Valid
	List<BCiPromoteActionAnalysisItemOTO> getItemList();

	/**
	 * @return the total analysis item
	 */
	@NotNull
	@Valid
	BCiPromoteActionAnalysisItemOTO getTotalItem();
}
