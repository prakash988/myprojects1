package com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;

/**
 * <p>
 * Title: {@link BCiSalesAreaBrowseViewOTO}
 * </p>
 * <p>
 * Description: Sales Area Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 13:56
 */
@PlTO
public interface BCiSalesAreaBrowseViewOTO extends BCiBaseDataListOTO<BCiSalesAreaItemOTO> {

	/**
	 * Indicates whether a new "sales area" can be created or not
	 *
	 * @return permission level for the "sales area" creation
	 */
	BCnPermissionLevel getSalesAreaCreationPermissionLevel();

	/**
	 * Indicates whether a list of sales areas can be exported
	 *
	 * @return permission level for the sales area list exporting
	 */
	BCnPermissionLevel getSalesAreaListExportPermissionLevel();
}
