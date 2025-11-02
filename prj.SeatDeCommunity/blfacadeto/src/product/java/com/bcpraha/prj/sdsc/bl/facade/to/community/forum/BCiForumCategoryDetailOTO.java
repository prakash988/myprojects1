package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumCategoryDetailOTO}
 * </p>
 * <p>
 * Description: Forum category detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.12.2018 9:35
 */
@PlTO
public interface BCiForumCategoryDetailOTO extends BCiForumCategoryInfoOTO, BCiVersionable {

	/**
	 * @return the forum
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_ID_NULLABLE)
	BCiForumInfoOTO getForum();

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum topic" can be created or not
	 *
	 * @return permission level for the "forum topic" creation
	 */
	BCnPermissionLevel getForumTopicCreationPermissionLevel();

	/**
	 * Indicates whether the forum category can be deleted or not
	 *
	 * @return permission level for the "forum category" deletion
	 */
	BCnPermissionLevel getForumCategoryDeletionPermissionLevel();

	/**
	 * Indicates whether the forum category "activity" can be toggled or not
	 *
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getForumCategoryActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum category "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getForumCategoryVisibilityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum category "pin" can be toggled or not
	 *
	 * @return permission level for the "pin" toggling
	 */
	BCnPermissionLevel getForumCategoryPinTogglingPermissionLevel();

}
