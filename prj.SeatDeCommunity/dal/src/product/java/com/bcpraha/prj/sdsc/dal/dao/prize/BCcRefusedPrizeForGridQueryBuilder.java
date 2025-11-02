package com.bcpraha.prj.sdsc.dal.dao.prize;

import ext.java.lang.IntegerMetadata;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgRefusedPrizeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcRefusedPrizeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Refused prize for grid query builder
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
public class BCcRefusedPrizeForGridQueryBuilder extends BCcAbstractPrizeForGridQueryBuilder<BCiRefusedPrizeItemOTO> {

	private BCcgRefusedPrizeForGridEOMetadata metadata;

	/**
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the identifier of the salesman
	 * @param aPrizeAvailableYear the prize available prizeAvailableYear
	 */
	public BCcRefusedPrizeForGridQueryBuilder(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aPrizeAvailableYear) {
		super(aDepartmentId, aSalesmanIdSet, aPrizeAvailableYear);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("rpfg", aQueryBuilderAlias);
		metadata = new BCcgRefusedPrizeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiRefusedPrizeItemOTO> createQuery() {
		HibernateQuery<BCiRefusedPrizeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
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
	protected void addSingleItemPredicate(HibernateQuery<BCiRefusedPrizeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.prizeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiRefusedPrizeItemOTO> getResultTypeClass() {
		return BCcgdRefusedPrizeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_ID, metadata.prizeId);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, metadata.prizeAvailableYear);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_NAME, metadata.prizeName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRICE, metadata.price);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.COUNT, metadata.priceCount);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.TOTAL_PRICE, metadata.totalPrice);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.WON_AT, metadata.wonAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.REFUSED_AT, metadata.refusedAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.REFUSED_BY_USER_NAME, metadata.refusedByUserName);

		return fieldProjectionMap;
	}


	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.prizeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiRefusedPrizeItemOTO> aQuery) {
		aQuery.orderBy(metadata.prizeId.asc());
	}
}
