package com.bcpraha.prj.sdsc.dal.eo.community.forum;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleEO}
 * </p>
 * <p>
 * Description: Forum topic article EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 14. 10. 2016 15:29:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.SEQUENCE_NAME)
})
public class BCcForumTopicArticleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ARTICLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE, unique = true)
	private BCcDataId forumTopicArticleId;

	@OneToOne(mappedBy = BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.FORUM_TOPIC_ARTICLE, fetch = FetchType.LAZY, cascade = {
			CascadeType.ALL
	}, optional = true)
	private BCcForumTopicArticleSearchIndexEO forumTopicArticleSearchIndex;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	private BCcForumTopicEO forumTopic;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, cascade = {
			CascadeType.ALL
	}, optional = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	private BCcArticleEO article;

	@Nullable(BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.IS_MAIN_ARTICLE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.IS_MAIN_ARTICLE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ARTICLE_ENTITY.IS_MAIN_ARTICLE_NULLABLE)
	private boolean isMainArticle;

	@OneToMany(mappedBy = BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_ACTIVITY_EO.FORUM_TOPIC_ARTICLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcForumTopicArticleActivityEO> forumTopicArticleActivityCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcForumTopicArticleEO}
	 */
	public BCcForumTopicArticleEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getForumTopicArticleId();
	}

	/**
	 * @return the forumTopicArticleId
	 */
	public BCcDataId getForumTopicArticleId() {
		return forumTopicArticleId;
	}

	/**
	 * @return the forumTopicArticleSearchIndex
	 */
	public BCcForumTopicArticleSearchIndexEO getForumTopicArticleSearchIndex() {
		return forumTopicArticleSearchIndex;
	}

	/**
	 * @param aForumTopicArticleSearchIndex the forumTopicArticleSearchIndex to set
	 */
	public void setForumTopicArticleSearchIndex(BCcForumTopicArticleSearchIndexEO aForumTopicArticleSearchIndex) {
		forumTopicArticleSearchIndex = aForumTopicArticleSearchIndex;
	}

	/**
	 * @return the forumTopic
	 */
	public BCcForumTopicEO getForumTopic() {
		return forumTopic;
	}

	/**
	 * @param aForumTopic the forumTopic to set
	 */
	public void setForumTopic(BCcForumTopicEO aForumTopic) {
		forumTopic = aForumTopic;
	}

	/**
	 * @return the article
	 */
	public BCcArticleEO getArticle() {
		return article;
	}

	/**
	 * @param aArticle the article to set
	 */
	public void setArticle(BCcArticleEO aArticle) {
		article = aArticle;
	}

	/**
	 * @return the isMainArticle
	 */
	public boolean isMainArticle() {
		return isMainArticle;
	}

	/**
	 * @param aIsMainArticle the isMainArticle to set
	 */
	public void setMainArticle(boolean aIsMainArticle) {
		isMainArticle = aIsMainArticle;
	}

	/**
	 * @return the forumTopicArticleActivityCollection
	 */
	public Collection<BCcForumTopicArticleActivityEO> getForumTopicArticleActivityCollection() {
		return forumTopicArticleActivityCollection;
	}

}
