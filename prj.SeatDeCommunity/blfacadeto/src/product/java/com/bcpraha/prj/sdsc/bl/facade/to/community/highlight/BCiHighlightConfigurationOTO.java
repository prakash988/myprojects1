package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import java.util.Date;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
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
 * Title: {@link BCiHighlightConfigurationOTO}
 * </p>
 * <p>
 * Description: Highlight configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 9:39
 */
@PlTO
public interface BCiHighlightConfigurationOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the highlightId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_NULLABLE)
	BCcDataId getHighlightId();

	/**
	 * @return the title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_LENGTH)
	String getTitle();

	/**
	 * @return the text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getText();

	/**
	 * @return the imageId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_NULLABLE)
	BCcDataId getImageId();

	/**
	 * @return the linkUrl
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_LENGTH)
	String getLinkUrl();

	/**
	 * Indicates whether the highlight is active.
	 *
	 * @return <code>true</code> if the highlight is active
	 */
	boolean isActive();

	/**
	 * @return sort order
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SORT_ORDER_NULLABLE)
	@Min(1)
	@Max(100)
	Integer getSortOrder();

	/**
	 * @return change by user name
	 */
	String getChangeByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();

	/* Action permissions */

	/**
	 * @return highlight creation permission level
	 */
	BCnPermissionLevel getHighlightModificationPermissionLevel();

	/**
	 * @return highlight creation permission level
	 */
	BCnPermissionLevel getHighlightDeletionPermissionLevel();

}
