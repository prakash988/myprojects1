package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterBrowseViewOTO}
 * </p>
 * <p>
 * Description: Transport planning parameter browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:44
 */
@PlTO
public interface BCiTransportPlanningParameterBrowseViewOTO extends BCiBaseDataListOTO<BCiTransportPlanningParameterItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new transport planning parameter can be created or not
	 *
	 * @return permission level for the transport planning parameter creation
	 */
	BCnPermissionLevel getTransportPlanningParameterCreationPermissionLevel();

	/**
	 * Indicates whether a list of transport planning parameters can be exported
	 *
	 * @return permission level for the transport planning parameter list exporting
	 */
	BCnPermissionLevel getTransportPlanningParameterListExportPermissionLevel();

}
