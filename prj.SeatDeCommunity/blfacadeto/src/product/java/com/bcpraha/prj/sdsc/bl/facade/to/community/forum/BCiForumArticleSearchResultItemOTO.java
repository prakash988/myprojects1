package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;

/**
 * <p>
 * Title: {@link BCiForumArticleSearchResultItemOTO}
 * </p>
 * <p>
 * Description: Forum article search result item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 8:51
 */
@PlTO(idProperty = "articleId")
public interface BCiForumArticleSearchResultItemOTO extends BCiArticleInfoOTO {

	/**
	 * @return the text of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getText();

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
	 * @return the forum topic
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	BCiForumTopicInfoOTO getForumTopic();

}
