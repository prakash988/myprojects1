package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPreselectionType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCigdMeineFzgBrowseOTO;

/**
 * <p>
 * Title: {@link BCcMeineFzgTOHelper}
 * </p>
 * <p>
 * Description: TO helper of Meine Fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.11.2019 07:30:09
 */
@Service
public class BCcMeineFzgTOHelper extends BCcCommonTOHelper implements BCiMeineFzgTOHelper {

	@Override
	public BCigdMeineFzgBrowseOTO fillBrowseOTO(
			BCigdMeineFzgBrowseOTO aMeineFzgBrowseOTO,
			List<BCiMeineFzgBrowseItemOTO> aBrowseItemList,
			Long aTotalCount) {

		fillBaseDataList(aMeineFzgBrowseOTO, aBrowseItemList, aTotalCount);
		return aMeineFzgBrowseOTO;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity) {
		aKeyValueOTO.setId(aFilteringEntity.getName());
		aKeyValueOTO.setText(BCsLocalizator.getText(aFilteringEntity.getLocalizationKey()));
		return aKeyValueOTO;
	}

	@Override
	public BCiMeineFzgPortletDataRowOTO fillPortletDataRow(
			BCcgdMeineFzgPortletDataRowOTO aDataRowOTO,
			BCnMeineFzgPreselectionType aPreselectionType,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue,
			String aValue) {
		aDataRowOTO.setViewType(aPreselectionType.getGridViewType());
		aDataRowOTO.setMainRow(aPreselectionType.isMain());
		aDataRowOTO.setLabel(aPreselectionType.getText());
		aDataRowOTO.setFilteringEntity(aFilteringEntity);
		aDataRowOTO.setSecondComponentValue(aSecondComponentValue);
		aDataRowOTO.setValue(aValue);
		return aDataRowOTO;
	}

	@Override
	public BCiMeineFzgPortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdMeineFzgPortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnMeineFzgPortletFilteringEntity aDefaultValueForFirstComponent,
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
	public LinkedList<BCnMeineFzgPortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnMeineFzgPortletFilteringEntity> aFilteringEntities, BCnBenutzerRolle aBCnBenutzerRolle) {
		switch (aBCnBenutzerRolle) {
		case DISTRICT_DIRECTOR:
		case REGION_DIRECTOR:
		case SYS_ADM:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.HAENDLERNETZ_GESAMT);
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.REGION);
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.DISTRIKT);
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE);
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.HAENDLER);
			break;
		case DEALER:
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE);
			aFilteringEntities.add(BCnMeineFzgPortletFilteringEntity.HAENDLER);
			break;
		default:
			// nothing to do
		}
		return aFilteringEntities;
	}

	@Override
	public LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnMeineFzgPortletFilteringEntity> aFilteringEntities) {

		if (aFilteringEntities != null) {
			aFilteringEntities.forEach(filteringEntityToConvert -> aListToFill.add(fillFilteringEntity(new BCcgdKeyValueOTO<>(), filteringEntityToConvert)));
		}

		return aListToFill;
	}

	@Override
	public List<BCiCommonString4ComboOTO> convertKeyValueListToStringList(List<BCiKeyValueOTO<String, String>> aKeyValueValues) {
		List<BCiCommonString4ComboOTO> result = new ArrayList<>(aKeyValueValues.size());
		for (BCiKeyValueOTO<String, String> keyValue : aKeyValueValues) {
			BCcgdCommonString4ComboOTO textValue = new BCcgdCommonString4ComboOTO();
			textValue.setText(keyValue.getText());
			result.add(textValue);
		}

		return result;
	}

	@Override
	public List<BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnMeineFzgPortletFilteringEntity> aListFilteringEntities) {
		for (BCnMeineFzgPortletFilteringEntity filteringEntity : aListFilteringEntities) {
			BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel> filteringPermission = new BCcgdKeyValueOTO<>();
			filteringPermission.setId(filteringEntity);
			filteringPermission.setText(
					filteringEntity == BCnMeineFzgPortletFilteringEntity.HAENDLERNETZ_GESAMT ?
							BCnPermissionLevel.HIDDEN :
							BCnPermissionLevel.ENABLED
			);
			aPermissionListToFill.add(filteringPermission);
		}
		return aPermissionListToFill;
	}
}
