package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleActivityEO}
 * </p>
 * <p>
 * Description: Forum topic article activity EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 11. 2016 22:45:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME)
public class BCcForumTopicArticleActivityEO extends BCcActivityEO {

	@Nullable(BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.FORUM_TOPIC_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FTA_ACTIVITY_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	private BCcForumTopicArticleEO forumTopicArticle;

	/**
	 * Constructs {@link BCcForumTopicArticleActivityEO}
	 */
	public BCcForumTopicArticleActivityEO() {}

	/**
	 * @return the forumTopicArticle
	 */
	public BCcForumTopicArticleEO getForumTopicArticle() {
		return forumTopicArticle;
	}

	/**
	 * @param aForumTopicArticle the forumTopicArticle to set
	 */
	public void setForumTopicArticle(BCcForumTopicArticleEO aForumTopicArticle) {
		forumTopicArticle = aForumTopicArticle;
	}

}
