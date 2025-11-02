package com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate;

import java.util.LinkedList;
import java.util.List;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCigdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateTOHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
public interface BCiBluelinkAktivierungsrateTOHelper {

	BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO fillBrowseViewOTO(
			BCigdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO aHaendlerBrowseViewOTO,
			List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> aHaendlerDataList,
			Long aBluelinkAktivierungsrateFahrzeugeItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aBluelinkAktivierungsrateFahrzeugeListExportPermissionLevel);

	/**
	 * Fill list of permission levels for second component of Meine Fahrzeuge module portlet.
	 *
	 * @param aPermissionListToFill filled list
	 * @param aListFilteringEntities list of filtering entities from first component
	 * @return filled list
	 */
	List<BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnBluelinkAktivierungsratePortletFilteringEntity> aListFilteringEntities);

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
	BCiBluelinkAktivierungsratePortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdBluelinkAktivierungsratePortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnBluelinkAktivierungsratePortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities);

	/**
	 * Fill list with OTO key/value
	 *
	 * @param aFilteringEntities list to be filled
	 * @param aBCnBenutzerRolle Benutzer rolle
	 * @return filled list
	 */
	LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> aFilteringEntities,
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
			LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> aFilteringEntities);

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aFilteringEntity filtering entity
	 * @return filled TO
	 */
	BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity);


}
