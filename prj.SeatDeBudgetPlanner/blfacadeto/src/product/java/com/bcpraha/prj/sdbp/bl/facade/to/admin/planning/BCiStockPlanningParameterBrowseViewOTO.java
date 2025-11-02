package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;

/**
 * <p>
 * Title: {@link BCiStockPlanningParameterBrowseViewOTO}
 * </p>
 * <p>
 * Description: Stock planning parameter browse view OTO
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
public interface BCiStockPlanningParameterBrowseViewOTO extends BCiBaseDataListOTO<BCiStockPlanningParameterItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new stock planning parameter can be created or not
	 *
	 * @return permission level for the stock planning parameter creation
	 */
	BCnPermissionLevel getStockPlanningParameterCreationPermissionLevel();

	/**
	 * Indicates whether a list of stock planning parameters can be exported
	 *
	 * @return permission level for the stock planning parameter list exporting
	 */
	BCnPermissionLevel getStockPlanningParameterListExportPermissionLevel();

}
