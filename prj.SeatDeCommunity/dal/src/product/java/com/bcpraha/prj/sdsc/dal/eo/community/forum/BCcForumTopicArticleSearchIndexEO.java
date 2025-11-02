package com.bcpraha.prj.sdsc.dal.eo.community.forum;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.apache.lucene.analysis.charfilter.HTMLStripCharFilterFactory;
import org.apache.lucene.analysis.core.LowerCaseFilterFactory;
import org.apache.lucene.analysis.core.StopFilterFactory;
import org.apache.lucene.analysis.de.GermanStemFilterFactory;
import org.apache.lucene.analysis.standard.StandardFilterFactory;
import org.apache.lucene.analysis.standard.StandardTokenizerFactory;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;
import org.hibernate.search.annotations.Analyzer;
import org.hibernate.search.annotations.AnalyzerDef;
import org.hibernate.search.annotations.Boost;
import org.hibernate.search.annotations.CharFilterDef;
import org.hibernate.search.annotations.Field;
import org.hibernate.search.annotations.FieldBridge;
import org.hibernate.search.annotations.Indexed;
import org.hibernate.search.annotations.TokenFilterDef;
import org.hibernate.search.annotations.TokenizerDef;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.search.BCcCommonDataIdFieldBridge;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleSearchIndexEO}
 * </p>
 * <p>
 * Description: Forum topic article search index EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 1. 6. 2017 12:26:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.ENTITY_NAME)
@Indexed
@AnalyzerDef(name = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME,
		charFilters = @CharFilterDef(factory = HTMLStripCharFilterFactory.class),
		tokenizer = @TokenizerDef(factory = StandardTokenizerFactory.class),
		filters = {
				@TokenFilterDef(factory = StandardFilterFactory.class),
				@TokenFilterDef(factory = LowerCaseFilterFactory.class),
				@TokenFilterDef(factory = StopFilterFactory.class, params = {
						@org.hibernate.search.annotations.Parameter(name = "ignoreCase", value = "true"),
						@org.hibernate.search.annotations.Parameter(name = "words", value = "com/bcpraha/prj/sdsc/dal/stopwords_de.txt")
				}),
				@TokenFilterDef(factory = GermanStemFilterFactory.class)
		})
public class BCcForumTopicArticleSearchIndexEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE, unique = true)
	@FieldBridge(impl = BCcCommonDataIdFieldBridge.class)
	private BCcDataId forumTopicArticleId;

	@Nullable(BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_ARTICLE_ID_NULLABLE)
	private BCcForumTopicArticleEO forumTopicArticle;

	@Nullable(BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.FORUM_TOPIC_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE, length = BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	@Boost(value = 1.7f)
	private String forumTopicName;

	@Nullable(BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.ARTICLE_TEXT_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.ARTICLE_TEXT_FIELD_NAME, nullable = BCcgMetadata.DCM_FTA_SEARCH_INDEX_ENTITY.ARTICLE_TEXT_NULLABLE)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String articleText;

	/**
	 * Constructs {@link BCcForumTopicArticleSearchIndexEO}
	 */
	public BCcForumTopicArticleSearchIndexEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getForumTopicArticleId();
	}

	/**
	 * @return the identifier of the forum topic article
	 */
	public BCcDataId getForumTopicArticleId() {
		return forumTopicArticleId;
	}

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
		forumTopicArticleId = aForumTopicArticle == null ? null : aForumTopicArticle.getForumTopicArticleId();
	}

	/**
	 * @return the forumTopicName
	 */
	public String getForumTopicName() {
		return forumTopicName;
	}

	/**
	 * @param aForumTopicName the forumTopicName to set
	 */
	public void setForumTopicName(String aForumTopicName) {
		forumTopicName = aForumTopicName;
	}

	/**
	 * @return the articleText
	 */
	public String getArticleText() {
		return articleText;
	}

	/**
	 * @param aArticleText the articleText to set
	 */
	public void setArticleText(String aArticleText) {
		articleText = aArticleText;
	}

}
