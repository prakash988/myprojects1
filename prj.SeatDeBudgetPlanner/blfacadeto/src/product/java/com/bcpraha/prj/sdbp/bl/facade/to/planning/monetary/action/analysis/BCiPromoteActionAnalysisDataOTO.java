package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisDataOTO}
 * </p>
 * <p>
 * Description: Promote action analysis data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.03.2023 22:43
 */
@PlTO
public interface BCiPromoteActionAnalysisDataOTO extends BCiOutputDataObject {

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

	/* Permissions */

	/**
	 * @return promote action analysis report generation permission level
	 */
	BCnPermissionLevel getPromoteActionAnalysisReportGenerationPermissionLevel();

}
