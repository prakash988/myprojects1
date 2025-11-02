package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPlanerManagementPermissionOTO}
 * </p>
 * <p>
 * Description: OTO with permission levels for the Haendler's views
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/5/19 4:26 PM
 */
@PlTO
public interface BCiPlanerManagementPermissionOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing to the category view
	 */
	/* LPTASK ladislav.nagy 19.10.2021 2:04  Rename the method name, it is no LW method. It will be necessary to make the change also in PL. */
	BCnPermissionLevel getViewLwPlanerBrowsePermissionLevel();

}
