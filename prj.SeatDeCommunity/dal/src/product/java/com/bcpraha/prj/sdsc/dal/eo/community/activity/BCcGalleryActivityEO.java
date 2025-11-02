package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryActivityEO}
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
@Table(name = BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME)
public class BCcGalleryActivityEO extends BCcActivityEO {

	@Nullable(BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.GALLERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.GALLERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.GALLERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ACTIVITY_ENTITY.GALLERY_ID_NULLABLE)
	private BCcGalleryEO gallery;

	/**
	 * Constructs {@link BCcGalleryActivityEO}
	 */
	public BCcGalleryActivityEO() {
	}

	/**
	 * Gets gallery
	 *
	 * @return gallery
	 */
	public BCcGalleryEO getGallery() {
		return gallery;
	}

	/**
	 * Sets gallery
	 *
	 * @param aGallery gallery
	 */
	public void setGallery(BCcGalleryEO aGallery) {
		gallery = aGallery;
	}
}
