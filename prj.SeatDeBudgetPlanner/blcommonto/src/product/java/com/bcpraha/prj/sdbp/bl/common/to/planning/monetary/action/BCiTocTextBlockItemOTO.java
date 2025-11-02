package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiTocTextBlockItemOTO}
 * </p>
 * <p>
 * Description: TOC text block
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 12:31
 */
@PlTO(idProperty = "tocTextBlockId")
@BlTO
public interface BCiTocTextBlockItemOTO extends BCiSelectableItemOTO, BCiOutputDataObject {

	/**
	 * Gets toc text block id.
	 *
	 * @return the toc text block id
	 */
	BCcDataId getTocTextBlockId();

	/**
	 * Gets toc text block code.
	 *
	 * @return the toc text block code
	 */
	String getTocTextBlockCode();

	/**
	 * Gets toc category name.
	 *
	 * @return the toc category name
	 */
	String getTocCategoryName();

	/**
	 * Gets keyword.
	 *
	 * @return the keyword
	 */
	String getKeyword();

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	boolean isActive();

	/**
	 * @return is used
	 */
	boolean isUsed();

	/**
	 * Is for internal boolean.
	 *
	 * @return the boolean
	 */
	boolean isForInternal();

	/**
	 * Is for dealer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForDealer();

	/**
	 * Is for customer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForCustomer();

	/**
	 * Gets formatted text.
	 *
	 * @return the formatted text
	 */
	String getFormattedText();

	/**
	 * Gets plain text.
	 *
	 * @return the plain text
	 */
	String getPlainText();

	/**
	 * "Is important" flag.
	 *
	 * @return the boolean
	 */
	Boolean getIsImportant();

	/**
	 * Gets created by user name.
	 *
	 * @return the name of the user who created the action
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return the date when the action was created
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return the name of the user who modified the action
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return the date when the action was modified
	 */
	Date getChangedAt();

}
