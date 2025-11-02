package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiForumBrowseViewOTO}
 * </p>
 * <p>
 * Description: Forum browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.12.2018 10:10
 */
@PlTO
public interface BCiForumBrowseViewOTO extends BCiBaseDataListOTO<BCiForumItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum" can be created or not
	 *
	 * @return permission level for the "forum" creation
	 */
	BCnPermissionLevel getForumCreationPermissionLevel();

	/**
	 * Indicates whether a new forum topic can be created or not
	 *
	 * @return permission level for the forum topic creation
	 */
	BCnPermissionLevel getForumTopicCreationPermissionLevel();

	/**
	 * Indicates whether the forum list can be ordered or not
	 *
	 * @return permission level for the "forum list" ordering
	 */
	BCnPermissionLevel getForumListOrderingPermissionLevel();
}
