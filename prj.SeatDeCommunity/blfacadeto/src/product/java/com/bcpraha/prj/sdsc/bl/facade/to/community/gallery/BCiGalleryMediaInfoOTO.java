package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryMediaInfoOTO}
 * </p>
 * <p>
 * Description: Gallery media info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2019 9:58
 */
@PlTO(idProperty = "galleryMediaId")
public interface BCiGalleryMediaInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the gallery
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

	/**
	 * @return gallery media id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	BCcDataId getGalleryMediaId();

	/**
	 * @return media name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_LENGTH)
	String getMediaName();

	/**
	 * @return media name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	String getMediaDescription();

	/**
	 * @return the thumbnail image id
	 */
	@Deprecated
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCcDataId getThumbnailImageId();

	/**
	 * @return thumbnail image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCiImageInfoOTO getThumbnailImage();

	/**
	 * @return the visibility flag
	 */
	boolean isVisible();

	/**
	 * @return the main media flag
	 */
	boolean isMainMedia();

	/**
	 * @return the author of the gallery
	 */
	@Valid
	@NotNull
	BCiMemberInfoOTO getAuthor();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

}
