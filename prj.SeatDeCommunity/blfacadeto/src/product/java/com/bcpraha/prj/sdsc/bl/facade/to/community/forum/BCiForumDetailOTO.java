package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiForumDetailOTO}
 * </p>
 * <p>
 * Description: Forum detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.12.2018 16:02
 */
@PlTO
public interface BCiForumDetailOTO extends BCiForumInfoOTO, BCiVersionable {

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum category" can be created or not
	 *
	 * @return permission level for the "forum category" creation
	 */
	BCnPermissionLevel getForumCategoryCreationPermissionLevel();

	/**
	 * Indicates whether a new "forum topic" can be created or not
	 *
	 * @return permission level for the "forum topic" creation
	 */
	BCnPermissionLevel getForumTopicCreationPermissionLevel();

	/**
	 * Indicates whether the forum can be deleted or not
	 *
	 * @return permission level for the "forum" deletion
	 */
	BCnPermissionLevel getForumDeletionPermissionLevel();

	/**
	 * Indicates whether the forum "activity" can be toggled or not
	 *
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getForumActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getForumVisibilityTogglingPermissionLevel();

}
