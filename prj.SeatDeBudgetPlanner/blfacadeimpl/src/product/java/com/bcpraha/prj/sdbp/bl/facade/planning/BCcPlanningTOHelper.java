package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.List;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiFavouritePlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdCommonPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdFavouritePlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdForecastPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdMonthlyPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetUserRelationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;

/**
 * <p>
 * Title: {@link BCcPlanningTOHelper}
 * </p>
 * <p>
 * Description: Planning TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2021 13:00
 */
@Service
public class BCcPlanningTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPlanningDataOTO}
	 *
	 * @param aPlanningDataOTO TO to fill
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @param aPlanningYearItemList planning year item list
	 * @param aFavouritePlanningSheetItemList favourite planning sheet item list
	 * @param aPlanningSheetVisitHistoryItemList planning sheet visit history item list
	 * @param aPublishedPlanningSheetItemList published planning sheet item list
	 * @param aPlanningYearCreationPermissionLevel planning year creation permission level
	 * @return filled TO
	 */
	public BCigdPlanningDataOTO fillPlanningDataOTO(
			BCigdPlanningDataOTO aPlanningDataOTO,
			BCcDataId aPlanningTreeConfigurationId,
			List<BCiPlanningYearItemOTO> aPlanningYearItemList,
			List<BCiFavouritePlanningSheetItemOTO> aFavouritePlanningSheetItemList,
			List<BCiPlanningSheetVisitHistoryItemOTO> aPlanningSheetVisitHistoryItemList,
			List<BCiPublishedPlanningSheetItemOTO> aPublishedPlanningSheetItemList,
			BCnPermissionLevel aPlanningYearCreationPermissionLevel) {

		aPlanningDataOTO.setPlanningTreeConfigurationId(aPlanningTreeConfigurationId);
		aPlanningDataOTO.setPlanningYearList(aPlanningYearItemList);
		aPlanningDataOTO.setFavouritePlanningSheetItemList(aFavouritePlanningSheetItemList);
		aPlanningDataOTO.setPlanningSheetVisitHistoryList(aPlanningSheetVisitHistoryItemList);
		aPlanningDataOTO.setPublishedPlanningSheetItemList(aPublishedPlanningSheetItemList);

		aPlanningDataOTO.setPlanningYearCreationPermissionLevel(aPlanningYearCreationPermissionLevel);

		return aPlanningDataOTO;
	}

	/**
	 * Fills {@link BCiPlanningTreeItemOTO}
	 *
	 * @param aPlanningItemOTO TO to fill
	 * @param aItemId the item id
	 * @param aName the name
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aPlanningItemType the planning item type
	 * @param aChildren the children
	 * @return Filled TO
	 */
	public BCigdPlanningTreeItemOTO fillPlanningItemOTO(
			BCigdPlanningTreeItemOTO aPlanningItemOTO,
			BCcDataId aItemId,
			String aName,
			boolean aExpanded,
			boolean aLeaf,
			BCnPlanningItemType aPlanningItemType,
			List<BCiPlanningTreeItemOTO> aChildren) {

		aPlanningItemOTO.setItemId(aItemId);
		aPlanningItemOTO.setName(aName);
		aPlanningItemOTO.setExpanded(aExpanded);
		aPlanningItemOTO.setLeaf(aLeaf);
		aPlanningItemOTO.setPlaningItemType(aPlanningItemType);
		aPlanningItemOTO.setChildren(aChildren);

		return aPlanningItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningYearItemOTO}
	 *
	 * @param aPlanningYearItemOTO TO to fill
	 * @param aPlanningYearEO the planning year EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @return Filled TO
	 */
	public BCigdPlanningYearItemOTO fillPlanningYearItemOTO(
			BCigdPlanningYearItemOTO aPlanningYearItemOTO,
			BCcPlanningYearEO aPlanningYearEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren) {

		fillPlanningItemOTO(
				aPlanningYearItemOTO,
				aPlanningYearEO.getPlanningYearId(),
				aPlanningYearEO.getYear().toString(),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.PLANNING_YEAR,
				aChildren);

		aPlanningYearItemOTO.setYear(aPlanningYearEO.getYear());

		return aPlanningYearItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningInstrumentItemOTO}
	 *
	 * @param aPlanningInstrumentItemOTO TO to fill
	 * @param aPlanningInstrumentEO the planning instrument EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @return Filled TO
	 */
	public BCigdPlanningInstrumentItemOTO fillPlanningInstrumentItemOTO(
			BCigdPlanningInstrumentItemOTO aPlanningInstrumentItemOTO,
			BCcPlanningInstrumentEO aPlanningInstrumentEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren) {

		fillPlanningItemOTO(
				aPlanningInstrumentItemOTO,
				aPlanningInstrumentEO.getPlanningInstrumentId(),
				BCsLocalizator.getText(aPlanningInstrumentEO.getPlanningInstrumentType().getLocalizationKey()),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.PLANNING_INSTRUMENT,
				aChildren);

		aPlanningInstrumentItemOTO.setType(aPlanningInstrumentEO.getPlanningInstrumentType());

		return aPlanningInstrumentItemOTO;
	}

	/**
	 * Fills {@link BCiMonthlyPlanningInstrumentItemOTO}
	 *
	 * @param aPlanningMonthItemOTO TO to fill
	 * @param aMonthlyPlanningInstrumentEO the monthly planning instrument EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @param aAddPlanningInputPermissionLevel the a add planning input permission level
	 * @return Filled TO
	 */
	public BCigdMonthlyPlanningInstrumentItemOTO fillMonthlyPlanningInstrumentItemOTO(
			BCigdMonthlyPlanningInstrumentItemOTO aPlanningMonthItemOTO,
			BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrumentEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren,
			BCnPermissionLevel aAddPlanningInputPermissionLevel) {

		fillPlanningItemOTO(
				aPlanningMonthItemOTO,
				aMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId(),
				aMonthlyPlanningInstrumentEO.getMonth().getItemCode()
						+ "/"
						+ aMonthlyPlanningInstrumentEO.getPlanningInstrument().getPlanningYear().getYear(),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT,
				aChildren);

		aPlanningMonthItemOTO.setPlanningInputCreationPermissionLevel(aAddPlanningInputPermissionLevel);

		return aPlanningMonthItemOTO;
	}

	/**
	 * Fills {@link BCiMonthlyPlanningInstrumentInputItemOTO}
	 *
	 * @param aPlanningInstrumentInputItemOTO TO to fill
	 * @param aMonthlyPlanningInstrumentInputEO the monthly planning instrument input EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @param aModifyPlanningInputPermissionLevel the modify planning input permission level
	 * @param aPotentialVolumePlanCreationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdMonthlyPlanningInstrumentInputItemOTO fillMonthlyPlanningInstrumentInputItemOTO(
			BCigdMonthlyPlanningInstrumentInputItemOTO aPlanningInstrumentInputItemOTO,
			BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren,
			BCnPermissionLevel aModifyPlanningInputPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanCreationPermissionLevel) {

		fillPlanningItemOTO(
				aPlanningInstrumentInputItemOTO,
				aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
				aMonthlyPlanningInstrumentInputEO.getInputName(),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT_INPUT,
				aChildren);

		aPlanningInstrumentInputItemOTO.setChangeTimestamp(aMonthlyPlanningInstrumentInputEO.getChangeTimestamp());
		aPlanningInstrumentInputItemOTO.setPlanningInputModificationPermissionLevel(aModifyPlanningInputPermissionLevel);
		aPlanningInstrumentInputItemOTO.setPotentialVolumePlanCreationPermissionLevel(aPotentialVolumePlanCreationPermissionLevel);

		return aPlanningInstrumentInputItemOTO;
	}

	/**
	 * Fills {@link BCiForecastPlanningInstrumentItemOTO}
	 *
	 * @param aPlanningMonthItemOTO TO to fill
	 * @param aForecastPlanningInstrumentEO the forecast planning instrument EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @param aAddPlanningInputPermissionLevel the a add planning input permission level
	 * @return Filled TO
	 */
	public BCigdForecastPlanningInstrumentItemOTO fillForecastPlanningInstrumentItemOTO(
			BCigdForecastPlanningInstrumentItemOTO aPlanningMonthItemOTO,
			BCcForecastPlanningInstrumentEO aForecastPlanningInstrumentEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren,
			BCnPermissionLevel aAddPlanningInputPermissionLevel) {

		BCnForecastPeriodType forecastPeriodType = aForecastPlanningInstrumentEO.getForecastPeriodType();

		fillPlanningItemOTO(
				aPlanningMonthItemOTO,
				aForecastPlanningInstrumentEO.getForecastPlanningInstrumentId(),
				BCsLocalizator.getText(forecastPeriodType.getLocalizationKey()),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.FORECAST_PLANNING_INSTRUMENT,
				aChildren);

		aPlanningMonthItemOTO.setPlanningInputCreationPermissionLevel(aAddPlanningInputPermissionLevel);

		return aPlanningMonthItemOTO;
	}

	/**
	 * Fills {@link BCiForecastPlanningInstrumentInputItemOTO}
	 *
	 * @param aPlanningInstrumentInputItemOTO TO to fill
	 * @param aForecastPlanningInstrumentInputEO the forecast planning instrument input EO
	 * @param aExpanded the expanded
	 * @param aLeaf the leaf
	 * @param aChildren the children
	 * @param aModifyPlanningInputPermissionLevel the modification planning input permission level
	 * @param aForecastPlanCreationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdForecastPlanningInstrumentInputItemOTO fillForecastPlanningInstrumentInputItemOTO(
			BCigdForecastPlanningInstrumentInputItemOTO aPlanningInstrumentInputItemOTO,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO,
			boolean aExpanded,
			boolean aLeaf,
			List<BCiPlanningTreeItemOTO> aChildren,
			BCnPermissionLevel aModifyPlanningInputPermissionLevel,
			BCnPermissionLevel aForecastPlanCreationPermissionLevel) {

		fillPlanningItemOTO(
				aPlanningInstrumentInputItemOTO,
				aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
				aForecastPlanningInstrumentInputEO.getInputName(),
				aExpanded,
				aLeaf,
				BCnPlanningItemType.FORECAST_PLANNING_INSTRUMENT_INPUT,
				aChildren);

		aPlanningInstrumentInputItemOTO.setChangeTimestamp(aForecastPlanningInstrumentInputEO.getChangeTimestamp());
		aPlanningInstrumentInputItemOTO.setPlanningInputModificationPermissionLevel(aModifyPlanningInputPermissionLevel);
		aPlanningInstrumentInputItemOTO.setForecastPlanCreationPermissionLevel(aForecastPlanCreationPermissionLevel);

		return aPlanningInstrumentInputItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetItemOTO}
	 *
	 * @param aCommonPlanningSheetItemOTO TO to fill
	 * @param aPlanningSheetEO the planning sheet EO
	 * @param aPlanningSheetFullName full planning sheet name
	 * @param aIsFavourite is favourite
	 * @param aViewPlanningSheetPermissionLevel permission level
	 * @param aFavouriteTogglingPermissionLevel favourite toggling permission level
	 * @return Filled TO
	 */
	public BCigdCommonPlanningSheetItemOTO fillCommonPlanningSheetItemOTO(
			BCigdCommonPlanningSheetItemOTO aCommonPlanningSheetItemOTO,
			BCcPlanningSheetEO aPlanningSheetEO,
			String aPlanningSheetFullName,
			boolean aIsFavourite,
			BCnPermissionLevel aViewPlanningSheetPermissionLevel,
			BCnPermissionLevel aFavouriteTogglingPermissionLevel) {

		aCommonPlanningSheetItemOTO.setPlanningSheetId(aPlanningSheetEO.getPlanningSheetId());
		aCommonPlanningSheetItemOTO.setPlanningSheetFullName(aPlanningSheetFullName);
		aCommonPlanningSheetItemOTO.setPlanningSheetType(aPlanningSheetEO.getPlanningSheetType());
		aCommonPlanningSheetItemOTO.setDataSourceType(aPlanningSheetEO.getDataSourceType());
		aCommonPlanningSheetItemOTO.setState(aPlanningSheetEO.getState());

		aCommonPlanningSheetItemOTO.setCreatedByUserName(resolveDisplayName(aPlanningSheetEO.getCreatedBy()));
		aCommonPlanningSheetItemOTO.setCreatedAt(aPlanningSheetEO.getCreatedAt());
		aCommonPlanningSheetItemOTO.setChangedByUserName(resolveDisplayName(aPlanningSheetEO.getChangedBy()));
		aCommonPlanningSheetItemOTO.setChangedAt(aPlanningSheetEO.getCreatedAt());
		aCommonPlanningSheetItemOTO.setFavourite(aIsFavourite);

		aCommonPlanningSheetItemOTO.setViewPlanningSheetPermissionLevel(aViewPlanningSheetPermissionLevel);
		aCommonPlanningSheetItemOTO.setFavouriteFlagTogglingPermissionLevel(aFavouriteTogglingPermissionLevel);

		return aCommonPlanningSheetItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetItemOTO}
	 *
	 * @param aPlanningSheetItemOTO TO to fill
	 * @param aPlanningSheetEO the planning sheet EO
	 * @param aPlanningSheetFullName name
	 * @param aFavourite the favourite
	 * @param aViewPlanningSheetPermissionLevel permission level
	 * @param aFavouriteTogglingPermissionLevel favourite toggling permission level
	 * @return Filled TO
	 */
	public BCigdPlanningSheetItemOTO fillPlanningSheetItemOTO(
			BCigdPlanningSheetItemOTO aPlanningSheetItemOTO,
			BCcPlanningSheetEO aPlanningSheetEO,
			String aPlanningSheetFullName,
			boolean aFavourite,
			BCnPermissionLevel aViewPlanningSheetPermissionLevel,
			BCnPermissionLevel aFavouriteTogglingPermissionLevel) {

		fillPlanningItemOTO(
				aPlanningSheetItemOTO,
				aPlanningSheetEO.getPlanningSheetId(),
				aPlanningSheetEO.getDataSourceType().getItemCode(),
				false,
				true,
				BCnPlanningItemType.PLANNING_SHEET,
				null);

		fillCommonPlanningSheetItemOTO(
				aPlanningSheetItemOTO,
				aPlanningSheetEO,
				aPlanningSheetFullName,
				aFavourite,
				aViewPlanningSheetPermissionLevel, aFavouriteTogglingPermissionLevel);

		return aPlanningSheetItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetItemOTO}
	 *
	 * @param aPublishedPlanningSheetItemOTO TO to fill
	 * @param aPlanningSheetEO the planning sheet EO
	 * @param aPlanningSheetFullName planning sheet full name
	 * @param aIsFavourite is favourite
	 * @param aViewPlanningSheetPermissionLevel view planning sheet permission level
	 * @param aPublishedTogglingPermissionLevel published toggling permission level
	 * @return Filled TO
	 */
	public BCigdPublishedPlanningSheetItemOTO fillPublishedPlanningSheetItem(
			BCigdPublishedPlanningSheetItemOTO aPublishedPlanningSheetItemOTO,
			BCcPlanningSheetEO aPlanningSheetEO,
			String aPlanningSheetFullName,
			boolean aIsFavourite, BCnPermissionLevel aViewPlanningSheetPermissionLevel,
			BCnPermissionLevel aPublishedTogglingPermissionLevel) {

		fillCommonPlanningSheetItemOTO(
				aPublishedPlanningSheetItemOTO,
				aPlanningSheetEO,
				aPlanningSheetFullName,
				aIsFavourite,
				aViewPlanningSheetPermissionLevel,
				aPublishedTogglingPermissionLevel);

		return aPublishedPlanningSheetItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetItemOTO}
	 *
	 * @param aFavouritePlanningSheetItemOTO TO to fill
	 * @param aPlanningSheetUserRelationEO the planning sheet user relation EO
	 * @param aPlanningSheetFullName planning sheet full name
	 * @param aViewPlanningSheetPermissionLevel view planning sheet permission level
	 * @param aFavouriteTogglingPermissionLevel favourite toggling permission level
	 * @return Filled TO
	 */
	public BCigdFavouritePlanningSheetItemOTO fillFavouritePlanningSheetItem(
			BCigdFavouritePlanningSheetItemOTO aFavouritePlanningSheetItemOTO,
			BCcPlanningSheetUserRelationEO aPlanningSheetUserRelationEO,
			String aPlanningSheetFullName,
			BCnPermissionLevel aViewPlanningSheetPermissionLevel,
			BCnPermissionLevel aFavouriteTogglingPermissionLevel) {

		fillCommonPlanningSheetItemOTO(
				aFavouritePlanningSheetItemOTO,
				aPlanningSheetUserRelationEO.getPlanningSheet(),
				aPlanningSheetFullName,
				true,
				aViewPlanningSheetPermissionLevel,
				aFavouriteTogglingPermissionLevel);

		return aFavouritePlanningSheetItemOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetItemOTO}
	 *
	 * @param aPlanningSheetVisitHistoryItemOTO TO to fill
	 * @param aPlanningSheetUserRelationEO the planning sheet user relation EO
	 * @param aPlanningSheetFullName sheet name
	 * @param aViewPlanningSheetPermissionLevel permission level
	 * @param aFavouriteTogglingPermissionLevel favourite toggling permission level
	 * @return Filled TO
	 */
	public BCigdPlanningSheetVisitHistoryItemOTO fillPlanningSheetVisitHistoryItemOTO(
			BCigdPlanningSheetVisitHistoryItemOTO aPlanningSheetVisitHistoryItemOTO,
			BCcPlanningSheetUserRelationEO aPlanningSheetUserRelationEO,
			String aPlanningSheetFullName,
			BCnPermissionLevel aViewPlanningSheetPermissionLevel,
			BCnPermissionLevel aFavouriteTogglingPermissionLevel) {

		fillCommonPlanningSheetItemOTO(
				aPlanningSheetVisitHistoryItemOTO,
				aPlanningSheetUserRelationEO.getPlanningSheet(),
				aPlanningSheetFullName,
				aPlanningSheetUserRelationEO.isFavourite(),
				aViewPlanningSheetPermissionLevel,
				aFavouriteTogglingPermissionLevel);

		return aPlanningSheetVisitHistoryItemOTO;
	}

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aVolumeBasisVersionEO volume basis version EO
	 * @param aForecastPlanningInstrumentInputEO forecast input EO
	 * @return Filled TO
	 */
	public BCiKeyValueOTO<BCcDataId, String> fillVolumeBasisVersionKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = aVolumeBasisVersionEO.getPlanningInstrumentInput();

		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();
		String foreCastPeriodTypeText = getValueOrNull(
				aForecastPlanningInstrumentInputEO,
				e -> BCsLocalizator.getText(e.getForecastPlanningInstrument().getForecastPeriodType().getLocalizationKey()));

		String volumeBasisName = BCsCommonUtils.concatenateValues(
				" ",
				planningYearEO.getYear().toString(),
				foreCastPeriodTypeText,
				planningInstrumentInputEO.getInputName(),
				aVolumeBasisVersionEO.getVersionName());

		fillKeyValueOTO(aKeyValueOTO, aVolumeBasisVersionEO.getPlanningInstrumentVersionId(), volumeBasisName);
		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiPlanningSheetKeyValueOTO}
	 *
	 * @param aPlanningSheetKeyValueOTO OTO to fill
	 * @param aPlanningSheetEO the source data
	 * @param aPlanningSheetNameSupplier planning sheet name supplier
	 * @return Filled OTO
	 */
	public BCigdPlanningSheetKeyValueOTO fillPlanningSheetKeyValueOTO(
			BCigdPlanningSheetKeyValueOTO aPlanningSheetKeyValueOTO,
			BCcPlanningSheetEO aPlanningSheetEO,
			Function<BCcPlanningSheetEO, String> aPlanningSheetNameSupplier) {

		String planningSheetName;
		if (aPlanningSheetNameSupplier != null) {
			planningSheetName = aPlanningSheetNameSupplier.apply(aPlanningSheetEO);
		}
		else {
			planningSheetName = aPlanningSheetEO.getDescription();
		}

		fillKeyValueOTO(aPlanningSheetKeyValueOTO, aPlanningSheetEO.getPlanningSheetId(), planningSheetName);
		aPlanningSheetKeyValueOTO.setDataSourceType(aPlanningSheetEO.getDataSourceType());

		return aPlanningSheetKeyValueOTO;
	}

}
