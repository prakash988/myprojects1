package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;

/**
 * <p>
 * Title: {@link BCiForumTopicItemOTO}
 * </p>
 * <p>
 * Description: The forum topic item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 10. 2016 20:56:52
 * @version $Rev$
 */
@PlTO(idProperty = "forumTopicId")
public interface BCiForumTopicItemOTO extends BCiForumTopicInfoOTO {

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
	 * @return the number of articles
	 */
	@NotNull
	Integer getArticleCount();

	/**
	 * @return the number of visits
	 */
	@NotNull
	Integer getVisitCount();

	/**
	 * @return the author of the forum topic
	 */
	@Valid
	@NotNull
	BCiMemberInfoOTO getAuthor();
	
	/**
	 * @return the last article
	 */
	@Valid
	@NotNull
	BCiForumArticleInfoOTO getLastArticle();

	/**
	 * @return indicates the favourite topic for the user
	 */
	boolean isFavourite();

	/**
	 * @return indicates whether the user is notified about any change in the topic
	 */
	boolean isNotified();

	/* Activity permissions */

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
