package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Market system configuration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 13:15
 */
@PlTO
public interface BCiMarketSystemConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiMarketSystemConfigurationItemOTO> {

	/**
	 * Indicates whether a list of market system configurations can be exported
	 *
	 * @return permission level for the market system configuration list exporting
	 */
	BCnPermissionLevel getMarketSystemConfigurationListExportPermissionLevel();
}
