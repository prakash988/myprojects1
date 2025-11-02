package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiGalleryMediaModificationDataOTO}
 * </p>
 * <p>
 * Description: Gallery media modification data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2019 15:03
 */
@PlTO
public interface BCiGalleryMediaModificationDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return gallery media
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
	 * @return media description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	String getMediaDescription();

	/**
	 * @return the identifier of the thumbnail image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	BCcDataId getThumbnailImageId();

	/**
	 * @return is main media
	 */
	boolean isMainMedia();

	/**
	 * @return member user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEMBER_ID_NULLABLE)
	String getMemberUserName();

	/**
	 * @return the createdAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/* Field modification permissions */

	/**
	 * Indicates whether the "is main media" field can be modified or not
	 *
	 * @return permission level for the "is main media" field modification
	 */
	BCnPermissionLevel getIsMainMediaFieldModificationPermissionLevel();

	/* Activity permissions */

	/**
	 * Indicates whether the gallery media can be deleted or not
	 *
	 * @return permission level for the "gallery media" deletion
	 */
	BCnPermissionLevel getGalleryMediaDeletionPermissionLevel();

}
