package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryInfoOTO}
 * </p>
 * <p>
 * Description: Gallery info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2019 15:21
 */
@PlTO(idProperty = "galleryId")
public interface BCiGalleryInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the gallery
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

	/**
	 * @return the thumbnail image id
	 */
	@Deprecated
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCcDataId getThumbnailImageId();

	/**
	 * @return thumbnail image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCiImageInfoOTO getThumbnailImage();

	/**
	 * @return the title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_LENGTH)
	String getGalleryName();

	/**
	 * @return the description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_LENGTH)
	String getGalleryDescription();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the visibility flag
	 */
	boolean isVisible();

}
