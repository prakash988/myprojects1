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
 * Title: {@link BCiGalleryModificationDataOTO}
 * </p>
 * <p>
 * Description: Gallery modification data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 17:01
 */
@PlTO
public interface BCiGalleryModificationDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the galleryId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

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
	 * @return keywords
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_LENGTH)
	String getKeywords();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return visible
	 */
	boolean isVisible();


	/**
	 * @return member user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.MEMBER_ID_NULLABLE)
	String getMemberUserName();

	/**
	 * @return the createdAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/* Activity permissions */

	/**
	 * Indicates whether the gallery can be deleted or not
	 *
	 * @return permission level for the "gallery" deletion
	 */
	BCnPermissionLevel getGalleryDeletionPermissionLevel();

}
