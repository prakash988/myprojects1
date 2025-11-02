package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPortletBasicInfoOTO}
 * </p>
 * <p>
 * Description: OTO object which hold basic information for portlet
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 11:11 AM
 */
@PlTO
public interface BCiPortletBasicInfoOTO extends BCiOutputDataObject {
	/**
	 * Gets supported jahre for portlet
	 *
	 * @return supported jahre list
	 */
	List<Integer> getSupportedJahre();

	/**
	 * Gets information about if benutzer has haendler searching permission
	 *
	 * @return Permission level ENABLED/HIDDEN
	 */
	BCnPermissionLevel getSearchHaendlerPermissionLevel();

	/**
	 * @return timestamp representing the date and time for which where date calculated
	 */
	Date getCalculationDate();
}
