package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;

/**
 * <p>
 * Title: {@link BCiPromoteActionCoreService}
 * </p>
 * <p>
 * Description: Promote action core service.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/28/2020 12:22 PM
 */
public interface BCiPromoteActionCoreService {

	/**
	 * Gets the Promote action planned data
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return promote action planned data
	 */
	BCiPromoteActionPlannedData resolvePromoteActionPlannedData(BCcDataId aPromoteActionVersionId);

	/**
	 * @param aData data
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTemporaryItemSupplier temporary item supplier
	 * @param aTemporaryItemMerger temporary item merger
	 * @param aOutputItemConsumer output item consumer
	 * @param <T> item type
	 */
	<T extends BCiCommonValueLevelData> void updatePromoteActionBudgetData(
			Map<BCiValueLevelKey, T> aData,
			BCcDataId aPromoteActionVersionId,
			Supplier<T> aTemporaryItemSupplier,
			BiFunction<T, T, T> aTemporaryItemMerger,
			Consumer<T> aOutputItemConsumer);

	/**
	 * Evaluates the promote action that should be the current one
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 */
	void updateCurrentPromoteActionVersion(BCcDataId aPromoteActionId);

	/**
	 * Updates the promote action statistics
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 */
	void updatePromoteActionStatistics(BCcDataId aPromoteActionId);

	/**
	 * Generates the promote action parameters for customer category structure
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryStructureId original customer category structure id
	 */
	void generatePromoteActionParametersForCustomerCategoryStructure(BCcDataId aCustomerCategoryStructureId, BCcDataId aOriginalCustomerCategoryStructureId);


}
