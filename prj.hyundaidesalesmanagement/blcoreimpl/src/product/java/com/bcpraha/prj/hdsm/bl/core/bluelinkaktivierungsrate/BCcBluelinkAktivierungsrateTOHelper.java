package com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCigdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateTOHelper}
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
 * @date 28.06.2023
 */

@Service
public class BCcBluelinkAktivierungsrateTOHelper extends BCcCommonTOHelper implements BCiBluelinkAktivierungsrateTOHelper {
	@Override
	public BCigdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO fillBrowseViewOTO(
			BCigdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO aBluelinkAktivierungsrateFahrzeugeBrowseViewOTO,
			List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> aBluelinkAktivierungsrateFahrzeugeDataList,
			Long aBluelinkAktivierungsrateFahrzeugeItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aBluelinkAktivierungsrateFahrzeugeListExportPermissionLevel) {

		fillBaseDataList(aBluelinkAktivierungsrateFahrzeugeBrowseViewOTO, aBluelinkAktivierungsrateFahrzeugeDataList, aBluelinkAktivierungsrateFahrzeugeItemCount);

		aBluelinkAktivierungsrateFahrzeugeBrowseViewOTO.setBluelinkAktivierungsrateFahrzeugeListExportPermissionLevel(aBluelinkAktivierungsrateFahrzeugeListExportPermissionLevel);

		return aBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
	}

	@Override
	public BCiBluelinkAktivierungsratePortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdBluelinkAktivierungsratePortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnBluelinkAktivierungsratePortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities) {

		aPortletBasicInfoOTO.setFirstComponentPermissionLevel(aFirstComponentPermission);
		aPortletBasicInfoOTO.setSecondComponentPermissionLevels(aSecondComponentPermissions);
		aPortletBasicInfoOTO.setAllowedValuesForFirstComponent(aFilteringEntities);
		aPortletBasicInfoOTO.setDefaultValueForFirstComponent(aDefaultValueForFirstComponent);
		aPortletBasicInfoOTO.setDefaultValueForSecondComponent(aDefaultValueForSecondComponent);
		return aPortletBasicInfoOTO;
	}

	@Override
	public LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> aFilteringEntities, BCnBenutzerRolle aBCnBenutzerRolle) {
		switch (aBCnBenutzerRolle) {
		case DISTRICT_DIRECTOR:
		case REGION_DIRECTOR:
		case SYS_ADM:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			aFilteringEntities.add(BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLERNETZ_GESAMT);
			aFilteringEntities.add(BCnBluelinkAktivierungsratePortletFilteringEntity.REGION);
			aFilteringEntities.add(BCnBluelinkAktivierungsratePortletFilteringEntity.DISTRIKT);
			aFilteringEntities.add(BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER);
			break;
		case DEALER:
			aFilteringEntities.add(BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER);
			break;
		default:
			// nothing to do
		}
		return aFilteringEntities;
	}

	@Override
	public LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> aFilteringEntities) {

		if (aFilteringEntities != null) {
			aFilteringEntities.forEach(filteringEntityToConvert -> aListToFill.add(fillFilteringEntity(new BCcgdKeyValueOTO<>(), filteringEntityToConvert)));
		}

		return aListToFill;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity) {
		aKeyValueOTO.setId(aFilteringEntity.getName());
		aKeyValueOTO.setText(BCsLocalizator.getText(aFilteringEntity.getLocalizationKey()));
		return aKeyValueOTO;
	}


	@Override
	public List<BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnBluelinkAktivierungsratePortletFilteringEntity> aListFilteringEntities) {
		for (BCnBluelinkAktivierungsratePortletFilteringEntity filteringEntity : aListFilteringEntities) {
			BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel> filteringPermission = new BCcgdKeyValueOTO<>();
			filteringPermission.setId(filteringEntity);
			filteringPermission.setText(
					filteringEntity == BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLERNETZ_GESAMT ?
							BCnPermissionLevel.HIDDEN :
							BCnPermissionLevel.ENABLED
			);
			aPermissionListToFill.add(filteringPermission);
		}
		return aPermissionListToFill;
	}

}
