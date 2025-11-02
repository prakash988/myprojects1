package com.bcpraha.prj.sdsc.dal.dao.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.search.FullTextQuery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCcQueryDslTemplate;
import com.querydsl.core.types.dsl.ComparableEntityPath;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcAbstractQuerydslFullTextSearchExecutor}
 * </p>
 * <p>
 * Description: Abstract full text search executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 14.11.2023 15:28
 */
/* HPTASK simon.kohout 30.01.2024 15:22 to be moved to libs */
public abstract class BCcAbstractQuerydslFullTextSearchExecutor {

	private static final Integer BUFFER_SIZE = 500;

	protected Integer getBufferSize() {
		return BUFFER_SIZE;
	}

	protected abstract BCcQueryDslTemplate getQueryDslTemplate();

	/**
	 * Gets full text results
	 *
	 * @param aFullTextQuery full text query
	 * @param aQuery query
	 * @param aIdEntityPath id entity path
	 * @param <S> s
	 * @return result list
	 */
	public <S extends BCcAbstractCommonEO> List<S> getFullTextResultList(
			FullTextQuery aFullTextQuery,
			HibernateQuery<S> aQuery,
			ComparableEntityPath<BCcDataId> aIdEntityPath) {

		HibernateQuery<S> query = createQuery(aQuery);

		if (aFullTextQuery == null) {
			return Collections.emptyList();
		}

		aFullTextQuery.setProjection(FullTextQuery.ID);

		@SuppressWarnings("unchecked")
		List<Object[]> list = aFullTextQuery.list();
		if (list == null || list.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCcDataId> idList = list.stream().map(e -> (BCcDataId) e[0]).collect(Collectors.toList());

		query.where(BCsQueryPredicateUtils.createInPredicate(aIdEntityPath, idList, false));

		List<S> resultList = query.fetch();
		return resultList;
	}

	/**
	 * Gets sorted full text result list
	 *
	 * @param aFullTextQuery full text query
	 * @param aQuery query
	 * @param aIdEntityPath id entity path
	 * @param aGetFilteredEntity extractor of entity used for full text search from result entity
	 * @param aGetIdValue extractor of the id value
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @param <T> t
	 * @param <S> s
	 * @return sorted full text result list
	 */
	@SuppressWarnings("unchecked")
	public <T extends BCcAbstractCommonEO, S extends BCcAbstractCommonEO> List<S> getSortedFullTextResultList(
			FullTextQuery aFullTextQuery,
			HibernateQuery<S> aQuery,
			BCcgDataIdMetadata aIdEntityPath,
			Function<S, T> aGetFilteredEntity,
			Function<T, BCcDataId> aGetIdValue,
			Integer aStartIndex,
			Integer aRecordCount) {

		if (aFullTextQuery == null) {
			return Collections.emptyList();
		}

		HibernateQuery<S> query = createQuery(aQuery);

		Map<BCcDataId, Float> idScoreMap = new HashMap<>();
		List<S> unsortedList;
		if (aRecordCount == null) {

			aFullTextQuery.setProjection(FullTextQuery.ID, FullTextQuery.SCORE);

			List<Object[]> list = aFullTextQuery.list();
			if (list == null || list.isEmpty()) {
				return Collections.emptyList();
			}

			idScoreMap = list.stream().collect(Collectors.toMap(e -> (BCcDataId) e[0], e -> (Float) e[1]));

			query.where(BCsQueryPredicateUtils.createInPredicate(aIdEntityPath, idScoreMap.keySet(), false));

			unsortedList = query.fetch();
		}
		else {
			unsortedList = loadResultListWithBuffer(
					aFullTextQuery,
					idScoreMap,
					query,
					aIdEntityPath,
					aStartIndex,
					aRecordCount
			);
		}

		List<S> resultList = sortResultList(aGetFilteredEntity, aGetIdValue, unsortedList, idScoreMap, aStartIndex, aRecordCount);

		return resultList;
	}

	private <S extends BCcAbstractCommonEO> List<S> loadResultListWithBuffer(
			FullTextQuery aFullTextQuery,
			Map<BCcDataId, Float> aIdScoreMap,
			HibernateQuery<S> aQuery,
			BCcgDataIdMetadata aIdEntityPath,
			Integer aStartIndex,
			Integer aRecordCount) {

		aFullTextQuery.setProjection(FullTextQuery.ID, FullTextQuery.SCORE);

		List<S> finalList = new ArrayList<>();

		boolean fullList = false;
		int firstResult = 0;
		Integer maxResult = getBufferSize();
		while (!fullList) {
			aFullTextQuery.setFirstResult(firstResult);
			aFullTextQuery.setMaxResults(maxResult);
			firstResult += maxResult;

			@SuppressWarnings("unchecked")
			List<Object[]> list = aFullTextQuery.list();
			if (list.isEmpty()) {
				break;
			}

			fullList = list.size() < maxResult;

			List<BCcDataId> idList = new ArrayList<>();
			for (Object[] row : list) {
				BCcDataId id = (BCcDataId) row[0];
				Float score = (Float) row[1];

				aIdScoreMap.put(id, score);
				idList.add(id);
			}
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aIdEntityPath, idList, false));

			List<S> partialResultList = aQuery.fetch();
			finalList.addAll(partialResultList);
			if (finalList.size() >= aStartIndex + aRecordCount) {
				fullList = true;
			}
		}

		return finalList;
	}

	private static <T, S> List<S> sortResultList(
			Function<S, T> aGetFilteredEntity,
			Function<T, BCcDataId> aGetIdValue,
			List<S> aUnsortedList,
			Map<BCcDataId, Float> aIdScoreMap,
			Integer aStartIndex,
			Integer aRecordCount) {

		Stream<S> stream = aUnsortedList.stream()
				.sorted(
						Comparator.comparing(
										(S aEntity) -> {
											T dataEO = aGetFilteredEntity.apply(aEntity);
											BCcDataId id = aGetIdValue.apply(dataEO);

											Float score = aIdScoreMap.get(id);
											if (score == null) {
												throw new IllegalStateException("Score cant be null!");
											}
											return score;
										})
								.reversed());

		if (aStartIndex != null) {
			if (aStartIndex < 0) {
				throw new IllegalArgumentException("Illegal aRecordCount value! [" + aStartIndex + "]");
			}
			if (aStartIndex > 0) {
				stream = stream.skip(aStartIndex - 1);
			}
		}
		if (aRecordCount != null) {
			if (aRecordCount < 0) {
				throw new IllegalArgumentException("Illegal aRecordCount value! [" + aRecordCount + "]");
			}

			stream = stream.limit(aRecordCount);
		}

		List<S> resultList = stream.collect(Collectors.toList());

		return resultList;
	}

	/**
	 * @param aFullTextQuery full text query
	 * @param aQuery query
	 * @param aIdEntityPath id entity path
	 * @param <S> s
	 * @return full text result total count
	 */
	public <S extends BCcAbstractCommonEO> Long getFullTextResultTotalCount(
			FullTextQuery aFullTextQuery,
			HibernateQuery<S> aQuery,
			BCcgDataIdMetadata aIdEntityPath) {
		HibernateQuery<S> query = createQuery(aQuery);

		if (aFullTextQuery == null) {
			return 0L;
		}

		aFullTextQuery.setProjection(FullTextQuery.ID);

		@SuppressWarnings("unchecked")
		List<Object[]> list = aFullTextQuery.list();
		if (list == null || list.isEmpty()) {
			return 0L;
		}

		List<BCcDataId> idList = list.stream().map(e -> (BCcDataId) e[0]).collect(Collectors.toList());

		query.where(BCsQueryPredicateUtils.createInPredicate(aIdEntityPath, idList, false));

		Long resultTotalCount = query.fetchCount();

		return resultTotalCount;
	}

	private <S> HibernateQuery<S> createQuery(HibernateQuery<S> aQuery) {
		HibernateQuery<S> query = getQueryDslTemplate().createQuery(aQuery);
		return query;
	}

}
