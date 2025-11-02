package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiHighlightOTO}
 * </p>
 * <p>
 * Description: Highlight OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.03.2019 15:37
 */
@PlTO
public interface BCiHighlightOTO extends BCiOutputDataObject {

	/**
	 * @return the highlight id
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
	 * @return the linkUrl
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_LENGTH)
	String getLinkUrl();

	/**
	 * @return is internal link
	 */
	boolean isInternalLink();

	/**
	 * @return the imageId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_NULLABLE)
	BCcDataId getImageId();

	/**
	 * @return image height
	 */
	Integer getImageOriginalHeight();

	/**
	 * @return image height
	 */
	Integer getImageOriginalWidth();

}
