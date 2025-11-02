package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.LinkedList;
import java.util.List;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePreselectionType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;

/**
 * <p>
 * Title: {@link BCiMeineAnfrageTOHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 25-05-2023 08:34
 */
public interface BCiMeineAnfrageTOHelper {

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
	BCiMeineAnfragePortletDataRowOTO fillPortletDataRow(
			BCcgdMeineAnfragePortletDataRowOTO aDataRowOTO,
			BCnMeineAnfragePreselectionType aPreselectionType,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue,
			String aValue);

	LinkedList<BCnMeineAnfragePortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnMeineAnfragePortletFilteringEntity> aFilteringEntities,
			BCnBenutzerRolle aBCnBenutzerRolle);

	LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnMeineAnfragePortletFilteringEntity> aFilteringEntities);

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aFilteringEntity filtering entity
	 * @return filled TO
	 */
	BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity);

	List<BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnMeineAnfragePortletFilteringEntity> aListFilteringEntities);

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
	BCiMeineAnfragePortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdMeineAnfragePortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnMeineAnfragePortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities);

}
