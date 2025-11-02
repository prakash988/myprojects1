package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePreselectionType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPreselectionType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataRowOTO;

/**
 * <p>
 * Title: {@link BCcMeineAnfrageTOHelper}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 25-05-2023 08:33
 */
@Service
public class BCcMeineAnfrageTOHelper  extends BCcCommonTOHelper implements BCiMeineAnfrageTOHelper {


	@Override
	public BCiMeineAnfragePortletDataRowOTO fillPortletDataRow(
			BCcgdMeineAnfragePortletDataRowOTO aDataRowOTO,
			BCnMeineAnfragePreselectionType aPreselectionType,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue,
			String aValue) {
		aDataRowOTO.setViewType(aPreselectionType.getGridViewType());
		aDataRowOTO.setMainRow(aPreselectionType.isMain());
		aDataRowOTO.setLabel(aPreselectionType.getText());
		aDataRowOTO.setFilteringEntity(aFilteringEntity);
		aDataRowOTO.setSecondComponentValue(aSecondComponentValue);
		aDataRowOTO.setValue(aValue);
		aDataRowOTO.setWithValue(aPreselectionType.isWithValue());

		return aDataRowOTO;
	}

	@Override
	public LinkedList<BCnMeineAnfragePortletFilteringEntity> fillAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCnMeineAnfragePortletFilteringEntity> aFilteringEntities,
			BCnBenutzerRolle aBCnBenutzerRolle) {

		switch (aBCnBenutzerRolle) {
		case DISTRICT_DIRECTOR:
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR);
			break;
		case REGION_DIRECTOR:
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR);
			break;
		case SYS_ADM:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.SYS_ADM);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_ADMIN);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_READ_ONLY);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_PRAEMIEN);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR);
			break;
		case DEALER:
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.DEALER);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR);
			aFilteringEntities.add(BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR);
			break;
		default:
			// nothing to do
		}
		return aFilteringEntities;
	}

	@Override
	public LinkedList<BCiKeyValueOTO<String, String>> convertAllowedFilteringEntitiesForUserRolle(
			LinkedList<BCiKeyValueOTO<String, String>> aListToFill,
			LinkedList<BCnMeineAnfragePortletFilteringEntity> aFilteringEntities) {
		if (aFilteringEntities != null) {
			aFilteringEntities.forEach(filteringEntityToConvert -> aListToFill.add(fillFilteringEntity(new BCcgdKeyValueOTO<>(), filteringEntityToConvert)));
		}

		return aListToFill;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillFilteringEntity(
			BCcgdKeyValueOTO<String, String> aKeyValueOTO,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity) {
		aKeyValueOTO.setId(aFilteringEntity.getName());
		aKeyValueOTO.setText(BCsLocalizator.getText(aFilteringEntity.getLocalizationKey()));
		return aKeyValueOTO;
	}

	@Override
	public List<BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> fillSecondComponentPermissions(
			List<BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> aPermissionListToFill,
			List<BCnMeineAnfragePortletFilteringEntity> aListFilteringEntities) {
		for (BCnMeineAnfragePortletFilteringEntity filteringEntity : aListFilteringEntities) {
			BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel> filteringPermission = new BCcgdKeyValueOTO<>();
			filteringPermission.setId(filteringEntity);
			filteringPermission.setText(
			 BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR.equals(filteringEntity) ||
		 BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR.equals(filteringEntity)?
			 BCnPermissionLevel.ENABLED: BCnPermissionLevel.HIDDEN
			);
			aPermissionListToFill.add(filteringPermission);
		}
		return aPermissionListToFill;
	}


	@Override
	public BCiMeineAnfragePortletBasicInfoOTO fillPortletBasicInfo(
			BCcgdMeineAnfragePortletBasicInfoOTO aPortletBasicInfoOTO,
			BCnPermissionLevel aFirstComponentPermission,
			List<BCiKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> aSecondComponentPermissions,
			BCnMeineAnfragePortletFilteringEntity aDefaultValueForFirstComponent,
			BCiKeyValueOTO<String, String> aDefaultValueForSecondComponent,
			List<BCiKeyValueOTO<String, String>> aFilteringEntities) {

		aPortletBasicInfoOTO.setFirstComponentPermissionLevel(aFirstComponentPermission);
		aPortletBasicInfoOTO.setSecondComponentPermissionLevels(aSecondComponentPermissions);
		aPortletBasicInfoOTO.setAllowedValuesForFirstComponent(aFilteringEntities);
		aPortletBasicInfoOTO.setDefaultValueForFirstComponent(aDefaultValueForFirstComponent);
		aPortletBasicInfoOTO.setDefaultValueForSecondComponent(aDefaultValueForSecondComponent);

		return aPortletBasicInfoOTO;
	}



}
