package com.bcpraha.prj.sdsc.bl.common.to.community.highlight;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHighlightItemOTO}
 * </p>
 * <p>
 * Description: Highlight item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 9:45
 */
@PlTO(idProperty = "highlightId")
@BlTO
public interface BCiHighlightItemOTO extends BCiOutputDataObject {

	/**
	 * @return the highlightId
	 */
	BCcDataId getHighlightId();

	/**
	 * @return the title
	 */
	String getTitle();

	/**
	 * @return the text
	 */
	String getText();

	/**
	 * @return the imageId
	 */
	BCcDataId getImageId();

	/**
	 * @return the linkUrl
	 */
	String getLinkUrl();

	/**
	 * @return the active
	 */
	boolean isActive();

	/**
	 * @return the sortOrder
	 */
	Integer getSortOrder();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();

}
