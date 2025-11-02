package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiGalleryDetailOTO}
 * </p>
 * <p>
 * Description: Gallery detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.04.2019 16:46
 */
@PlTO
public interface BCiGalleryDetailOTO extends BCiGalleryInfoOTO, BCiVersionable {

	/**
	 * @return is favourite
	 */
	boolean isFavourite();

	/**
	 * @return the gallery media record position (optional)
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getGalleryMediaRecordPosition();

	/**
	 * @return the article record position (optional)
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getGalleryMediaArticleRecordPosition();

	/* Activity permissions */

	/**
	 * Indicates whether a new "gallery media" can be created or not
	 *
	 * @return permission level for the "gallery media" creation
	 */
	BCnPermissionLevel getGalleryMediaCreationPermissionLevel();

	/**
	 * Indicates whether the gallery can be modified or not
	 *
	 * @return permission level for the "gallery" modified
	 */
	BCnPermissionLevel getGalleryModificationPermissionLevel();

	/**
	 * Indicates whether the gallery can be deleted or not
	 *
	 * @return permission level for the "gallery" deletion
	 */
	BCnPermissionLevel getGalleryDeletionPermissionLevel();

	/**
	 * Indicates whether the gallery "activity" can be toggled or not
	 *
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getGalleryActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the gallery "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getGalleryVisibilityTogglingPermissionLevel();

	/**
	 * @return Gallery favorite flag toggling permission level
	 */
	BCnPermissionLevel getGalleryFavouriteFlagTogglingPermissionLevel();

}
