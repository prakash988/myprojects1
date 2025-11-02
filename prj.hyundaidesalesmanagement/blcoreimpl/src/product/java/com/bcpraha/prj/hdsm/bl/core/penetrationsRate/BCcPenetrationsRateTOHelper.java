package com.bcpraha.prj.hdsm.bl.core.penetrationsRate;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCigdPenetrationsRateFahrzeugeBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateTOHelper}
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
public class BCcPenetrationsRateTOHelper extends BCcCommonTOHelper implements BCiPenetrationsRateTOHelper {
	@Override
	public BCigdPenetrationsRateFahrzeugeBrowseViewOTO fillBrowseViewOTO(
			BCigdPenetrationsRateFahrzeugeBrowseViewOTO aPenetrationsRateFahrzeugeBrowseViewOTO,
			List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> aPenetrationsRateFahrzeugeDataList,
			Long aPenetrationsRateFahrzeugeItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aPenetrationsRateFahrzeugeListExportPermissionLevel) {

		fillBaseDataList(aPenetrationsRateFahrzeugeBrowseViewOTO, aPenetrationsRateFahrzeugeDataList, aPenetrationsRateFahrzeugeItemCount);

		aPenetrationsRateFahrzeugeBrowseViewOTO.setPenetrationsRateFahrzeugeListExportPermissionLevel(aPenetrationsRateFahrzeugeListExportPermissionLevel);

		return aPenetrationsRateFahrzeugeBrowseViewOTO;
	}

	@Override
	public BCiPenetrationsRatePortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdPenetrationsRatePortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnPenetrationsRatePortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnPenetrationsRatePortletFilteringEntity aDefaultValueForFirstComponent,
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
	public LinkedList<BCnPenetrationsRatePortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnPenetrationsRatePortletFilteringEntity> aFilteringEntities, BCnBenutzerRolle aBCnBenutzerRolle) {
		switch (aBCnBenutzerRolle) {
		case DISTRICT_DIRECTOR:
		case REGION_DIRECTOR:
		case SYS_ADM:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			aFilteringEntities.add(BCnPenetrationsRatePortletFilteringEntity.HAENDLERNETZ_GESAMT);
			aFilteringEntities.add(BCnPenetrationsRatePortletFilteringEntity.REGION);
			aFilteringEntities.add(BCnPenetrationsRatePortletFilteringEntity.DISTRIKT);
			aFilteringEntities.add(BCnPenetrationsRatePortletFilteringEntity.HAENDLER);
			break;
		case DEALER:
			aFilteringEntities.add(BCnPenetrationsRatePortletFilteringEntity.HAENDLER);
			break;
		default:
			// nothing to do
		}
		return aFilteringEntities;
	}

	@Override
	public LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnPenetrationsRatePortletFilteringEntity> aFilteringEntities) {

		if (aFilteringEntities != null) {
			aFilteringEntities.forEach(filteringEntityToConvert -> aListToFill.add(fillFilteringEntity(new BCcgdKeyValueOTO<>(), filteringEntityToConvert)));
		}

		return aListToFill;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnPenetrationsRatePortletFilteringEntity aFilteringEntity) {
		aKeyValueOTO.setId(aFilteringEntity.getName());
		aKeyValueOTO.setText(BCsLocalizator.getText(aFilteringEntity.getLocalizationKey()));
		return aKeyValueOTO;
	}


	@Override
	public List<BCigdKeyValueOTO<BCnPenetrationsRatePortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnPenetrationsRatePortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnPenetrationsRatePortletFilteringEntity> aListFilteringEntities) {
		for (BCnPenetrationsRatePortletFilteringEntity filteringEntity : aListFilteringEntities) {
			BCigdKeyValueOTO<BCnPenetrationsRatePortletFilteringEntity, BCnPermissionLevel> filteringPermission = new BCcgdKeyValueOTO<>();
			filteringPermission.setId(filteringEntity);
			filteringPermission.setText(
					filteringEntity == BCnPenetrationsRatePortletFilteringEntity.HAENDLERNETZ_GESAMT ?
							BCnPermissionLevel.HIDDEN :
							BCnPermissionLevel.ENABLED
			);
			aPermissionListToFill.add(filteringPermission);
		}
		return aPermissionListToFill;
	}

}
