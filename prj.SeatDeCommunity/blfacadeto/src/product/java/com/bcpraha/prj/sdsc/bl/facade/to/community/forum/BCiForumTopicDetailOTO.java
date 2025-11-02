package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumTopicDetailOTO}
 * </p>
 * <p>
 * Description: Forum topic detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.12.2018 12:00
 */
@PlTO
public interface BCiForumTopicDetailOTO extends BCiForumTopicInfoOTO, BCiVersionable {

	/**
	 * @return the forum
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_ENTITY.FORUM_ID_NULLABLE)
	BCiForumInfoOTO getForum();

	/**
	 * @return the forum category
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	BCiForumCategoryInfoOTO getForumCategory();

	/**
	 * @return indicates the favourite topic for the user
	 */
	boolean isFavourite();

	/**
	 * @return indicates whether the user is notified about any change in the topic
	 */
	boolean isNotified();

	/**
	 * @return the article record position (optional)
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getArticleRecordPosition();

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum article" can be created or not
	 *
	 * @return permission level for the "forum article" creation
	 */
	BCnPermissionLevel getForumArticleCreationPermissionLevel();

	/**
	 * Indicates whether the forum topic can be deleted
	 *
	 * @return permission level for the "forum topic" deletion
	 */
	BCnPermissionLevel getForumTopicDeletionPermissionLevel();

	/**
	 * Indicates whether the forum topic "activity" can be toggled or not
	 *
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getForumTopicActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum topic "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getForumTopicVisibilityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum topic "pin" can be toggled or not
	 *
	 * @return permission level for the "pin" toggling
	 */
	BCnPermissionLevel getForumTopicPinTogglingPermissionLevel();

	/**
	 * Indicates whether the forum topic favourite flag can be toggled or not
	 *
	 * @return permission level for the "favourite flag" toggling
	 */
	BCnPermissionLevel getForumTopicFavouriteFlagTogglingPermissionLevel();

	/**
	 * Indicates whether the forum topic email notification can be toggled or not
	 *
	 * @return permission level for the "email notification" toggling
	 */
	BCnPermissionLevel getForumTopicNotificationTogglingPermissionLevel();

}
