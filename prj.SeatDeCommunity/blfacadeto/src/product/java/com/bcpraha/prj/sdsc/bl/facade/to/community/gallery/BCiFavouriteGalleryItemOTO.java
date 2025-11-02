package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFavouriteGalleryItemOTO}
 * </p>
 * <p>
 * Description: Favourite gallery item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2019 15:42
 */
@PlTO(idProperty = "galleryId")
public interface BCiFavouriteGalleryItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the gallery
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

	/**
	 * @return the thumbnail image id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCcDataId getThumbnailImageId();

	/**
	 * @return the title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_LENGTH)
	String getGalleryName();

	/**
	 * @return the item count
	 */
	@NotNull
	Integer getMediaCount();

}
