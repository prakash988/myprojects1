package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocTextBlockItemOTO}
 * </p>
 * <p>
 * Description: Promote action TOC text block item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 16:56
 */
@PlTO(idProperty = "tocTextBlockId")
public interface BCiPromoteActionTocTextBlockItemOTO extends BCiOutputDataObject {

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
