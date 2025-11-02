package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: External system configuration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 8:26
 */
@PlTO
public interface BCiExternalSystemConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiExternalSystemConfigurationItemOTO> {

	/**
	 * Indicates whether a list of external system configurations can be exported
	 *
	 * @return permission level for the external system configuration list exporting
	 */
	BCnPermissionLevel getExternalSystemConfigurationListExportPermissionLevel();
}
