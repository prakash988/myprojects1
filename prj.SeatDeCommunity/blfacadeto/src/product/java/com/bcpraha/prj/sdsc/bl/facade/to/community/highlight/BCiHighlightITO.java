package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiHighlightITO}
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
 * @date 01.03.2019 9:41
 */
@PlTO
public interface BCiHighlightITO extends BCiInputDataObject {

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

}
