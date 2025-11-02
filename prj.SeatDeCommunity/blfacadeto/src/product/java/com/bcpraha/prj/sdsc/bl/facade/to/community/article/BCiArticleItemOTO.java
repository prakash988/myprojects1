package com.bcpraha.prj.sdsc.bl.facade.to.community.article;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;

/**
 * <p>
 * Title: {@link BCiArticleItemOTO}
 * </p>
 * <p>
 * Description: The forum article item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 19. 10. 2016 13:19:12
 * @version $Rev$
 */
@PlTO(idProperty = "articleId")
public interface BCiArticleItemOTO extends BCiArticleBaseInfoOTO<BCiMemberExtendedInfoOTO>, BCiVersionable {

	/**
	 * @return the text of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getText();

	/**
	 * @return the number of "likes"
	 */
	@NotNull
	Integer getLikeCount();

	/* Activity permissions */

	/**
	 * Indicates whether the "article" can be modified or not
	 * 
	 * @return permission level for the "article" modification
	 */
	BCnPermissionLevel getArticleModificationPermissionLevel();

	/**
	 * Indicates whether the "article" can be deleted or not
	 * 
	 * @return permission level for the "article" deletion
	 */
	BCnPermissionLevel getArticleDeletionPermissionLevel();

	/**
	 * Indicates whether a new "article" can be marked as "like" or not
	 * 
	 * @return permission level for the "article liking"
	 */
	BCnPermissionLevel getArticleLikingPermissionLevel();
}
