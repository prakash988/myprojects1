package com.bcpraha.prj.sdsc.dal.dao.prize;

import ext.java.lang.IntegerMetadata;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgPrizeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPrizeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Prize for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24/11/2020 19:48
 */
public class BCcPrizeForGridQueryBuilder extends BCcAbstractPrizeForGridQueryBuilder<BCiPrizeItemOTO> {

	private final Boolean active;

	private BCcgPrizeForGridEOMetadata metadata;

	/**
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the identifier of the salesman
	 * @param aPrizeAvailableYear the prize available prizeAvailableYear
	 * @param aActive the active filter
	 */
	public BCcPrizeForGridQueryBuilder(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aPrizeAvailableYear, Boolean aActive) {
		super(aDepartmentId, aSalesmanIdSet, aPrizeAvailableYear);
		active = aActive;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("pfg", aQueryBuilderAlias);
		metadata = new BCcgPrizeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPrizeItemOTO> createQuery() {
		HibernateQuery<BCiPrizeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (active != null) {
			query.where(metadata.active.eq(active));
		}

		return query;
	}

	@Override
	protected BCcgDataIdMetadata getDepartmentIdMetadata() {
		return metadata.departmentId;
	}

	@Override
	protected BCcgDataIdMetadata getSalesmanIdMetadata() {
		return metadata.salesmanId;
	}

	@Override
	protected IntegerMetadata getPrizeAvailableYearMetadata() {
		return metadata.prizeAvailableYear;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPrizeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.prizeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPrizeItemOTO> getResultTypeClass() {
		return BCcgdPrizeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);

		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_ID, metadata.prizeId);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, metadata.prizeAvailableYear);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_NAME, metadata.prizeName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, metadata.prizeAvailableAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRICE, metadata.price);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.COUNT, metadata.priceCount);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.TOTAL_PRICE, metadata.totalPrice);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.WON_AT, metadata.wonAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.WON_BY_USER_NAME, metadata.wonByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSAL_DEADLINE, metadata.refusalDeadline);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSED_AT, metadata.refusedAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSED_BY_USER_NAME, metadata.refusedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.DESCRIPTION, metadata.description);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.DOCUMENT_ATTACHED, metadata.isDocumentAttached);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.prizeId;
	}

	protected BCcgPrizeForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPrizeItemOTO> aQuery) {
		aQuery.orderBy(metadata.prizeId.asc());
	}

}
