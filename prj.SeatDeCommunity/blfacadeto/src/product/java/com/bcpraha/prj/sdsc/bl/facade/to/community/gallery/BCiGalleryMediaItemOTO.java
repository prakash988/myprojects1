package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryMediaItemOTO}
 * </p>
 * <p>
 * Description: Gallery media item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.04.2019 16:57
 */
@PlTO(idProperty = "galleryMediaId")
public interface BCiGalleryMediaItemOTO extends BCiGalleryMediaInfoOTO, BCiVersionable {

	/**
	 * @return the image id
	 */
	@Deprecated
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_NULLABLE)
	BCcDataId getImageId();

	/**
	 * @return image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_NULLABLE)
	BCiImageInfoOTO getImage();

	/**
	 * @return the like count
	 */
	@NotNull
	Integer getLikeCount();

	/**
	 * @return the article count
	 */
	@NotNull
	Integer getArticleCount();

	/* Activity permissions */

	/**
	 * Indicates whether the gallery media can be modified or not
	 *
	 * @return permission level for the "gallery media" modification
	 */
	BCnPermissionLevel getGalleryMediaModificationPermissionLevel();

	/**
	 * Indicates whether the gallery media can be deleted or not
	 *
	 * @return permission level for the "gallery media" deletion
	 */
	BCnPermissionLevel getGalleryMediaDeletionPermissionLevel();

	/**
	 * Indicates whether the gallery media "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getGalleryMediaVisibilityTogglingPermissionLevel();

	/**
	 * Indicates whether a "gallery media" can be marked as "like" or not
	 *
	 * @return permission level for the "gallery media liking"
	 */
	BCnPermissionLevel getGalleryMediaLikingPermissionLevel();

	/**
	 * Indicates whether a "gallery media article list" can be viewed
	 *
	 * @return permission level for the "gallery media article list" viewing
	 */
	BCnPermissionLevel getGalleryMediaArticleListViewingPermissionLevel();

	/**
	 * Indicates whether a new "article" can be created or not
	 *
	 * @return permission level for the "article" creation (reply)
	 */
	BCnPermissionLevel getGalleryMediaArticleCreationPermissionLevel();

}
