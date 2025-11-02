package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description:  Email Template Configuration Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:52
 */
@PlTO
public interface BCiEmailTemplateConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiEmailTemplateConfigurationItemOTO> {

	/**
	 * Gets email template configuration list export permission level
	 *
	 * @return email template configuration list export permission level
	 */
	BCnPermissionLevel getEmailTemplateConfigurationListExportPermissionLevel();

	/**
	 * Indicates whether a new email template configuration can be created or not
	 *
	 * @return permission level for the email template configuration creation
	 */
	BCnPermissionLevel getEmailTemplateConfigurationCreationPermissionLevel();
}
