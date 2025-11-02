package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Email notification configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:19
 */

@PlTO
public interface BCiEmailNotificationConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiEmailNotificationConfigurationItemOTO> {

	/**
	 * Gets email notification configuration list export permission level
	 *
	 * @return email notification configuration list export permission level
	 */
	BCnPermissionLevel getEmailNotificationConfigurationListExportPermissionLevel();

	/**
	 * Indicates whether a new email notification configuration can be created or not
	 *
	 * @return permission level for the email notification configuration creation
	 */
	BCnPermissionLevel getEmailNotificationConfigurationCreationPermissionLevel();
	
}
