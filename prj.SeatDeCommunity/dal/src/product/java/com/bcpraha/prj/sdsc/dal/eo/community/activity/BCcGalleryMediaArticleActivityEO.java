package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaArticleActivityEO}
 * </p>
 * <p>
 * Description: Gallery media activity EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 3. 2019 23:20:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME)
public class BCcGalleryMediaArticleActivityEO extends BCcActivityEO {

	@Nullable(BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.GALLERY_MEDIA_ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GMA_ACTIVITY_ENTITY.GALLERY_MEDIA_ARTICLE_ID_NULLABLE)
	private BCcGalleryMediaArticleEO galleryMediaArticle;

	/**
	 * Constructs {@link BCcGalleryMediaArticleActivityEO}
	 */
	public BCcGalleryMediaArticleActivityEO() {
	}

	/**
	 * Gets galleryMediaArticle
	 *
	 * @return galleryMediaArticle
	 */
	public BCcGalleryMediaArticleEO getGalleryMediaArticle() {
		return galleryMediaArticle;
	}

	/**
	 * Sets galleryMediaArticle
	 *
	 * @param aGalleryMediaArticle galleryMediaArticle
	 */
	public void setGalleryMediaArticle(BCcGalleryMediaArticleEO aGalleryMediaArticle) {
		galleryMediaArticle = aGalleryMediaArticle;
	}
}
