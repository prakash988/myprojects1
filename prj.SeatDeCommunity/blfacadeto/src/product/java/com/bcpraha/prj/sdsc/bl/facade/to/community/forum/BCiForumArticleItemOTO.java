package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleItemOTO;

/**
 * <p>
 * Title: {@link BCiForumArticleItemOTO}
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
 * @date 26. 10. 2016 9:43:34
 * @version $Rev$
 */
@PlTO
public interface BCiForumArticleItemOTO extends BCiArticleItemOTO {

	/**
	 * @return the identifier of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	BCcDataId getForumTopicId();
	
	/* Activity permissions */

	/**
	 * Indicates whether a new "article" can be created or not
	 * 
	 * @return permission level for the "article" creation (reply)
	 */
	BCnPermissionLevel getArticleCreationPermissionLevel();
	
}
