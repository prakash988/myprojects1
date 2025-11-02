package com.bcpraha.prj.sdbp.bl.core.common;

import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;

/**
 * <p>
 * Title: {@link BCcDatedCache}
 * </p>
 * <p>
 * Description: Cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.09.2021 11:42
 */
public class BCcDatedCache<CacheKey extends BCcDatedCache.BCiCacheKey, Value>
		extends BCcAbstractMultilevelCache<CacheKey, BCcDatedCache.BCcCacheValue<Value>> {

	private final Map<CacheKey, BCcCacheValueStorage<Value>> cacheMap = new HashMap<>();

	/**
	 * Constructs {@link BCcDatedCache}
	 *
	 * @param aDateRangeList date range list
	 * @param aCacheValueResolver cache value resolver
	 * @param aDataFetchCommand data fetch command
	 */
	public BCcDatedCache(
			final List<BCcDateRange> aDateRangeList,
			final Function<Value, BCcCacheValue<Value>> aCacheValueResolver,
			final BCiDataFetchCommand<CacheKey, Value> aDataFetchCommand) {

		super(aKey -> {

			Value data = aDataFetchCommand.fetchData(aKey);
			if (data == null) {

				Date relevantDate = aKey.getRelevantDate();
				if (aDateRangeList != null) {

					for (BCcDateRange dateRange : aDateRangeList) {
						if (dateRange == null) {
							return new BCcCacheValue<>(null, null, null);
						}

						if ((dateRange.getStartDate() == null || relevantDate.compareTo(dateRange.getStartDate()) >= 0)
								&& (dateRange.getEndDate() == null || relevantDate.compareTo(dateRange.getEndDate()) <= 0)) {
							return new BCcCacheValue<>(dateRange.getStartDate(), dateRange.getEndDate(), null);
						}
					}
				}

				return new BCcCacheValue<>(
						BCsDateTimeUtils.resolveStartOfDay(
								relevantDate,
								LocaleContextHolder.getTimeZone(),
								LocaleContextHolder.getLocale()),
						BCsDateTimeUtils.resolveEndOfDay(
								relevantDate,
								LocaleContextHolder.getTimeZone(),
								LocaleContextHolder.getLocale()),
						null);

			}

			return aCacheValueResolver.apply(data);
		});
	}

	/**
	 * Constructs {@link BCcDatedCache}. A convenient constructor for creating all levels
	 * of the cache using provided command array.
	 *
	 * @param aDateRangeList date range list
	 * @param aCacheValueResolver cache value resolver
	 * @param aCommands Command array for creating all levels of the cache. At least one command has
	 * 		to be passed!
	 */
	@SafeVarargs
	public BCcDatedCache(
			final List<BCcDateRange> aDateRangeList,
			final Function<Value, BCcCacheValue<Value>> aCacheValueResolver,
			BCiDataFetchCommand<CacheKey, Value>... aCommands) {

		this(aDateRangeList, aCacheValueResolver, aCommands[0]);

		BCiMultilevelCache<CacheKey, BCcCacheValue<Value>> cache = this;
		for (int i = 1; i < aCommands.length; i++) {
			BCiMultilevelCache<CacheKey, BCcCacheValue<Value>> nlCache = new BCcDatedCache<>(aDateRangeList, aCacheValueResolver, aCommands[i]);
			cache.setNextLevelCache(nlCache);
			cache = nlCache;
		}
	}

	@Override
	public void put(CacheKey aKey, BCcCacheValue<Value> aValue) {

		BCcCacheValueStorage<Value> storage = cacheMap.computeIfAbsent(aKey, k -> new BCcCacheValueStorage<>());
		storage.getCacheValueList().add(aValue);
	}

	@Override
	protected BCcCacheValue<Value> doGet(CacheKey aKey) {

		BCcCacheValueStorage<Value> cacheValueStorage = cacheMap.get(aKey);

		if (cacheValueStorage == null) {
			return null;
		}

		Map<Date, BCcCacheValue<Value>> emptyValueMap = cacheValueStorage.getEmptyValueMap();
		Date normalizeRelevantDate = normalizeRelevantDate(aKey.getRelevantDate());
		BCcCacheValue<Value> cacheValue = emptyValueMap.get(normalizeRelevantDate);

		if (cacheValue != null) {
			return cacheValue;
		}

		List<BCcCacheValue<Value>> valueList = cacheValueStorage.getCacheValueList();
		if (valueList != null) {

			Date relevantDate = aKey.getRelevantDate();

			for (BCcCacheValue<Value> value : valueList) {
				if ((value.getLowerBound() == null || relevantDate.compareTo(value.getLowerBound()) >= 0)
						&& (value.getUpperBound() == null || relevantDate.compareTo(value.getUpperBound()) <= 0)) {
					return value;
				}
			}
		}

		return null;
	}

	private Date normalizeRelevantDate(Date aDate) {

		Date normalizeDate = BCsDateTimeUtils.resolveStartOfDay(
				aDate,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return normalizeDate;
	}

	@Override
	protected boolean skipCurrentCacheLevel(BCcCacheValue<Value> aCacheValue) {
		return (aCacheValue != null && aCacheValue.getValue() == null) || super.skipCurrentCacheLevel(aCacheValue);

	}

	public interface BCiCacheKey {

		/**
		 * @return the relevant date
		 */
		Date getRelevantDate();

	}

	static final class BCcCacheValueStorage<Value> {
		private final List<BCcCacheValue<Value>> cacheValueList;
		private final Map<Date, BCcCacheValue<Value>> emptyValueMap;

		BCcCacheValueStorage() {
			emptyValueMap = new HashMap<>();
			cacheValueList = new LinkedList<>();
		}

		/**
		 * Gets planningParameterCacheValueList
		 *
		 * @return value of planningParameterCacheValueList
		 */
		public List<BCcCacheValue<Value>> getCacheValueList() {
			return cacheValueList;
		}

		/**
		 * Gets emptyValueMap
		 *
		 * @return value of emptyValueMap
		 */
		public Map<Date, BCcCacheValue<Value>> getEmptyValueMap() {
			return emptyValueMap;
		}
	}

	public static class BCcCacheValue<T> {

		private final Date lower;
		private final Date upper;
		private final T value;

		/**
		 * @param aLower lower bound
		 * @param aUpper upper bound
		 * @param aValue value
		 */
		public BCcCacheValue(Date aLower, Date aUpper, T aValue) {
			lower = aLower;
			upper = aUpper;
			value = aValue;
		}

		/**
		 * @return upper bound
		 */
		public Date getUpperBound() {
			return upper;
		}

		/**
		 * @return lower bound
		 */
		public Date getLowerBound() {
			return lower;
		}

		/**
		 * @return value
		 */
		public T getValue() {
			return value;
		}
	}
}
