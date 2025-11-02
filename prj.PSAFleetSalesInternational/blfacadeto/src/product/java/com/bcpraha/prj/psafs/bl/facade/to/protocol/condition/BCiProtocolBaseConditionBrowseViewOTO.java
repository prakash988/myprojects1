package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol base condition browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2020 10:51 AM
 */
@PlTO
public interface BCiProtocolBaseConditionBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolBaseConditionItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol base condition creation
	 */
	BCnPermissionLevel getProtocolBaseConditionCreationPermissionLevel();

	/**
	 * @return the permission level for the protocol base condition list exporting
	 */
	BCnPermissionLevel getProtocolBaseConditionListExportPermissionLevel();
}
