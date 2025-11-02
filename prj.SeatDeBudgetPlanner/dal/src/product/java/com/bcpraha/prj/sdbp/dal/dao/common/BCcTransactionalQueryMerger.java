package com.bcpraha.prj.sdbp.dal.dao.common;

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.BeanUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTransactionalQueryMerger}
 * </p>
 * <p>
 * Description: Transactional query merger
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.06.2022 23:15
 */
public class BCcTransactionalQueryMerger<RESULT, BUILDER extends BCcQueryBuilder<RESULT>> {

	private final BCiQueryBuilderFactory<BUILDER> queryBuilderFactory;
	private final Class<? extends RESULT> resultClass;
	private final BCiGridConfigSortITO defaultSort;

	/**
	 * @param aQueryBuilderFactory query builder factory
	 * @param aDefaultSort default sort
	 * @param aResultClass query builder result class
	 */
	public BCcTransactionalQueryMerger(
			BCiQueryBuilderFactory<BUILDER> aQueryBuilderFactory,
			BCiGridConfigSortITO aDefaultSort,
			Class<? extends RESULT> aResultClass) {
		queryBuilderFactory = aQueryBuilderFactory;
		defaultSort = aDefaultSort;
		resultClass = aResultClass;
	}

	/**
	 * Executes item query
	 *
	 * @param aBaseEntityId base entity id
	 * @param aTransactionalEntityId transactional entity id
	 * @param aTransactionId transaction id
	 * @param aQueryExecutor query executor
	 * @param aExpected is expected
	 * @return result
	 */
	public RESULT executeItemQuery(
			BCcDataId aBaseEntityId,
			BCcDataId aTransactionalEntityId,
			BCcDataId aTransactionId,
			Function<HibernateQuery<RESULT>, RESULT> aQueryExecutor,
			boolean aExpected) {

		RESULT result = executeQuery(
				aBaseEntityId,
				aTransactionalEntityId,
				aTransactionId,
				null,
				true,
				true,
				(aQuery, aDataFilterITO) -> aQueryExecutor.apply(aQuery),
				null);
		if (result == null && aExpected) {
			throw new BCxDataNotFoundException("Unique record was not found.");
		}
		return result;
	}

	/**
	 * Executes list query
	 *
	 * @param aTransactionId transaction id
	 * @param aQueryExecutor query executor
	 * @param aDataFilter data filter
	 * @return result
	 */
	public List<RESULT> executeListQuery(
			BCcDataId aTransactionId,
			BiFunction<HibernateQuery<RESULT>, BCiDataFilterITO<?>, List<RESULT>> aQueryExecutor,
			BCiDataFilterITO<?> aDataFilter) {

		List<RESULT> list = executeQuery(
				null,
				null,
				aTransactionId,
				aDataFilter,
				true,
				true,
				aQueryExecutor,
				(aResult1, aResult2) -> {
					Stream<RESULT> stream = Stream.of(
							aResult1.stream(),
							aResult2.stream()).flatMap(e -> e);

					if (aDataFilter != null) {
						Map<Class<?>, Comparator<Object>> comparatorMap = Map.of(String.class, createLocaleDependentStringComparator());
						Comparator<RESULT> comparator = createDataFilterComparator(
								aDataFilter,
								defaultSort,
								resultClass,
								comparatorMap,
								true);
						if (comparator != null) {
							stream = stream.sorted(comparator);
						}

						if (aDataFilter.getStartIndex() != null) {
							stream = stream.skip(aDataFilter.getStartIndex());
						}
						if (aDataFilter.getRecordCount() != null) {
							stream = stream.limit(aDataFilter.getRecordCount());
						}
					}

					List<RESULT> locList = stream.collect(Collectors.toList());
					return locList;
				});

		return list;

	}

	/**
	 * Executes count query
	 *
	 * @param aTransactionId transaction id
	 * @param aQueryExecutor query executor
	 * @param aDataFilter data filter
	 * @return count
	 */
	public Long executeCountQuery(
			BCcDataId aTransactionId,
			Function<HibernateQuery<RESULT>, Long> aQueryExecutor,
			BCiDataFilterITO<?> aDataFilter) {

		Long count = executeQuery(
				null,
				null,
				aTransactionId,
				aDataFilter,
				false,
				false,
				(aQuery, aDataFilterITO) -> aQueryExecutor.apply(aQuery),
				(aCount1, aCount2) -> {
					if (aCount1 == null) {
						return aCount2;
					}
					if (aCount2 == null) {
						return aCount1;
					}
					return aCount1 + aCount2;

				});

		return count;
	}

	/**
	 * Execute query (queries) in all relevant modes and merge their results
	 *
	 * @param aBaseEntityId base entity id
	 * @param aTransactionalEntityId transactional entity id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @param aAppendProjection append projection flag
	 * @param aAppendOrderBy append order flag
	 * @param aQueryExecutor query executor
	 * @param aMergeFunction query merge function
	 * @param <T> result type
	 * @return query result
	 */
	protected final <T> T executeQuery(
			BCcDataId aBaseEntityId,
			BCcDataId aTransactionalEntityId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter,
			boolean aAppendProjection,
			boolean aAppendOrderBy,
			BiFunction<HibernateQuery<RESULT>, BCiDataFilterITO<?>, T> aQueryExecutor,
			BinaryOperator<T> aMergeFunction) {

		if (aTransactionId == null) {
			BUILDER queryBuilder = this.queryBuilderFactory.createQueryBuilder(
					aBaseEntityId,
					aTransactionalEntityId,
					BCnQueryBuilderTransactionMode.NO_TRANSACTION);
			HibernateQuery<RESULT> query = queryBuilder.buildQuery(
					null,
					aDataFilter,
					aAppendProjection,
					aAppendOrderBy);
			T result = aQueryExecutor.apply(query, aDataFilter);
			return result;
		}
		if (aBaseEntityId != null || aTransactionalEntityId != null) {
			T result;
			if (aBaseEntityId != null) {
				HibernateQuery<RESULT> query = createQuery(
						aBaseEntityId,
						aTransactionalEntityId,
						aTransactionId,
						aDataFilter,
						aAppendProjection,
						aAppendOrderBy,
						BCnQueryBuilderTransactionMode.EXISTING_RECORDS);
				result = aQueryExecutor.apply(query, aDataFilter);
			}
			else {
				HibernateQuery<RESULT> query = createQuery(
						null,
						aTransactionalEntityId,
						aTransactionId,
						aDataFilter,
						aAppendProjection,
						aAppendOrderBy,
						BCnQueryBuilderTransactionMode.NEW_RECORDS);
				result = aQueryExecutor.apply(query, aDataFilter);
				if (result == null) {
					query = createQuery(
							null,
							aTransactionalEntityId,
							aTransactionId,
							aDataFilter,
							aAppendProjection,
							aAppendOrderBy,
							BCnQueryBuilderTransactionMode.EXISTING_RECORDS);
					result = aQueryExecutor.apply(query, aDataFilter);
				}
			}

			return result;
		}

		HibernateQuery<RESULT> existingQuery = createQuery(
				null,
				null,
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy,
				BCnQueryBuilderTransactionMode.EXISTING_RECORDS);
		HibernateQuery<RESULT> newQuery = createQuery(
				null,
				null,
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy,
				BCnQueryBuilderTransactionMode.NEW_RECORDS);

		BCigdDataFilterITO<T> emptyFilter = new BCcgdDataFilterITO<>();
		emptyFilter.setAdvancedCriteria(aDataFilter.getAdvancedCriteria());
		emptyFilter.setFields(new ArrayList<>());
		emptyFilter.setGridConfigCode(null);
		emptyFilter.setIdGridConfig(null);
		emptyFilter.setName(null);
		emptyFilter.setSimpleCriteria(aDataFilter.getSimpleCriteria());
		emptyFilter.setSort(null);
		emptyFilter.setStartIndex(null);
		emptyFilter.setRecordCount(null);

		T existingQueryResult = aQueryExecutor.apply(existingQuery, emptyFilter);
		T newQueryResult = aQueryExecutor.apply(newQuery, emptyFilter);

		T result = aMergeFunction.apply(existingQueryResult, newQueryResult);
		return result;

	}

	private HibernateQuery<RESULT> createQuery(
			BCcDataId aBaseEntityId,
			BCcDataId aTransactionalEntityId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter,
			boolean aAppendProjection,
			boolean aAppendOrderBy,
			BCnQueryBuilderTransactionMode aQueryBuilderMode) {

		BUILDER queryBuilder = this.queryBuilderFactory.createQueryBuilder(aBaseEntityId, aTransactionalEntityId, aQueryBuilderMode);

		HibernateQuery<RESULT> query = queryBuilder.buildQuery(
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy);

		return query;
	}

	private <T> Comparator<T> createDataFilterComparator(
			BCiDataFilterITO<?> aDataFilter,
			BCiGridConfigSortITO aDefaultGridConfigSortITO,
			Class<? extends T> aClass,
			Map<Class<?>, Comparator<Object>> aComparatorMap,
			boolean aNullLast) {

		Stream<BCiGridConfigSortITO> stream;
		if (aDataFilter == null || aDataFilter.getSort() == null || aDataFilter.getSort().isEmpty()) {
			if (aDefaultGridConfigSortITO == null) {
				return null;
			}
			stream = Stream.of(aDefaultGridConfigSortITO);
		}
		else {
			if (aDefaultGridConfigSortITO == null) {
				stream = aDataFilter.getSort().stream();
			}
			else {
				stream = Stream.concat(aDataFilter.getSort().stream(), Stream.of(aDefaultGridConfigSortITO));
			}
		}

		Comparator<T> comparator = stream.map(aGridConfigSortITO -> {
			String propertyName = aGridConfigSortITO.getName();
			PropertyDescriptor propertyDescriptor = BeanUtils.getPropertyDescriptor(aClass, propertyName);
			if (propertyDescriptor == null) {
				throw new IllegalStateException("Invalid property! [" + propertyName + "]");
			}

			Class<?> propertyType = propertyDescriptor.getPropertyType();
			Comparator<T> locComparator;

			Comparator<Object> defaultComparator = aComparatorMap == null ? null : aComparatorMap.get(propertyType);
			if (defaultComparator != null) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, propertyType),
							Comparator.nullsLast(defaultComparator));
				}
				else {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, propertyType),
							Comparator.nullsFirst(defaultComparator));
				}
			}
			else if (propertyType == String.class) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, String.class),
							Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
				}
				else {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, String.class),
							Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER));
				}
			}
			else if (Comparable.class.isAssignableFrom(propertyType)) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, Comparable.class),
							Comparator.nullsLast(Comparator.naturalOrder()));
				}
				else {
					locComparator = Comparator.comparing(
							createComparatorKeyExtractor(propertyDescriptor, Comparable.class),
							Comparator.nullsFirst(Comparator.naturalOrder()));
				}
			}
			else {
				throw new IllegalStateException("Field can not be compared! [" + propertyName + "]");
			}
			if (BCnSortType.DESC.equals(aGridConfigSortITO.getType())) {
				locComparator = locComparator.reversed();
			}

			return locComparator;
		}).reduce(Comparator::thenComparing).orElse(null);

		return comparator;
	}

	private Comparator<Object> createLocaleDependentStringComparator() {
		Collator collator = Collator.getInstance(Locale.UK);
		collator.setStrength(Collator.PRIMARY);
		return collator;
	}

	private <T, S> Function<T, S> createComparatorKeyExtractor(
			PropertyDescriptor aPropertyDescriptor,
			Class<S> aKeyClass) {

		if (!aKeyClass.isAssignableFrom(aPropertyDescriptor.getPropertyType())) {
			throw new IllegalArgumentException(
					"Invalid property descriptor [" + aPropertyDescriptor.getName() + "]. The type [" + aKeyClass + "] is expected");
		}

		Function<T, S> extractor = e -> {
			Object value;
			try {
				value = aPropertyDescriptor.getReadMethod().invoke(e);
			}
			catch (IllegalAccessException | InvocationTargetException exception) {
				throw new IllegalStateException("Can not obtain the property [" + aPropertyDescriptor.getName() + "]", exception);
			}

			return aKeyClass.cast(value);
		};
		return extractor;
	}

	public interface BCiQueryBuilderFactory<B> {

		/**
		 * Create query builder
		 *
		 * @param aBaseEntityId base entity id
		 * @param aTransactionalEntityId transactional entity id
		 * @param aQueryBuilderMode query mode
		 * @return query builder
		 */
		B createQueryBuilder(BCcDataId aBaseEntityId, BCcDataId aTransactionalEntityId, BCnQueryBuilderTransactionMode aQueryBuilderMode);
	}

}
