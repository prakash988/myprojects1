package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;

/**
 * <p>
 * Title: {@link BCiCommonPlanningSheetItemOTO}
 * </p>
 * <p>
 * Description: Common Planning Sheet Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.10.2021 9:39
 */
@PlTO
public interface BCiCommonPlanningSheetItemOTO extends BCiOutputDataObject {

	/**
	 * @return planning sheet id
	 */
	BCcDataId getPlanningSheetId();

	/**
	 * @return full planning sheet name
	 */
	String getPlanningSheetFullName();

	/**
	 * Gets planning sheet type
	 *
	 * @return planning sheet type
	 */
	BCnPlanningSheetType getPlanningSheetType();

	/**
	 * Gets data source type
	 *
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * Gets planning sheet state
	 *
	 * @return planning sheet state
	 */
	BCnPlanningSheetState getState();

	/**
	 * @return the name of the user who created the parameter
	 */
	String getCreatedByUserName();

	/**
	 * @return the date when the parameter was created
	 */
	Date getCreatedAt();

	/**
	 * @return the name of the user who modified the parameter
	 */
	String getChangedByUserName();

	/**
	 * @return the date when the parameter was modified
	 */
	Date getChangedAt();

	/**
	 * Indicates whether the planning sheet is among user favourites
	 *
	 * @return <code>true</code> if the planning sheet is among favourites; <code>false</code> otherwise
	 */
	boolean isFavourite();

	/* Permissions  */

	/**
	 * @return planning sheet permission level
	 */
	BCnPermissionLevel getViewPlanningSheetPermissionLevel();

	/**
	 * @return favourite toggling permission level
	 */
	BCnPermissionLevel getFavouriteFlagTogglingPermissionLevel();

}
