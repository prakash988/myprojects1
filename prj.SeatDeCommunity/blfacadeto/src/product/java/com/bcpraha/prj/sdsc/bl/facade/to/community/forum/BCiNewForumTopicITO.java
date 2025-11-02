package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewForumTopicITO}
 * </p>
 * <p>
 * Description: The new forum topic ITO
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
public interface BCiNewForumTopicITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the forum category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	BCcDataId getForumCategoryId();

	/**
	 * @return the name of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	String getForumTopicName();

	/**
	 * @return the text of the first article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getArticleText();

}
