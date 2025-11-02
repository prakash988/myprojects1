package com.bcpraha.prj.sdsc.dal.eo.community.article;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcArticleEO}
 * </p>
 * <p>
 * Description: Article EO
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
 * @date 14. 10. 2016 14:38:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_ARTICLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_ARTICLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_ARTICLE_ENTITY.SEQUENCE_NAME)
})
public class BCcArticleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_ARTICLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE, unique = true)
	private BCcDataId articleId;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_LENGTH)
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_NULLABLE, length = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_LENGTH)
	private String articleTitle;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	private String articleText;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ABSTRACT_NULLABLE)
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ABSTRACT_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ABSTRACT_NULLABLE)
	private String articleAbstract;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ARTICLE_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ARTICLE_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DCM_ARTICLE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_ARTICLE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_ARTICLE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.ARTICLE_IMAGE_EO.ARTICLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcArticleImageEO> articleImageCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.ARTICLE_LIKE_EO.ARTICLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcArticleLikeEO> articleLikeCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcArticleEO}
	 */
	public BCcArticleEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getArticleId();
	}

	/**
	 * @return the articleId
	 */
	public BCcDataId getArticleId() {
		return articleId;
	}

	/**
	 * @return the articleTitle
	 */
	public String getArticleTitle() {
		return articleTitle;
	}

	/**
	 * @param aArticleTitle the articleTitle to set
	 */
	public void setArticleTitle(String aArticleTitle) {
		articleTitle = aArticleTitle;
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

	/**
	 * @return the articleAbstract
	 */
	public String getArticleAbstract() {
		return articleAbstract;
	}

	/**
	 * @param aArticleAbstract the articleAbstract
	 */
	public void setArticleAbstract(String aArticleAbstract) {
		articleAbstract = aArticleAbstract;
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

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt to set
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt to set
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets articleImageCollection
	 *
	 * @return articleImageCollection
	 */
	public Collection<BCcArticleImageEO> getArticleImageCollection() {
		return articleImageCollection;
	}

	/**
	 * @return the articleLikeCollection
	 */
	public Collection<BCcArticleLikeEO> getArticleLikeCollection() {
		return articleLikeCollection;
	}

}
