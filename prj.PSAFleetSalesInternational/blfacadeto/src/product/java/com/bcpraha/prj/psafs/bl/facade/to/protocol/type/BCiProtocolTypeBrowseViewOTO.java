package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolTypeBrowseViewOTO}
 * </p>
 * <p>
 * Description: protocol type browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 4:14 PM
 */
@PlTO
public interface BCiProtocolTypeBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolTypeItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol type creation
	 */
	BCnPermissionLevel getProtocolTypeCreationPermissionLevel();

	/**
	 * @return the permission level for the protocol type list exporting
	 */
	BCnPermissionLevel getProtocolTypeListExportPermissionLevel();
}
