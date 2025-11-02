package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemLogBrowseViewOTO}
 * </p>
 * <p>
 * Description: External system log browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 526 $
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiExternalSystemLogBrowseViewOTO extends BCiBaseDataListOTO<BCiExternalSystemLogItemOTO> {

	/**
	 * Gets the identifier of the external system
	 *
	 * @return the identifier of the external system
	 */
	BCcDataId getExternalSystemId();


	/* Action permissions */

	/**
	 * Indicates whether a list of external system log items can be exported
	 *
	 * @return permission level for the external system log items list exporting
	 */
	BCnPermissionLevel getExternalSystemLogListExportPermissionLevel();
}
