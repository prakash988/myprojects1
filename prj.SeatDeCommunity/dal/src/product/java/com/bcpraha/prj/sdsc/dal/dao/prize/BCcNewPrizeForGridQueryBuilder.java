package com.bcpraha.prj.sdsc.dal.dao.prize;

import ext.java.lang.IntegerMetadata;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgNewPrizeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcNewPrizeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: New prize for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24/11/2020 19:47
 */
public class BCcNewPrizeForGridQueryBuilder extends BCcAbstractPrizeForGridQueryBuilder<BCiNewPrizeItemOTO> {

	private BCcgNewPrizeForGridEOMetadata metadata;

	/**
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the identifier of the salesman
	 * @param aPrizeAvailableYear the prize available year
	 */
	public BCcNewPrizeForGridQueryBuilder(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aPrizeAvailableYear) {
		super(aDepartmentId, aSalesmanIdSet, aPrizeAvailableYear);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("npfg", aQueryBuilderAlias);
		metadata = new BCcgNewPrizeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiNewPrizeItemOTO> createQuery() {
		HibernateQuery<BCiNewPrizeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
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
	protected void addSingleItemPredicate(HibernateQuery<BCiNewPrizeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.prizeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiNewPrizeItemOTO> getResultTypeClass() {
		return BCcgdNewPrizeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_ID, metadata.prizeId);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, metadata.prizeAvailableYear);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_NAME, metadata.prizeName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, metadata.prizeAvailableAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRICE, metadata.price);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.COUNT, metadata.priceCount);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.TOTAL_PRICE, metadata.totalPrice);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.WON_AT, metadata.wonAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.REFUSAL_DEADLINE, metadata.refusalDeadline);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.prizeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiNewPrizeItemOTO> aQuery) {
		aQuery.orderBy(metadata.prizeId.asc());
	}
}
