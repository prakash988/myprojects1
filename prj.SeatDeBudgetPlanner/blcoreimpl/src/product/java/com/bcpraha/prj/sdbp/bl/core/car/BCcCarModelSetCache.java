package com.bcpraha.prj.sdbp.bl.core.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetCache.BCiCarModelSetCacheKey;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetCache.BCiCarModelSetCacheValue;
import com.bcpraha.prj.sdbp.bl.core.common.BCcAbstractMultilevelCache;
import com.bcpraha.prj.sdbp.bl.core.common.BCiMultilevelCache;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;

/**
 * <p>
 * Title: {@link BCcCarModelSetCache}
 * </p>
 * <p>
 * Description: Car model set cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 13:52
 */
public class BCcCarModelSetCache extends BCcAbstractMultilevelCache<BCiCarModelSetCacheKey, BCiCarModelSetCacheValue>
		implements BCiCarModelSetCache {

	private final Map<BCiCarModelSetCacheKey, BCiCarModelSetCacheValue> cacheMap = new HashMap<>();

	/**
	 * Constructs {@link BCcCarModelSetCache}
	 *
	 * @param aDataFetchCommand data fetch command
	 */
	public BCcCarModelSetCache(final BCiDataFetchCommand<BCiCarModelSetCacheKey, BCcCarModelSetEO> aDataFetchCommand) {
		super(aKey -> {
			BCcCarModelSetEO data = aDataFetchCommand.fetchData(aKey);
			BCcDataId dataId = data == null ? null : data.getCarModelSetId();
			return new BCcCarModelSetCacheValue(dataId);
		});
	}

	/**
	 * Constructs {@link BCcCarModelSetCache}. A convenient constructor for creating all levels
	 * of the cache using provided command array.
	 *
	 * @param aCommands Command array for creating all levels of the cache. At least one command has
	 * 		to be passed!
	 */
	@SafeVarargs
	public BCcCarModelSetCache(BCiDataFetchCommand<BCiCarModelSetCacheKey, BCcCarModelSetEO>... aCommands) {

		this(aCommands[0]);

		BCiMultilevelCache<BCiCarModelSetCacheKey, BCiCarModelSetCacheValue> cache = this;
		for (int i = 1; i < aCommands.length; i++) {
			BCiMultilevelCache<BCiCarModelSetCacheKey, BCiCarModelSetCacheValue> nextLevelCache = new BCcCarModelSetCache(aCommands[i]);
			cache.setNextLevelCache(nextLevelCache);
			cache = nextLevelCache;
		}
	}

	@Override
	public BCcDataId getCarModelSetId(
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			BCnDataSourceType aDataSourceType) {

		if (aYear == null) {
			throw new IllegalArgumentException("The year cannot be null!");
		}

		BCiCarModelSetCacheValue value = get(new BCcCarModelSetCacheKey(
				aYear,
				aPlanningInstrumentType,
				aDataSourceType));

		return value == null ? null : value.getCarModelSetId();
	}

	@Override
	protected BCiCarModelSetCacheValue doGet(BCiCarModelSetCacheKey aKey) {
		return cacheMap.get(aKey);
	}

	@Override
	public void put(BCiCarModelSetCacheKey aKey, BCiCarModelSetCacheValue aValue) {
		cacheMap.putIfAbsent(aKey, aValue);
	}

	@Override
	protected boolean skipCurrentCacheLevel(BCiCarModelSetCacheValue aData) {
		return (aData != null && aData.getCarModelSetId() == null) || super.skipCurrentCacheLevel(aData);
	}

	private static final class BCcCarModelSetCacheKey implements BCiCarModelSetCacheKey {

		private final Integer year;
		private final BCnPlanningInstrumentType planningInstrumentType;
		private final BCnDataSourceType dataSourceType;

		/**
		 * Constructs {@link BCcCarModelSetCacheKey}
		 *
		 * @param aYear Year
		 * @param aPlanningInstrumentType Planning instrument type
		 * @param aDataSourceType Data source type
		 */
		private BCcCarModelSetCacheKey(
				Integer aYear,
				BCnPlanningInstrumentType aPlanningInstrumentType,
				BCnDataSourceType aDataSourceType) {
			year = aYear;
			planningInstrumentType = aPlanningInstrumentType;
			dataSourceType = aDataSourceType;
		}

		@Override
		public Integer getYear() {
			return year;
		}

		@Override
		public BCnPlanningInstrumentType getPlanningInstrumentType() {
			return planningInstrumentType;
		}

		@Override
		public BCnDataSourceType getDataSourceType() {
			return dataSourceType;
		}

		@Override
		public boolean equals(Object aObj) {

			if (aObj == this) {
				return true;
			}
			if (aObj == null) {
				return false;
			}
			if (!(this.getClass().equals(aObj.getClass()))) {
				return false;
			}

			BCcCarModelSetCacheKey obj = (BCcCarModelSetCacheKey) aObj;
			return BCsObjectUtils.objectsEqual(year, obj.getYear())
					&& BCsObjectUtils.objectsEqual(planningInstrumentType, obj.getPlanningInstrumentType())
					&& BCsObjectUtils.objectsEqual(dataSourceType, obj.getDataSourceType());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(year);
			builder.append(planningInstrumentType);
			builder.append(dataSourceType);

			return builder.toHashCode();
		}
	}

	private static final class BCcCarModelSetCacheValue implements BCiCarModelSetCacheValue {

		private final BCcDataId carModelSetId;

		/**
		 * Constructs {@link BCcCarModelSetCacheKey}
		 *
		 * @param aCarModelSetId Car model set id
		 */
		private BCcCarModelSetCacheValue(BCcDataId aCarModelSetId) {
			carModelSetId = aCarModelSetId;
		}

		@Override
		public BCcDataId getCarModelSetId() {
			return carModelSetId;
		}
	}
}
