package com.bcpraha.prj.hdsm.common.to.meinefzg;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;

/**
 * <p>
 * Title: {@link BCiMeineFzgPortletBasicInfoOTO}
 * </p>
 * <p>
 * Description: OTO object which hold basic information for portlet of Meine Fahrzeuge module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 07:05:33
 */
@PlTO
public interface BCiMeineFzgPortletBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * @return permission level of portlet first component for filtering
	 */
	BCnPermissionLevel getFirstComponentPermissionLevel();

	/**
	 * List all possible combinations of values for first component and visibility for the second component.
	 * Calculated based on logged user roles.
	 * @return list of permissions for second component
	 */
	List<BCiKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> getSecondComponentPermissionLevels();

	/**
	 * @return allowed values for first component for filtering
	 */
	List<BCiKeyValueOTO<String, String>> getAllowedValuesForFirstComponent();

	/**
	 * @return default value for first component for filtering
	 */
	BCnMeineFzgPortletFilteringEntity getDefaultValueForFirstComponent();

	/**
	 * Default value for second component is created as key, value.
	 * In case data for region are return: key = region ID, value = region Name
	 * In case data for distrikt are return: key = distrikt ID, value = distrikt Name
	 * In case data for haendler are return: key = Haendler ID, value = <null>
	 *
	 * @return return data for second component
	 */
	BCiKeyValueOTO<String, String> getDefaultValueForSecondComponent();

}
