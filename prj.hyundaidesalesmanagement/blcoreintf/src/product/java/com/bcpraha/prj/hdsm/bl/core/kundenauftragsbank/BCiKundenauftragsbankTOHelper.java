package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import java.util.LinkedList;
import java.util.List;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCcgdKundenauftragsbankPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCigdKundenauftragsbankFahrzeugeBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankTOHelper}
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
 * @author vaclav.pustejovsky
 * @date 23.11.2022 9:09
 */
public interface BCiKundenauftragsbankTOHelper {

	BCigdKundenauftragsbankFahrzeugeBrowseViewOTO fillBrowseViewOTO(
			BCigdKundenauftragsbankFahrzeugeBrowseViewOTO aHaendlerBrowseViewOTO,
			List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> aHaendlerDataList,
			Long aKundenauftragsbankFahrzeugeItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aKundenauftragsbankFahrzeugeListExportPermissionLevel);

	/**
	 * Fill list of permission levels for second component of Meine Fahrzeuge module portlet.
	 *
	 * @param aPermissionListToFill filled list
	 * @param aListFilteringEntities list of filtering entities from first component
	 * @return filled list
	 */
	List<BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnKundenauftragsbankPortletFilteringEntity> aListFilteringEntities);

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
	BCiKundenauftragsbankPortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdKundenauftragsbankPortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnKundenauftragsbankPortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities);

	/**
	 * Fill list with OTO key/value
	 *
	 * @param aFilteringEntities list to be filled
	 * @param aBCnBenutzerRolle Benutzer rolle
	 * @return filled list
	 */
	LinkedList<BCnKundenauftragsbankPortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnKundenauftragsbankPortletFilteringEntity> aFilteringEntities,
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
			LinkedList<BCnKundenauftragsbankPortletFilteringEntity> aFilteringEntities);

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aFilteringEntity filtering entity
	 * @return filled TO
	 */
	BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity);


}
