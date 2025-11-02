package com.bcpraha.prj.sdsc.dal.eo.community.gallery;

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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaArticleEO}
 * </p>
 * <p>
 * Description: Gallery media article EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 11:00
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.SEQUENCE_NAME)
})
public class BCcGalleryMediaArticleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE, unique = true)
	private BCcDataId galleryMediaArticleId;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	private BCcGalleryMediaEO galleryMedia;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, cascade = {
			CascadeType.ALL
	}, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	private BCcArticleEO article;

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_ARTICLE_ACTIVITY_EO.GALLERY_MEDIA_ARTICLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaArticleActivityEO> galleryMediaArticleActivityCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcGalleryMediaArticleEO}
	 */
	public BCcGalleryMediaArticleEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getGalleryMediaArticleId();
	}

	/**
	 * Gets galleryMediaArticleId
	 *
	 * @return galleryMediaArticleId
	 */
	public BCcDataId getGalleryMediaArticleId() {
		return galleryMediaArticleId;
	}

	/**
	 * Gets galleryMedia
	 *
	 * @return galleryMedia
	 */
	public BCcGalleryMediaEO getGalleryMedia() {
		return galleryMedia;
	}

	/**
	 * Sets galleryMedia
	 *
	 * @param aGalleryMedia galleryMedia
	 */
	public void setGalleryMedia(BCcGalleryMediaEO aGalleryMedia) {
		galleryMedia = aGalleryMedia;
	}

	/**
	 * Gets article
	 *
	 * @return article
	 */
	public BCcArticleEO getArticle() {
		return article;
	}

	/**
	 * Sets article
	 *
	 * @param aArticle article
	 */
	public void setArticle(BCcArticleEO aArticle) {
		article = aArticle;
	}

	/**
	 * @return article id
	 */
	public BCcDataId getArticleId() {
		if (article == null) {
			return null;
		}
		return article.getArticleId();
	}

	/**
	 * Gets galleryMediaArticleActivityCollection
	 *
	 * @return galleryMediaArticleActivityCollection
	 */
	public Collection<BCcGalleryMediaArticleActivityEO> getGalleryMediaArticleActivityCollection() {
		return galleryMediaArticleActivityCollection;
	}
}
