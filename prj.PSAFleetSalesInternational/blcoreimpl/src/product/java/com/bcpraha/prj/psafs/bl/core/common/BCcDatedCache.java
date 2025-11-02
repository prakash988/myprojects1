package com.bcpraha.prj.psafs.bl.core.common;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCcDatedCache}
 * </p>
 * <p>
 * Description: Dated cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2022 0:18
 */
public class BCcDatedCache<Key, Value> implements BCiDatedCache<Key, Value> {

	private final Map<Key, SortedSet<BCcDatedValue<Value>>> cache = new HashMap<>();

	private final BCiDataFetchCommand<Key, Value> fetchCommand;
	private final BCiDataDateRangeResolver<Value> dataDateRangeResolver;
	private final BCiDataBatchFetchCommand<Key, Value> batchFetchCommand;

//	private int hit = 0;
//	private int miss = 0;

	/**
	 * @param aFetchCommand fetch command
	 * @param aBatchFetchCommand batch fetch command
	 * @param aDataDateRangeResolver data dat range resolver
	 */
	public BCcDatedCache(
			BCiDataFetchCommand<Key, Value> aFetchCommand,
			BCiDataBatchFetchCommand<Key, Value> aBatchFetchCommand,
			BCiDataDateRangeResolver<Value> aDataDateRangeResolver) {
		fetchCommand = aFetchCommand;
		dataDateRangeResolver = aDataDateRangeResolver;
		batchFetchCommand = aBatchFetchCommand;
	}

	@Override
	public final synchronized Value get(Key aKey, Date aRelevantDate) {
		if (aRelevantDate == null) {
			throw new IllegalArgumentException();
		}

		Date relevantDate = BCsCommonUtils.normalizeValidSince(aRelevantDate);

		SortedSet<BCcDatedValue<Value>> datedValueSet = cache.computeIfAbsent(
				aKey,
				aKey1 -> {

					Comparator<BCcDatedValue<Value>> comparator = Comparator.comparing(aValue ->
							aValue.getDateRange() != null
									? aValue.getDateRange().getStartDate()
									: null, Comparator.nullsFirst(Comparator.naturalOrder()));

					TreeSet<BCcDatedValue<Value>> treeSet = new TreeSet<>(comparator);
					return treeSet;
				});

		Value value = null;
		boolean valueFound = false;
		for (BCcDatedValue<Value> datedValue : datedValueSet) {

			BCcDateRange dateRange = datedValue.getDateRange();

			if ((dateRange == null || dateRange.getStartDate() == null || relevantDate.compareTo(dateRange.getStartDate()) >= 0)
					&& (dateRange == null || dateRange.getEndDate() == null || relevantDate.compareTo(dateRange.getEndDate()) <= 0)) {
				value = datedValue.getValue();
				valueFound = true;
				break;
			}
			if (dateRange.getStartDate() != null && dateRange.getStartDate().compareTo(relevantDate) > 0) {
				break;
			}
		}
		if (valueFound) {
			//hit++;
			return value;
		}
		//miss++;

		value = fetchCommand.fetchData(aKey, relevantDate);
		if (value == null) {
			if (batchFetchCommand == null) {
				datedValueSet.add(new BCcDatedValue<>(
						null,
						BCcDateRange.of(
								BCsDateTimeUtils.resolveStartOfDay(
										relevantDate,
										LocaleContextHolder.getTimeZone(),
										LocaleContextHolder.getLocale()),
								BCsDateTimeUtils.resolveEndOfDay(
										relevantDate,
										LocaleContextHolder.getTimeZone(),
										LocaleContextHolder.getLocale()))));
			}
			else {

				List<Value> valueList = batchFetchCommand.fetchData(aKey);

				List<BCcDateRange> dateRangeList = new ArrayList<>(valueList.size());
				for (Value loadedValue : valueList) {
					BCcDateRange dateRange = dataDateRangeResolver.resolveDateRange(loadedValue);

					Date startDate = null;
					Date endDate = null;
					if (dateRange.getStartDate() != null) {
						startDate = BCsCommonUtils.normalizeValidSince(dateRange.getStartDate());
					}
					if (dateRange.getEndDate() != null) {
						endDate = BCsCommonUtils.normalizeValidUntil(dateRange.getEndDate());
					}
					BCcDateRange normalizedDateRange = BCcDateRange.of(startDate, endDate);

					dateRangeList.add(normalizedDateRange);
					datedValueSet.add(new BCcDatedValue<>(
							loadedValue,
							normalizedDateRange));
				}

				dateRangeList.sort(Comparator.comparing(BCcDateRange::getStartDate, Comparator.nullsFirst(Comparator.naturalOrder())));
				Date startDate = null;
				boolean openEndPeriod = false;
				for (BCcDateRange dateRange : dateRangeList) {
					if (dateRange.getStartDate() != null && (startDate == null || startDate.compareTo(dateRange.getStartDate()) < 0)) {
						datedValueSet.add(new BCcDatedValue<>(
								null,
								BCcDateRange.of(startDate, BCsCommonUtils.normalizeValidUntil(dateRange.getStartDate(), -1))));
					}
					if (dateRange.getEndDate() != null) {
						startDate = BCsCommonUtils.normalizeValidSince(dateRange.getEndDate(), 1);
						openEndPeriod = false;
					}
					else {
						openEndPeriod = true;
					}

				}
				if (dateRangeList.isEmpty()) {
					datedValueSet.add(new BCcDatedValue<>(null, BCcDateRange.of(null, null)));
				}
				else if (!openEndPeriod) {
					datedValueSet.add(new BCcDatedValue<>(
							null,
							BCcDateRange.of(startDate, null)));
				}
			}

			return null;
		}

		BCcDateRange dateRange = dataDateRangeResolver.resolveDateRange(value);
		datedValueSet.add(new BCcDatedValue<>(
				value,
				dateRange));
		return value;

	}

//	public BigDecimal getCacheHitRate() {
//		return BCsCommonUtils.calculatePercentage(hit, hit + miss);
//	}

	private static final class BCcDatedValue<Value> {

		private final Value value;
		private final BCcDateRange dateRange;

		private BCcDatedValue(Value aValue, BCcDateRange aDateRange) {
			value = aValue;
			dateRange = aDateRange;
		}

		public Value getValue() {
			return value;
		}

		public BCcDateRange getDateRange() {
			return dateRange;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcDatedValue<?> that = (BCcDatedValue<?>) aO;

			return new EqualsBuilder().append(value, that.value).append(dateRange, that.dateRange).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(value).append(dateRange).toHashCode();
		}
	}
}
