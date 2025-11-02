package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCcgdKundenauftragsbankPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCigdKundenauftragsbankFahrzeugeBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankTOHelper}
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
 * @date 23.11.2022 9:11
 */

@Service
public class BCcKundenauftragsbankTOHelper extends BCcCommonTOHelper implements BCiKundenauftragsbankTOHelper {

	@Override
	public BCigdKundenauftragsbankFahrzeugeBrowseViewOTO fillBrowseViewOTO(
			BCigdKundenauftragsbankFahrzeugeBrowseViewOTO aKundenauftragsbankFahrzeugeBrowseViewOTO,
			List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> aKundenauftragsbankFahrzeugeDataList,
			Long aKundenauftragsbankFahrzeugeItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aKundenauftragsbankFahrzeugeListExportPermissionLevel) {

		fillBaseDataList(aKundenauftragsbankFahrzeugeBrowseViewOTO, aKundenauftragsbankFahrzeugeDataList, aKundenauftragsbankFahrzeugeItemCount);

		aKundenauftragsbankFahrzeugeBrowseViewOTO.setKundenauftragsbankFahrzeugeListExportPermissionLevel(aKundenauftragsbankFahrzeugeListExportPermissionLevel);

		return aKundenauftragsbankFahrzeugeBrowseViewOTO;
	}

	@Override
	public BCiKundenauftragsbankPortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdKundenauftragsbankPortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnKundenauftragsbankPortletFilteringEntity aDefaultValueForFirstComponent,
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
	public LinkedList<BCnKundenauftragsbankPortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnKundenauftragsbankPortletFilteringEntity> aFilteringEntities, BCnBenutzerRolle aBCnBenutzerRolle) {
		switch (aBCnBenutzerRolle) {
		case DISTRICT_DIRECTOR:
		case REGION_DIRECTOR:
		case SYS_ADM:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			aFilteringEntities.add(BCnKundenauftragsbankPortletFilteringEntity.HAENDLERNETZ_GESAMT);
			aFilteringEntities.add(BCnKundenauftragsbankPortletFilteringEntity.REGION);
			aFilteringEntities.add(BCnKundenauftragsbankPortletFilteringEntity.DISTRIKT);
			aFilteringEntities.add(BCnKundenauftragsbankPortletFilteringEntity.HAENDLER);
			break;
		case DEALER:
			aFilteringEntities.add(BCnKundenauftragsbankPortletFilteringEntity.HAENDLER);
			break;
		default:
			// nothing to do
		}
		return aFilteringEntities;
	}

	@Override
	public LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnKundenauftragsbankPortletFilteringEntity> aFilteringEntities) {

		if (aFilteringEntities != null) {
			aFilteringEntities.forEach(filteringEntityToConvert -> aListToFill.add(fillFilteringEntity(new BCcgdKeyValueOTO<>(), filteringEntityToConvert)));
		}

		return aListToFill;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity) {
		aKeyValueOTO.setId(aFilteringEntity.getName());
		aKeyValueOTO.setText(BCsLocalizator.getText(aFilteringEntity.getLocalizationKey()));
		return aKeyValueOTO;
	}


	@Override
	public List<BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnKundenauftragsbankPortletFilteringEntity> aListFilteringEntities) {
		for (BCnKundenauftragsbankPortletFilteringEntity filteringEntity : aListFilteringEntities) {
			BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel> filteringPermission = new BCcgdKeyValueOTO<>();
			filteringPermission.setId(filteringEntity);
			filteringPermission.setText(
					filteringEntity == BCnKundenauftragsbankPortletFilteringEntity.HAENDLERNETZ_GESAMT ?
							BCnPermissionLevel.HIDDEN :
							BCnPermissionLevel.ENABLED
			);
			aPermissionListToFill.add(filteringPermission);
		}
		return aPermissionListToFill;
	}

}
