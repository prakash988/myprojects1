package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO}
 * </p>
 * <p>
 * Description: the protocol authorization discount history browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 16:49:00
 */
@PlTO
public interface BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO
		extends BCiBaseDataListOTO<BCiProtocolAuthorizationRestrictionHistoryItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol authorization restriction history list exporting
	 */
	BCnPermissionLevel getProtocolAuthorizationRestrictionHistoryListExportPermissionLevel();

}
