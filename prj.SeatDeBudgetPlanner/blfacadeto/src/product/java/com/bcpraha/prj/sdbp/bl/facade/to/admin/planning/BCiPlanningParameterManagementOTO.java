package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPlanningParameterManagementOTO}
 * </p>
 * <p>
 * Description: Planning parameter management OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:42
 */
@PlTO
public interface BCiPlanningParameterManagementOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing to transport planning parameters
	 */
	BCnPermissionLevel getViewTransportPlanningParameterListPermissionLevel();

	/**
	 * @return permission level for accessing to stock planning parameters
	 */
	BCnPermissionLevel getViewStockPlanningParameterListPermissionLevel();

	/**
	 * @return permission level for accessing to correction planning parameters
	 */
	BCnPermissionLevel getViewCorrectionPlanningParameterListPermissionLevel();

	/**
	 * @return permission level for accessing the statistics
	 */
	BCnPermissionLevel getViewPlanningParametersStatistics();

}
