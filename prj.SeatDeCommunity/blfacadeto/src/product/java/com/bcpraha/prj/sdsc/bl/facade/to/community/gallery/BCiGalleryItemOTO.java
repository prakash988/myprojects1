package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiGalleryItemOTO}
 * </p>
 * <p>
 * Description: Gallery item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2019 15:22
 */
@PlTO(idProperty = "galleryId")
public interface BCiGalleryItemOTO extends BCiGalleryInfoOTO, BCiVersionable {

	/**
	 * @return is favourite
	 */
	boolean isFavourite();

	/**
	 * @return the article count
	 */
	@NotNull
	Integer getArticleCount();

	/**
	 * @return the item count
	 */
	@NotNull
	Integer getMediaCount();

	/* Permissions */

	/**
	 * @return Gallery modification permission level
	 */
	@NotNull
	BCnPermissionLevel getGalleryModificationPermissionLevel();

	/**
	 * @return Gallery deletion permission level
	 */
	@NotNull
	BCnPermissionLevel getGalleryDeletionPermissionLevel();

	/**
	 * @return Gallery activity toggling permission level
	 */
	@NotNull
	BCnPermissionLevel getGalleryActivityTogglingPermissionLevel();

	/**
	 * @return Gallery visibility toggling permission level
	 */
	@NotNull
	BCnPermissionLevel getGalleryVisibilityTogglingPermissionLevel();

	/**
	 * @return Gallery favorite flag toggling permission level
	 */
	@NotNull
	BCnPermissionLevel getGalleryFavouriteFlagTogglingPermissionLevel();

}
