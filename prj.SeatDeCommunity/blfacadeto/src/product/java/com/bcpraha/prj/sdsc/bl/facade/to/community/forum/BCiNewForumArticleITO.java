package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewForumArticleITO}
 * </p>
 * <p>
 * Description: The new forum article ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26. 10. 2016 15:42:02
 * @version $Rev$
 */
@PlTO
public interface BCiNewForumArticleITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	BCcDataId getForumTopicId();

	/**
	 * @return the text of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getArticleText();

}
