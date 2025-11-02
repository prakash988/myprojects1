package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdbp.bl.core.common.BCcDatedCache;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterCache}
 * </p>
 * <p>
 * Description: Transport Planning Parameter Cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.09.2021 12:29
 */
public class BCcTransportPlanningParameterCache
		extends BCcDatedCache<BCcTransportPlanningParameterCacheKey, BCcTransportPlanningParameterCacheValue> {

	/**
	 * @param aDateRangeList date range list
	 * @param aCommands data fetch commands
	 */
	@SafeVarargs
	public BCcTransportPlanningParameterCache(
			List<BCcDateRange> aDateRangeList,
			BCiDataFetchCommand<BCcTransportPlanningParameterCacheKey, BCcTransportPlanningParameterCacheValue>... aCommands) {
		super(aDateRangeList, value -> new BCcCacheValue<>(value.getValidSince(), value.getValidUntil(), value), aCommands);
	}

	/**
	 * @param aCarModelId car model id
	 * @param aTransshipPointId transship point id
	 * @param aRelevantDate relevant date
	 * @return transport planning parameter EO
	 */
	public BCcTransportPlanningParameterCacheValue getTransportPlanningParameter(
			BCcDataId aCarModelId,
			BCcDataId aTransshipPointId,
			Date aRelevantDate) {

		if (aRelevantDate == null) {
			throw new IllegalArgumentException("The relevant date cannot be null!");
		}

		BCcCacheValue<BCcTransportPlanningParameterCacheValue> planningParameterCacheValue = get(new BCcTransportPlanningParameterCacheKey(
				aCarModelId,
				aTransshipPointId,
				aRelevantDate));

		if (planningParameterCacheValue == null || planningParameterCacheValue.getValue() == null) {
			throw new BCxDataNotFoundException("A planning parameter could not have been neither found nor resolved! "
					+ "carModelId: [" + aCarModelId + "], "
					+ "transshipPointId: [" + aTransshipPointId + "], "
					+ "relevantDate: ["
					+ aRelevantDate + "]");
		}

		return planningParameterCacheValue.getValue();
	}

}
