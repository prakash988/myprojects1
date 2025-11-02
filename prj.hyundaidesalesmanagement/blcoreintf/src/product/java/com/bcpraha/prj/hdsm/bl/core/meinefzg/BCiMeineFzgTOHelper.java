package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import java.util.LinkedList;
import java.util.List;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPreselectionType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCigdMeineFzgBrowseOTO;

/**
 * <p>
 * Title: {@link BCiMeineFzgTOHelper}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:17:12
 */
public interface BCiMeineFzgTOHelper {

	/**
	 * Method for filling browse data into OTO obejct.
	 *
	 * @param aMeineFzgBrowseOTO meine fahrzeuge browse OTO obejct to be filled
	 * @param aBrowseItemList items in browse
	 * @param aTotalCount total count of items
	 * @return object with filled browse data
	 */
	BCigdMeineFzgBrowseOTO fillBrowseOTO(
			BCigdMeineFzgBrowseOTO aMeineFzgBrowseOTO,
			List<BCiMeineFzgBrowseItemOTO> aBrowseItemList,
			Long aTotalCount);

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aFilteringEntity filtering entity
	 * @return filled TO
	 */
	BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity);

	/**
	 * Fill one row in portlet
	 *
	 * @param aDataRowOTO data for row as OTO
	 * @param aPreselectionType preselection type with information about grid view type
	 * @param aFilteringEntity portlet filtering entity
	 * @param aSecondComponentValue portlet filtering entity value
	 * @param aValue value
	 * @return filled OTO
	 */
	BCiMeineFzgPortletDataRowOTO fillPortletDataRow(
			BCcgdMeineFzgPortletDataRowOTO aDataRowOTO,
			BCnMeineFzgPreselectionType aPreselectionType,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue,
			String aValue);

	/**
	 * Fill OTO with basic portlet info
	 *
	 * @param aPortletBasicInfoOTO OTO for basic portlet info
	 * @param aFirstComponentPermission permission for portlet first component
	 * @param aSecondComponentPermissions permissions for portlet second component (depends on values from first component)
	 * @param aDefaultValueForFirstComponent default value for portlet first component
	 * @param aDefaultValueForSecondComponent default value for portlet second component
	 * @param aFilteringEntities filtering entries
	 * @return filled OTO
	 */
	BCiMeineFzgPortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdMeineFzgPortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnMeineFzgPortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities);

	/**
	 * Fill list with OTO key/value
	 *
	 * @param aFilteringEntities list to be filled
	 * @param aBCnBenutzerRolle Benutzer rolle
	 * @return filled list
	 */
	LinkedList<BCnMeineFzgPortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnMeineFzgPortletFilteringEntity> aFilteringEntities,
			BCnBenutzerRolle aBCnBenutzerRolle);

	/**
	 * Convert list with OTO key/value
	 *
	 * @param aListToFill list to be filled with converted values
	 * @param aFilteringEntities source list to be converted
	 * @return filled list
	 */
	LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnMeineFzgPortletFilteringEntity> aFilteringEntities);

	/**
	 * Converts KeyValue list to BCiCommonString4ComboOTO list
	 * @param aKeyValueValues source list
	 * @return BCiCommonString4ComboOTO list
	 */
	List<BCiCommonString4ComboOTO> convertKeyValueListToStringList(
			List<BCiKeyValueOTO<String, String>> aKeyValueValues);

	/**
	 * Fill list of permission levels for second component of Meine Fahrzeuge module portlet.
	 *
	 * @param aPermissionListToFill filled list
	 * @param aListFilteringEntities list of filtering entities from first component
	 * @return filled list
	 */
	List<BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnMeineFzgPortletFilteringEntity> aListFilteringEntities);
}

