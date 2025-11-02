package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;

/**
 * <p>Title: {@link BCiForumArticleInfoOTO}</p>
 * <p>Description: The forum article info OTO</p>
 * <p>Copyright: Copyright (c) 2016 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 2. 11. 2016 15:02:46
 * @version $Rev$
 *
 */
@PlTO(idProperty = "forumTopicId")
public interface BCiForumArticleInfoOTO extends BCiArticleInfoOTO {

	/**
	 * @return the identifier of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	BCcDataId getForumTopicId();

}
