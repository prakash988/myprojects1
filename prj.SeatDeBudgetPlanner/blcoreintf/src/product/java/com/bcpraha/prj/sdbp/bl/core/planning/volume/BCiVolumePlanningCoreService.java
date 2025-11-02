package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFilterType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiVolumePlanningCoreService}
 * </p>
 * <p>
 * Description: Volume planning core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2021 10:36
 */
public interface BCiVolumePlanningCoreService {

	/**
	 * @param aPlanningSheetId the planning sheet id
	 * @return planning sheet name
	 */
	String resolvePotentialVolumePlanningSheetName(BCcDataId aPlanningSheetId);

	/**
	 * Updates potential volume planning sheet data
	 *
	 * @param aSessionUser the session user
	 * @param aPlanningSheetId the planning sheet identifier
	 */
	void updatePotentialVolumePlanningSheetData(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId);

	/**
	 * Updates potential volume planning sheet data
	 *
	 * @param aSessionUser the session user
	 * @param aPlanningSheetId the planning sheet identifier
	 */
	void updatePotentialVolumePlanningTotalSheetData(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId);

	/**
	 * Updates potential volume planning sheet data
	 *
	 * @param aSessionUser the session user
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section identifier
	 */
	void updatePotentialVolumePlanningSectionData(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * @param aSessionUser the session user
	 * @param aPlanningSheetId the planning sheet id
	 * @param aPotentialVolumePlanningSectionIdList section id list
	 * @return statistic list
	 */
	Map<BCcDataId, BCiPotentialVolumePlanCarModelStatistic> getPotentialVolumePlanCarModelStatisticMap(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningSheetId,
			List<BCcDataId> aPotentialVolumePlanningSectionIdList);

	/**
	 * Creates potential volume plan condition
	 *
	 * @param aSessionUser session user
	 * @param aCarFilterType car filter
	 * @param aPlanningSheetId planning sheet id
	 * @param aPotentialVolumePlanningSectionIdList potential volume planning section id
	 * @param aCarBrand car brand
	 * @param aCarModelId the car model id
	 * @return condition
	 */
	BCiPotentialVolumePlanCondition createPotentialVolumePlanCondition(
			BCiSessionUser aSessionUser,
			BCnCarFilterType aCarFilterType,
			BCcDataId aPlanningSheetId,
			List<BCcDataId> aPotentialVolumePlanningSectionIdList,
			BCnCarBrand aCarBrand,
			BCcDataId aCarModelId);

	/**
	 * @param aPlanningSheetId the planning sheet id
	 * @return planning sheet name
	 */
	String resolveVolumePlanningSheetName(BCcDataId aPlanningSheetId);

	/**
	 * @param aData data
	 * @param aPlanningSheetId planning sheet id
	 * @param aTemporaryItemSupplier temporary item supplier
	 * @param aTemporaryItemMerger temporary item merger
	 * @param aOutputItemConsumer output item consumer
	 * @param <T> item type
	 */
	<T extends BCiCommonValueLevelData> void updateVolumePlanningData(
			Map<BCiValueLevelKey, T> aData,
			BCcDataId aPlanningSheetId,
			Supplier<T> aTemporaryItemSupplier,
			BiFunction<T, T, T> aTemporaryItemMerger,
			Consumer<T> aOutputItemConsumer);

	interface BCiPotentialVolumePlanCarModelStatistic {

		/**
		 * @return item id
		 */
		BCcDataId getCarModelId();

		/**
		 * @return potential volume value
		 */
		Integer getPotentialVolumeValue();

		/**
		 * @return actual volume portion value
		 */
		Integer getActualVolumePortionValue();

		/**
		 * @return actual volume value
		 */
		Integer getActualVolumeValue();

		/**
		 * @return planned volume value
		 */
		Integer getPlannedVolumeValue();

	}

}
