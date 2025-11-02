package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPublishedPromoteActionOverviewOTO}
 * </p>
 * <p>
 * Description: the published promote action overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.10.2023
 */
@PlTO
public interface BCiPublishedPromoteActionOverviewOTO extends BCiOutputDataObject {

	/**
 	 * @return the start date of the "published date" filter
	 */
	@NotNull
	Date getPublishedSince();

	/**
	 * @return the end date of the "published date" filter
	 */
	@NotNull
	Date getPublishedUntil();

	/**
	 * Gets number of the promote actions
	 *
	 * @return number of the promote actions
	 */
	@NotNull
	Integer getPromoteActionCount();

	/* Action permissions */

	/**
	 * Gets view promote action list permission level
	 *
	 * @return view promote action list permission level
	 */
	BCnPermissionLevel getViewPromoteActionListPermissionLevel();

}
