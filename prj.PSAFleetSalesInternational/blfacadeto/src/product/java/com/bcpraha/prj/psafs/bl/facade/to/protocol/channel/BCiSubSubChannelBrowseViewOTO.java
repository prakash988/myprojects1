package com.bcpraha.prj.psafs.bl.facade.to.protocol.channel;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;

/**
 * <p>
 * Title: {@link BCiSubSubChannelBrowseViewOTO}
 * </p>
 * <p>
 * Description: sub sub channel browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 12:44
 */
@PlTO
public interface BCiSubSubChannelBrowseViewOTO extends BCiBaseDataListOTO<BCiSubSubChannelItemOTO> {

	/* Action securities */

	/**
	 * Indicates whether a sub sub channel can be created or not
	 *
	 * @return permission level for the sub sub channel creation
	 */
	BCnPermissionLevel getSubSubChannelCreationPermissionLevel();

	/**
	 * @return the permission level for the sub sub channel list exporting
	 */
	BCnPermissionLevel getSubSubChannelListExportPermissionLevel();
}
