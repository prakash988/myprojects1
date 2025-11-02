package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPlanningDataOTO}
 * </p>
 * <p>
 * Description: Planning Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 06.09.2021 14:07
 */
@PlTO
public interface BCiPlanningDataOTO extends BCiOutputDataObject {

	/**
	 * Gets planning tree configuration id.
	 *
	 * @return the planning tree configuration id
	 */
	BCcDataId getPlanningTreeConfigurationId();

	/**
	 * Gets planning year list
	 *
	 * @return planning year list
	 */
	List<BCiPlanningYearItemOTO> getPlanningYearList();

	/**
	 * Gets favourite planning sheet item list
	 *
	 * @return favourite planning sheet item list
	 */
	List<BCiFavouritePlanningSheetItemOTO> getFavouritePlanningSheetItemList();

	/**
	 * Gets planning sheet visit history item list
	 *
	 * @return Gets planning sheet visit history item list
	 */
	List<BCiPlanningSheetVisitHistoryItemOTO> getPlanningSheetVisitHistoryList();

	/**
	 * Gets published planning sheet item list
	 *
	 * @return favourite planning sheet item list
	 */
	List<BCiPublishedPlanningSheetItemOTO> getPublishedPlanningSheetItemList();

	/* Permissions */

	/**
	 * Gets planning year creation permission level
	 *
	 * @return planning year creation permission level
	 */
	BCnPermissionLevel getPlanningYearCreationPermissionLevel();

}
