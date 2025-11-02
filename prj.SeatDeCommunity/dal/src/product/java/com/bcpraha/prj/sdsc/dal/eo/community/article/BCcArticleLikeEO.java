package com.bcpraha.prj.sdsc.dal.eo.community.article;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcArticleLikeEO}
 * </p>
 * <p>
 * Description: Article "like" EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14. 10. 2016 14:38:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.SEQUENCE_NAME)
})
public class BCcArticleLikeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_LIKE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_LIKE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_LIKE_ID_NULLABLE, unique = true)
	private BCcDataId articleLikeId;

	@Nullable(BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.ARTICLE_ID_NULLABLE)
	private BCcArticleEO article;

	@Nullable(BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	/**
	 * Constructs {@link BCcArticleLikeEO}
	 */
	public BCcArticleLikeEO() {}

	@Override
	protected Object getBusinessKey() {
		return getArticleLikeId();
	}

	/**
	 * @return the articleLikeId
	 */
	public BCcDataId getArticleLikeId() {
		return articleLikeId;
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
	 * @return the member
	 */
	public BCcMemberEO getMember() {
		return member;
	}

	/**
	 * @param aMember the member to set
	 */
	public void setMember(BCcMemberEO aMember) {
		member = aMember;
	}

}
