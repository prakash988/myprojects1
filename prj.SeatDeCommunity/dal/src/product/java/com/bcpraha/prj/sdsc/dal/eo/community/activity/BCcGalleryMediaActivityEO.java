package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaActivityEO}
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
@Table(name = BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME)
public class BCcGalleryMediaActivityEO extends BCcActivityEO {

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ACTIVITY_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	private BCcGalleryMediaEO galleryMedia;

	/**
	 * Constructs {@link BCcGalleryMediaActivityEO}
	 */
	public BCcGalleryMediaActivityEO() {
	}

	/**
	 * @return the galleryMedia
	 */
	public BCcGalleryMediaEO getGalleryMedia() {
		return galleryMedia;
	}

	/**
	 * @param aGalleryMedia the galleryMedia
	 */
	public void setGalleryMedia(BCcGalleryMediaEO aGalleryMedia) {
		galleryMedia = aGalleryMedia;
	}
}
