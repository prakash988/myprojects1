package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcAbstractMultilevelCache;
import com.bcpraha.prj.sdbp.bl.core.common.BCiMultilevelCache;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionParameterCache.BCiPromoteActionParameterCacheKey;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionParameterCache.BCiPromoteActionParameterCacheValue;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionParameterEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionParameterCache}
 * </p>
 * <p>
 * Description: promote action parameter cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/12/2020 2:01 PM
 */
public class BCcPromoteActionParameterCache
		extends BCcAbstractMultilevelCache<BCiPromoteActionParameterCacheKey, BCiPromoteActionParameterCacheValue>
		implements BCiPromoteActionParameterCache {

	private final Map<BCiPromoteActionParameterCacheKey, BCiPromoteActionParameterCacheValue> cacheMap = new HashMap<>();

	/**
	 * Constructs {@link BCcPromoteActionParameterCache}
	 *
	 * @param aDataFetchCommand data fetch command
	 */
	public BCcPromoteActionParameterCache(final BCiDataFetchCommand<BCiPromoteActionParameterCacheKey, BCcPromoteActionParameterEO> aDataFetchCommand) {
		super(aKey -> {
			BCcPromoteActionParameterEO data = aDataFetchCommand.fetchData(aKey);
			BCcDataId dataId = data == null ? null : data.getPromoteActionParameterId();
			return new BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheValue(dataId);
		});
	}

	/**
	 * Constructs {@link BCcPromoteActionParameterCache}. A convenient constructor for creating all levels
	 * of the cache using provided command array.
	 *
	 * @param aCommands Command array for creating all levels of the cache. At least one command has
	 * 		to be passed!
	 */
	@SafeVarargs
	public BCcPromoteActionParameterCache(BCiDataFetchCommand<BCiPromoteActionParameterCacheKey, BCcPromoteActionParameterEO>... aCommands) {

		this(aCommands[0]);

		BCiMultilevelCache<BCiPromoteActionParameterCacheKey, BCiPromoteActionParameterCacheValue> cache = this;
		for (int i = 1; i < aCommands.length; i++) {
			BCiMultilevelCache<BCiPromoteActionParameterCacheKey, BCiPromoteActionParameterCacheValue> nextLevelCache = new BCcPromoteActionParameterCache(
					aCommands[i]);
			cache.setNextLevelCache(nextLevelCache);
			cache = nextLevelCache;
		}
	}

	@Override
	public BCcDataId getPromoteActionParameterId(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId) {

		BCiPromoteActionParameterCacheValue value = get(new BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheKey(
				aPromoteActionSectionType,
				aPromoteActionTypeGroupId,
				aPromoteActionTypeId));

		return value == null ? null : value.getPromoteActionParameterId();
	}

	@Override
	protected BCiPromoteActionParameterCacheValue doGet(BCiPromoteActionParameterCacheKey aKey) {
		return cacheMap.get(aKey);
	}

	@Override
	public void put(BCiPromoteActionParameterCacheKey aKey, BCiPromoteActionParameterCacheValue aValue) {
		cacheMap.putIfAbsent(aKey, aValue);
	}

	@Override
	protected boolean skipCurrentCacheLevel(BCiPromoteActionParameterCacheValue aData) {
		return (aData != null && aData.getPromoteActionParameterId() == null) || super.skipCurrentCacheLevel(aData);
	}

	private static final class BCcPromoteActionParameterCacheKey implements BCiPromoteActionParameterCacheKey {

		private final BCnPromoteActionSectionType promoteActionSectionType;
		private final BCcDataId promoteActionTypeGroupId;
		private final BCcDataId promoteActionTypeId;

		/**
		 * Constructs {@link BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheKey}
		 *
		 * @param aPromoteActionSectionType Promote action section type
		 * @param aPromoteActionTypeGroupId Promote action type group id
		 * @param aPromoteActionTypeId Promote action type id
		 */
		private BCcPromoteActionParameterCacheKey(
				BCnPromoteActionSectionType aPromoteActionSectionType,
				BCcDataId aPromoteActionTypeGroupId,
				BCcDataId aPromoteActionTypeId) {
			promoteActionSectionType = aPromoteActionSectionType;
			promoteActionTypeGroupId = aPromoteActionTypeGroupId;
			promoteActionTypeId = aPromoteActionTypeId;
		}

		@Override
		public BCnPromoteActionSectionType getPromoteActionSectionType() {
			return promoteActionSectionType;
		}

		@Override
		public BCcDataId getPromoteActionTypeGroupId() {
			return promoteActionTypeGroupId;
		}

		@Override
		public BCcDataId getPromoteActionTypeId() {
			return promoteActionTypeId;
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

			BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheKey obj = (BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheKey) aObj;
			return BCsObjectUtils.objectsEqual(promoteActionSectionType, obj.getPromoteActionSectionType())
					&& BCsObjectUtils.objectsEqual(promoteActionTypeGroupId, obj.getPromoteActionTypeGroupId())
					&& BCsObjectUtils.objectsEqual(promoteActionTypeId, obj.getPromoteActionTypeId());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(promoteActionSectionType);
			builder.append(promoteActionTypeGroupId);
			builder.append(promoteActionTypeId);

			return builder.toHashCode();
		}
	}

	private static final class BCcPromoteActionParameterCacheValue implements BCiPromoteActionParameterCacheValue {

		private final BCcDataId promoteActionParameterId;

		/**
		 * Constructs {@link BCcPromoteActionParameterCache.BCcPromoteActionParameterCacheKey}
		 *
		 * @param aPromoteActionParameterId Promote action parameter id
		 */
		private BCcPromoteActionParameterCacheValue(BCcDataId aPromoteActionParameterId) {
			promoteActionParameterId = aPromoteActionParameterId;
		}

		@Override
		public BCcDataId getPromoteActionParameterId() {
			return promoteActionParameterId;
		}
	}

}
