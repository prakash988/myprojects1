package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionConditionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDateConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanCarModelDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionConditionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionDateConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCnPotentialVolumeCreationType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningSectionReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCigdPotentialVolumePlanningReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCigdPotentialVolumePlanningSectionReportDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningTOHelper}
 * </p>
 * <p>
 * Description: Potential volume planning TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.09.2021 13:39
 */
@Service
public class BCcPotentialVolumePlanningTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPotentialVolumePlanOverviewOTO}
	 *
	 * @param aPotentialVolumePlanOverviewOTO TO to fill
	 * @param aTransshipPointDelayedArrivalCarCount car count
	 * @param aTransshipPointDelayedDepartureCarCount car count
	 * @param aStockDelayedArrivalCarCount car count
	 * @param aCustomerDelayedDeliveryCarCount car count
	 * @param aViewCarListPermissionLevel permission level
	 * @param aViewVolumePlanningDataPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanOverviewOTO fillPotentialVolumePlanOverviewOTO(
			BCigdPotentialVolumePlanOverviewOTO aPotentialVolumePlanOverviewOTO,
			Long aTransshipPointDelayedArrivalCarCount,
			Long aTransshipPointDelayedDepartureCarCount,
			Long aStockDelayedArrivalCarCount,
			Long aCustomerDelayedDeliveryCarCount,
			BCnPermissionLevel aViewCarListPermissionLevel,
			BCnPermissionLevel aViewVolumePlanningDataPermissionLevel) {

		aPotentialVolumePlanOverviewOTO.setTransshipPointDelayedArrivalCarCount(
				BCsCommonUtils.coalesce(aTransshipPointDelayedArrivalCarCount, 0L).intValue());
		aPotentialVolumePlanOverviewOTO.setTransshipPointDelayedDepartureCarCount(
				BCsCommonUtils.coalesce(aTransshipPointDelayedDepartureCarCount, 0L).intValue());
		aPotentialVolumePlanOverviewOTO.setStockDelayedArrivalCarCount(
				BCsCommonUtils.coalesce(aStockDelayedArrivalCarCount, 0L).intValue());
		aPotentialVolumePlanOverviewOTO.setCustomerDelayedDeliveryCarCount(
				BCsCommonUtils.coalesce(aCustomerDelayedDeliveryCarCount, 0L).intValue());

		aPotentialVolumePlanOverviewOTO.setViewCarListPermissionLevel(aViewCarListPermissionLevel);
		aPotentialVolumePlanOverviewOTO.setViewVolumePlanningDataPermissionLevel(aViewVolumePlanningDataPermissionLevel);

		return aPotentialVolumePlanOverviewOTO;
	}

	/**
	 * Fills {@link BCiNewPotentialVolumePlanOTO}
	 *
	 * @param aNewPotentialVolumePlanOTO TO to fill
	 * @param aMonthlyPlanningInstrumentInputEO instrument EO
	 * @param aAvailableDataSourceTypeList available data source type list
	 * @return filled TO
	 */
	public BCigdNewPotentialVolumePlanOTO fillNewPotentialVolumePlanOTO(
			BCigdNewPotentialVolumePlanOTO aNewPotentialVolumePlanOTO,
			BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO,
			List<BCnDataSourceType> aAvailableDataSourceTypeList) {

		aNewPotentialVolumePlanOTO.setPlanningInstrumentInputId(aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		aNewPotentialVolumePlanOTO.setDataSourceType(aAvailableDataSourceTypeList.get(0));
		aNewPotentialVolumePlanOTO.setAvailableDataSourceTypeList(aAvailableDataSourceTypeList);
		aNewPotentialVolumePlanOTO.setCreationType(BCnPotentialVolumeCreationType.NEW);
		aNewPotentialVolumePlanOTO.setSourcePotentialVolumePlan(null);

		return aNewPotentialVolumePlanOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanDetailOTO}
	 *
	 * @param aPotentialVolumePlanDetailOTO TO to fill
	 * @param aPotentialVolumePlanningSheetEO potential volume planning sheet
	 * @param aPlanName plan name
	 * @param aPotentialVolumePlanningSectionList potential volume planning section list
	 * @param aPotentialVolumePlanFreezingPermissionLevel potential volume plan freezing permission level
	 * @param aPotentialVolumePlanPublishingPermissionLevel potential volume plan publishing permission level
	 * @param aPotentialVolumePlanValidationPermissionLevel potential volume plan validation permission level
	 * @param aPotentialVolumePlanDataCalculationPermissionLevel potential volume plan data calculation permission level
	 * @param aPotentialVolumePlanReportGenerationPermissionLevel potential volume plan report generation permission level
	 * @param aPotentialVolumePlanningSectionCreationPermissionLevel potential volume plan section creation permission level
	 * @param aViewPotentialBasedVolumePlanTotalDataPermissionLevel potential volume plan total data viewing permission level
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanDetailOTO fillPotentialVolumePlanDetailOTO(
			BCigdPotentialVolumePlanDetailOTO aPotentialVolumePlanDetailOTO,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			String aPlanName,
			List<BCiPotentialVolumePlanningSectionViewDescriptorOTO> aPotentialVolumePlanningSectionList,
			BCnPermissionLevel aPotentialVolumePlanFreezingPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanPublishingPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanValidationPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanDataCalculationPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanReportGenerationPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanningSectionCreationPermissionLevel,
			BCnPermissionLevel aViewPotentialBasedVolumePlanTotalDataPermissionLevel) {

		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanId(aPotentialVolumePlanningSheetEO.getPlanningSheetId());
		aPotentialVolumePlanDetailOTO.setPlanName(aPlanName);

		aPotentialVolumePlanDetailOTO.setState(aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState());
		aPotentialVolumePlanDetailOTO.setStateChangedAt(aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetStateChangedAt());
		aPotentialVolumePlanDetailOTO.setStateChangedByUserName(resolveDisplayName(aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetStateChangedBy()));

		aPotentialVolumePlanDetailOTO.setChangedAt(aPotentialVolumePlanningSheetEO.getChangedAt());
		aPotentialVolumePlanDetailOTO.setChangedByUserName(resolveDisplayName(aPotentialVolumePlanningSheetEO.getChangedBy()));
		aPotentialVolumePlanDetailOTO.setCreatedAt(aPotentialVolumePlanningSheetEO.getCreatedAt());
		aPotentialVolumePlanDetailOTO.setCreatedByUserName(resolveDisplayName(aPotentialVolumePlanningSheetEO.getCreatedBy()));

		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanningSectionList(aPotentialVolumePlanningSectionList);

		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanFreezingPermissionLevel(aPotentialVolumePlanFreezingPermissionLevel);
		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanPublishingPermissionLevel(aPotentialVolumePlanPublishingPermissionLevel);
		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanValidationPermissionLevel(aPotentialVolumePlanValidationPermissionLevel);
		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanDataCalculationPermissionLevel(aPotentialVolumePlanDataCalculationPermissionLevel);
		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanReportGenerationPermissionLevel(aPotentialVolumePlanReportGenerationPermissionLevel);
		aPotentialVolumePlanDetailOTO.setPotentialVolumePlanningSectionCreationPermissionLevel(
				aPotentialVolumePlanningSectionCreationPermissionLevel);
		aPotentialVolumePlanDetailOTO.setViewPotentialBasedVolumePlanTotalDataPermissionLevel(
				aViewPotentialBasedVolumePlanTotalDataPermissionLevel);

		return aPotentialVolumePlanDetailOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionViewDescriptorOTO}
	 *
	 * @param aPotentialVolumePlanningSectionViewDescriptorOTO TO to fill
	 * @param aPotentialVolumePlanningSectionEO potential volume planning section EO
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionViewDescriptorOTO fillPotentialVolumePlanningSectionViewDescriptorOTO(
			BCigdPotentialVolumePlanningSectionViewDescriptorOTO aPotentialVolumePlanningSectionViewDescriptorOTO,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		aPotentialVolumePlanningSectionViewDescriptorOTO.setPotentialBasedVolumePlanningSectionId(aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId());
		aPotentialVolumePlanningSectionViewDescriptorOTO.setViewIdent(
				"potentialVolumePlanningSection" + aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId());
		aPotentialVolumePlanningSectionViewDescriptorOTO.setTitle(aPotentialVolumePlanningSectionEO.getPlanningSectionName());

		return aPotentialVolumePlanningSectionViewDescriptorOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanCarModelItemOTO}
	 *
	 * @param aPotentialVolumePlanCarModelItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aPotentialVolumeValue potential volume value
	 * @param aActualVolumePortion actual volume portion
	 * @param aActualVolumeValue planned volume value
	 * @param aPlannedVolumeValue actual planned volume value
	 * @param aPlannedVolumeRate planned volume rate
	 * @param aPlannedVolumeValueFieldPermissionLevel permission
	 * @param aPlannedVolumeRateFieldPermissionLevel permission
	 * @param aViewCarListPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanCarModelItemOTO fillPotentialVolumePlanCarModelItemOTO(
			BCigdPotentialVolumePlanCarModelItemOTO aPotentialVolumePlanCarModelItemOTO,
			BCcCarModelEO aCarModelEO,
			Integer aPotentialVolumeValue,
			Integer aActualVolumePortion,
			Integer aActualVolumeValue,
			Integer aPlannedVolumeValue,
			BigDecimal aPlannedVolumeRate,
			BCnPermissionLevel aPlannedVolumeValueFieldPermissionLevel,
			BCnPermissionLevel aPlannedVolumeRateFieldPermissionLevel,
			BCnPermissionLevel aViewCarListPermissionLevel) {

		Integer actualPlannedDelta = BCsCommonUtils.subtractIntegers(aActualVolumeValue, aPlannedVolumeValue);

		aPotentialVolumePlanCarModelItemOTO.setCarModelId(aCarModelEO.getCarModelId());
		aPotentialVolumePlanCarModelItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aPotentialVolumePlanCarModelItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aPotentialVolumePlanCarModelItemOTO.setCarBrand(aCarModelEO.getCarBrand());
		aPotentialVolumePlanCarModelItemOTO.setPotentialVolumeValue(aPotentialVolumeValue);
		aPotentialVolumePlanCarModelItemOTO.setActualVolumePortion(aActualVolumePortion);
		aPotentialVolumePlanCarModelItemOTO.setPlannedVolumeValue(aPlannedVolumeValue);
		aPotentialVolumePlanCarModelItemOTO.setPlannedVolumeRate(aPlannedVolumeRate);
		aPotentialVolumePlanCarModelItemOTO.setActualVolumeValue(aActualVolumeValue);
		aPotentialVolumePlanCarModelItemOTO.setActualPlannedDelta(actualPlannedDelta);

		aPotentialVolumePlanCarModelItemOTO.setPlannedVolumeValueFieldPermission(aPlannedVolumeValueFieldPermissionLevel);
		aPotentialVolumePlanCarModelItemOTO.setPlannedVolumeRateFieldPermission(aPlannedVolumeRateFieldPermissionLevel);
		aPotentialVolumePlanCarModelItemOTO.setViewCarListPermissionLevel(aViewCarListPermissionLevel);

		return aPotentialVolumePlanCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanCarModelDataOTO}
	 *
	 * @param aPotentialVolumePlanCarModelDataOTO TO to fill
	 * @param aCarModelList car model list
	 * @param aIsActualVolumePortionSupported column support indicator
	 * @param aIsPlannedVolumeValueSupported column support indicator
	 * @param aIsPlannedVolumeRateSupported column support indicator
	 * @param aIsActualVolumeValueSupported column support indicator
	 * @param aIsActualPlannedDeltaSupported column support indicator
	 * @param aViewCarListPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanCarModelDataOTO fillPotentialVolumePlanCarModelDataOTO(
			BCigdPotentialVolumePlanCarModelDataOTO aPotentialVolumePlanCarModelDataOTO,
			List<BCiPotentialVolumePlanCarModelItemOTO> aCarModelList,
			boolean aIsActualVolumePortionSupported,
			boolean aIsPlannedVolumeValueSupported,
			boolean aIsPlannedVolumeRateSupported,
			boolean aIsActualVolumeValueSupported,
			boolean aIsActualPlannedDeltaSupported,
			BCnPermissionLevel aViewCarListPermissionLevel) {

		long carBrandCount = aCarModelList.stream().map(BCiPotentialVolumePlanCarModelItemOTO::getCarBrand).distinct().limit(2).count();

		aPotentialVolumePlanCarModelDataOTO.setCarModelList(aCarModelList);
		aPotentialVolumePlanCarModelDataOTO.setActualVolumePortionSupported(aIsActualVolumePortionSupported);
		aPotentialVolumePlanCarModelDataOTO.setPlannedVolumeValueSupported(aIsPlannedVolumeValueSupported);
		aPotentialVolumePlanCarModelDataOTO.setPlannedVolumeRateSupported(aIsPlannedVolumeRateSupported);
		aPotentialVolumePlanCarModelDataOTO.setActualVolumeValueSupported(aIsActualVolumeValueSupported);
		aPotentialVolumePlanCarModelDataOTO.setActualPlannedDeltaSupported(aIsActualPlannedDeltaSupported);
		aPotentialVolumePlanCarModelDataOTO.setCarBrandGroupingSupported(carBrandCount > 1);
		aPotentialVolumePlanCarModelDataOTO.setViewCarListPermissionLevel(aViewCarListPermissionLevel);

		return aPotentialVolumePlanCarModelDataOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanTotalDataOTO}
	 *
	 * @param aPotentialVolumePlanTotalDataOTO TO to fill
	 * @param aPotentialVolumePlanningSheetEO potential volume planning sheet EO
	 * @param aSelectedPotentialVolumePlanningSectionIdCollection selected sections
	 * @param aCarModelDataOTO car model data
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanTotalDataOTO fillPotentialVolumePlanTotalDataOTO(
			BCigdPotentialVolumePlanTotalDataOTO aPotentialVolumePlanTotalDataOTO,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			List<BCcDataId> aSelectedPotentialVolumePlanningSectionIdCollection,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO) {

		List<BCiKeyValueOTO<BCcDataId, String>> potentialVolumePlanningSectionList = aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().stream()
				.sorted(Comparator.comparing(BCcPotentialVolumePlanningSectionEO::isSelected))
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getPotentialVolumePlanningSectionId(), e.getPlanningSectionName()))
				.collect(Collectors.toList());

		aPotentialVolumePlanTotalDataOTO.setPotentialVolumePlanId(aPotentialVolumePlanningSheetEO.getPlanningSheetId());
		aPotentialVolumePlanTotalDataOTO.setSelectedPotentialVolumePlanningSectionList(aSelectedPotentialVolumePlanningSectionIdCollection);
		aPotentialVolumePlanTotalDataOTO.setPotentialVolumePlanningSectionList(potentialVolumePlanningSectionList);
		aPotentialVolumePlanTotalDataOTO.setCarModelData(aCarModelDataOTO);

		return aPotentialVolumePlanTotalDataOTO;
	}

	/**
	 * Fills {@link BCigdPotentialVolumePlanValidationResultOTO}
	 *
	 * @param aPotentialVolumePlanValidationResultOTO TO to fill
	 * @param aOverlappingCarCount overlapping car count
	 * @param aMissingCarCount missing car count
	 * @return filled OTO
	 */
	public BCigdPotentialVolumePlanValidationResultOTO fillPotentialVolumePlanValidationResultOTO(
			BCigdPotentialVolumePlanValidationResultOTO aPotentialVolumePlanValidationResultOTO,
			Long aOverlappingCarCount,
			Long aMissingCarCount) {

		int missingCarCount = BCsCommonUtils.coalesce(aMissingCarCount, 0L).intValue();
		int overlappingCarCount = BCsCommonUtils.coalesce(aOverlappingCarCount, 0L).intValue();

		aPotentialVolumePlanValidationResultOTO.setValid(missingCarCount + overlappingCarCount < 1);
		aPotentialVolumePlanValidationResultOTO.setOverlappingCarCount(overlappingCarCount);
		aPotentialVolumePlanValidationResultOTO.setMissingCarCount(missingCarCount);

		return aPotentialVolumePlanValidationResultOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionDataOTO}
	 *
	 * @param aPotentialVolumePlanningSectionDataOTO TO to fill
	 * @param aPotentialVolumePlanningSectionEO potential volume planning section EO
	 * @param aAvailablePlanningSectionTypeList available planning section type list
	 * @param aPotentialVolumePlanCarModelDataOTO potential volume plan car model data OTO
	 * @param aPotentialVolumePlanningSectionConditionsOTO potential volume planning section conditions OTO
	 * @param aPotentialVolumePlanningSectionModificationPermissionLevel potential volume planning section modification permission level
	 * @param aPotentialVolumePlanningSectionDeletionPermissionLevel potential volume planning section deletion permission level
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionDataOTO fillPotentialVolumePlanningSectionDataOTO(
			BCcgdPotentialVolumePlanningSectionDataOTO aPotentialVolumePlanningSectionDataOTO,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			List<BCnPotentialVolumePlanningSectionType> aAvailablePlanningSectionTypeList,
			BCiPotentialVolumePlanCarModelDataOTO aPotentialVolumePlanCarModelDataOTO,
			BCiPotentialVolumePlanningSectionConditionsOTO aPotentialVolumePlanningSectionConditionsOTO,
			BCnPermissionLevel aPotentialVolumePlanningSectionModificationPermissionLevel,
			BCnPermissionLevel aPotentialVolumePlanningSectionDeletionPermissionLevel) {

		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionId(aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId());
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionName(aPotentialVolumePlanningSectionEO.getPlanningSectionName());
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionType(aPotentialVolumePlanningSectionEO.getPlanningSectionType());
		aPotentialVolumePlanningSectionDataOTO.setChangeTimestamp(aPotentialVolumePlanningSectionEO.getChangeTimestamp());

		aPotentialVolumePlanningSectionDataOTO.setAvailablePlanningSectionTypeList(aAvailablePlanningSectionTypeList);
		aPotentialVolumePlanningSectionDataOTO.setCarModelData(aPotentialVolumePlanCarModelDataOTO);
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionConditions(aPotentialVolumePlanningSectionConditionsOTO);

		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionModificationPermissionLevel(
				aPotentialVolumePlanningSectionModificationPermissionLevel);
		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionDeletionPermissionLevel(
				aPotentialVolumePlanningSectionDeletionPermissionLevel);

		return aPotentialVolumePlanningSectionDataOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionDataOTO} for new
	 *
	 * @param aPotentialVolumePlanningSectionDataOTO TO to fill
	 * @param aPotentialVolumePlanningSectionType potential volume planning section type
	 * @param aAvailablePlanningSectionTypeList available planning section type list
	 * @param aCarModelDataOTO car model data OTO
	 * @param aPotentialVolumePlanningSectionConditionsOTO potential volume planning section condition OTO
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionDataOTO fillPotentialVolumePlanningSectionDataOTOForNew(
			BCigdPotentialVolumePlanningSectionDataOTO aPotentialVolumePlanningSectionDataOTO,
			BCnPotentialVolumePlanningSectionType aPotentialVolumePlanningSectionType,
			List<BCnPotentialVolumePlanningSectionType> aAvailablePlanningSectionTypeList,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO,
			BCiPotentialVolumePlanningSectionConditionsOTO aPotentialVolumePlanningSectionConditionsOTO) {

		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionId(null);
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionName(null);
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionType(aPotentialVolumePlanningSectionType);
		aPotentialVolumePlanningSectionDataOTO.setChangeTimestamp(null);

		aPotentialVolumePlanningSectionDataOTO.setAvailablePlanningSectionTypeList(aAvailablePlanningSectionTypeList);
		aPotentialVolumePlanningSectionDataOTO.setCarModelData(aCarModelDataOTO);
		aPotentialVolumePlanningSectionDataOTO.setPlanningSectionConditions(aPotentialVolumePlanningSectionConditionsOTO);

		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionModificationPermissionLevel(
				BCnPermissionLevel.HIDDEN);
		aPotentialVolumePlanningSectionDataOTO.setPotentialVolumePlanningSectionDeletionPermissionLevel(
				BCnPermissionLevel.HIDDEN);

		return aPotentialVolumePlanningSectionDataOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionConditionsOTO}
	 *
	 * @param aPotentialVolumePlanningSectionConditionsOTO TO to fill
	 * @param aImporterArrivalDateCondition importer arrival date condition
	 * @param aStockArrivalDateCondition stock date condition
	 * @param aCustomerCategoryCondition customer category condition
	 * @param aNadinActionCondition nadin action condition
	 * @param aSellingDealerCondition selling dealer condition
	 * @param aSupplierDealerCondition supplier dealer condition
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionConditionsOTO fillPotentialVolumePlanningSectionConditionsOTO(
			BCigdPotentialVolumePlanningSectionConditionsOTO aPotentialVolumePlanningSectionConditionsOTO,
			BCiPotentialVolumePlanningSectionDateConditionOTO aImporterArrivalDateCondition,
			BCiPotentialVolumePlanningSectionDateConditionOTO aStockArrivalDateCondition,
			BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryCondition,
			BCiPotentialVolumePlanningSectionConditionOTO<String> aNadinActionCondition,
			BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> aSellingDealerCondition,
			BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> aSupplierDealerCondition) {

		aPotentialVolumePlanningSectionConditionsOTO.setImporterArrivalDateCondition(aImporterArrivalDateCondition);
		aPotentialVolumePlanningSectionConditionsOTO.setStockArrivalDateCondition(aStockArrivalDateCondition);
		aPotentialVolumePlanningSectionConditionsOTO.setCustomerCategoryCondition(aCustomerCategoryCondition);
		aPotentialVolumePlanningSectionConditionsOTO.setNadinActionCondition(aNadinActionCondition);
		aPotentialVolumePlanningSectionConditionsOTO.setSellingDealerCondition(aSellingDealerCondition);
		aPotentialVolumePlanningSectionConditionsOTO.setSupplierDealerCondition(aSupplierDealerCondition);

		return aPotentialVolumePlanningSectionConditionsOTO;
	}

	/**
	 * Fills {@link BCiChangedPotentialVolumePlanningSectionDataOTO}
	 *
	 * @param aChangedPotentialVolumePlanningSectionDataOTO TO to fill
	 * @param aPotentialVolumePlanningSectionConditionsOTO potential volume planning section conditions OTO
	 * @param aPotentialVolumePlanCarModelDataOTO potential volume plan car model data OTO
	 * @return filled TO
	 */
	public BCiChangedPotentialVolumePlanningSectionDataOTO fillChangedPotentialVolumeSectionDataOTO(
			BCigdChangedPotentialVolumePlanningSectionDataOTO aChangedPotentialVolumePlanningSectionDataOTO,
			BCiPotentialVolumePlanningSectionConditionsOTO aPotentialVolumePlanningSectionConditionsOTO,
			BCiPotentialVolumePlanCarModelDataOTO aPotentialVolumePlanCarModelDataOTO) {

		aChangedPotentialVolumePlanningSectionDataOTO.setPlanningSectionConditions(aPotentialVolumePlanningSectionConditionsOTO);
		aChangedPotentialVolumePlanningSectionDataOTO.setCarModelData(aPotentialVolumePlanCarModelDataOTO);

		return aChangedPotentialVolumePlanningSectionDataOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionDateConditionOTO}
	 *
	 * @param aPotentialVolumePlanningSectionDateConditionOTO TO to fill
	 * @param aDate date
	 * @param aComparisonOperator comparison operator
	 * @param aValidRange valid range
	 * @param aMandatory mandatory
	 * @param aAvailableComparisonOperatorList available comparison operator list
	 * @param aConditionModificationPermissionLevel condition modification permission level
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionDateConditionOTO fillPotentialVolumePlanningSectionDateConditionOTO(
			BCigdPotentialVolumePlanningSectionDateConditionOTO aPotentialVolumePlanningSectionDateConditionOTO,
			Date aDate,
			BCnComparisonOperator aComparisonOperator,
			BCcDateRange aValidRange, boolean aMandatory,
			List<BCnComparisonOperator> aAvailableComparisonOperatorList,
			BCnPermissionLevel aConditionModificationPermissionLevel) {

		aPotentialVolumePlanningSectionDateConditionOTO.setDate(aDate);
		aPotentialVolumePlanningSectionDateConditionOTO.setComparisonOperator(aComparisonOperator);
		aPotentialVolumePlanningSectionDateConditionOTO.setMinValue(aValidRange != null ? aValidRange.getStartDate() : null);
		aPotentialVolumePlanningSectionDateConditionOTO.setMaxValue(aValidRange != null ? aValidRange.getEndDate() : null);
		aPotentialVolumePlanningSectionDateConditionOTO.setMandatory(aMandatory);
		aPotentialVolumePlanningSectionDateConditionOTO.setAvailableComparisonOperatorList(aAvailableComparisonOperatorList);

		aPotentialVolumePlanningSectionDateConditionOTO.setConditionModificationPermissionLevel(aConditionModificationPermissionLevel);

		return aPotentialVolumePlanningSectionDateConditionOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningSectionConditionOTO}
	 *
	 * @param aPotentialVolumePlanningSectionDateConditionOTO TO to fill
	 * @param aConditionAssignmentType condition assignment type
	 * @param aConditionItemList condition item list
	 * @param aConditionModificationPermissionLevel condition modification permission level
	 * @param <T> generic type
	 * @return filled TO
	 */
	public <T> BCigdPotentialVolumePlanningSectionConditionOTO<T> fillPotentialVolumePlanningSectionConditionOTO(
			BCigdPotentialVolumePlanningSectionConditionOTO<T> aPotentialVolumePlanningSectionDateConditionOTO,
			BCnConditionAssignmentType aConditionAssignmentType,
			List<T> aConditionItemList,
			BCnPermissionLevel aConditionModificationPermissionLevel) {

		aPotentialVolumePlanningSectionDateConditionOTO.setAssignmentType(aConditionAssignmentType);
		aPotentialVolumePlanningSectionDateConditionOTO.setConditionItemList(aConditionItemList);

		aPotentialVolumePlanningSectionDateConditionOTO.setConditionModificationPermissionLevel(aConditionModificationPermissionLevel);

		return aPotentialVolumePlanningSectionDateConditionOTO;
	}

	/**
	 * Fills {@link BCiPotentialVolumePlanningReportDataOTO}t
	 *
	 * @param aPotentialVolumePlanningReportDataOTO TO to fill
	 * @param aPlanName plan name
	 * @param aCarModelTotalData car model total data
	 * @param aPotentialVolumePlanningSectionReportDataList potential volume planning section report data list
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningReportDataOTO fillPotentialVolumePlanReportDataOTO(
			BCigdPotentialVolumePlanningReportDataOTO aPotentialVolumePlanningReportDataOTO,
			String aPlanName,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelTotalData,
			List<BCiPotentialVolumePlanningSectionReportDataOTO> aPotentialVolumePlanningSectionReportDataList) {

		aPotentialVolumePlanningReportDataOTO.setPlanName(aPlanName);
		aPotentialVolumePlanningReportDataOTO.setCarModelTotalData(aCarModelTotalData);
		aPotentialVolumePlanningReportDataOTO.setPotentialVolumePlanningSectionReportDataList(aPotentialVolumePlanningSectionReportDataList);

		return aPotentialVolumePlanningReportDataOTO;
	}

	/**
	 * Fills BCiPotentialVolumePlanningReportSheetDataOTO
	 *
	 * @param aPotentialVolumePlanningSectionReportDataOTO TO to fill
	 * @param aPotentialVolumePlanningSectionEO section EO
	 * @param aNadinActionCodeList nadin action code list
	 * @param aCustomerCategoryCodeList customer category code list
	 * @param aSellingDealerNumberList selling dealer number list
	 * @param aSupplierDealerNumberList supplier dealer number list
	 * @param aCarModelDataOTO car model data OTO
	 * @return filled TO
	 */
	public BCigdPotentialVolumePlanningSectionReportDataOTO fillPotentialVolumePlanReportSheetDataOTO(
			BCigdPotentialVolumePlanningSectionReportDataOTO aPotentialVolumePlanningSectionReportDataOTO,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			List<String> aNadinActionCodeList,
			List<String> aCustomerCategoryCodeList,
			List<String> aSellingDealerNumberList,
			List<String> aSupplierDealerNumberList,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO) {

		aPotentialVolumePlanningSectionReportDataOTO.setName(aPotentialVolumePlanningSectionEO.getPlanningSectionName());
		aPotentialVolumePlanningSectionReportDataOTO.setImporterArrivalDateComparisonOperator(aPotentialVolumePlanningSectionEO.getImporterArrivalDateOperator());
		aPotentialVolumePlanningSectionReportDataOTO.setImporterArrivalDate(aPotentialVolumePlanningSectionEO.getImporterArrivalDate());
		aPotentialVolumePlanningSectionReportDataOTO.setStockArrivalDateComparisonOperator(aPotentialVolumePlanningSectionEO.getStockArrivalDateOperator());
		aPotentialVolumePlanningSectionReportDataOTO.setStockArrivalDate(aPotentialVolumePlanningSectionEO.getStockArrivalDate());
		aPotentialVolumePlanningSectionReportDataOTO.setNadinActionConditionAssignmentType(aPotentialVolumePlanningSectionEO.getNadinActionAssignmentType());
		aPotentialVolumePlanningSectionReportDataOTO.setNadinActionCodeList(aNadinActionCodeList);
		aPotentialVolumePlanningSectionReportDataOTO.setCustomerCategoryConditionAssignmentType(aPotentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType());
		aPotentialVolumePlanningSectionReportDataOTO.setCustomerCategoryCodeList(aCustomerCategoryCodeList);
		aPotentialVolumePlanningSectionReportDataOTO.setSellingDealerConditionAssignmentType(aPotentialVolumePlanningSectionEO.getSellingDealerAssignmentType());
		aPotentialVolumePlanningSectionReportDataOTO.setSellingDealerNumberList(aSellingDealerNumberList);
		aPotentialVolumePlanningSectionReportDataOTO.setSupplierDealerConditionAssignmentType(aPotentialVolumePlanningSectionEO.getSupplierDealerAssignmentType());
		aPotentialVolumePlanningSectionReportDataOTO.setSupplierDealerNumberList(aSupplierDealerNumberList);
		aPotentialVolumePlanningSectionReportDataOTO.setCarModelData(aCarModelDataOTO);

		return aPotentialVolumePlanningSectionReportDataOTO;
	}
}
