package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationInconsistencyBrowseViewOTO}
 * </p>
 * <p>
 * Description: the protocol authorization inconsistency browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/3/2021 11:41 AM
 */
@PlTO
public interface BCiProtocolAuthorizationInconsistencyBrowseViewOTO
		extends BCiBaseDataListOTO<BCiProtocolAuthorizationInconsistencyItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol authorization inconsistency list exporting
	 */
	BCnPermissionLevel getProtocolAuthorizationInconsistencyListExportPermissionLevel();
}
