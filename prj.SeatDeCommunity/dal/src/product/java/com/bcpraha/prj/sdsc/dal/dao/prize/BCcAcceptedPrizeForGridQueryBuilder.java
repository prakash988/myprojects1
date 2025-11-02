package com.bcpraha.prj.sdsc.dal.dao.prize;

import ext.java.lang.IntegerMetadata;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCcgdAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgAcceptedPrizeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcAcceptedPrizeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Accepted prize for grid query builder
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
public class BCcAcceptedPrizeForGridQueryBuilder extends BCcAbstractPrizeForGridQueryBuilder<BCiAcceptedPrizeItemOTO> {

	private BCcgAcceptedPrizeForGridEOMetadata metadata;

	/**
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the identifier of the salesman
	 * @param aPrizeAvailableYear the prize available prizeAvailableYear
	 */
	public BCcAcceptedPrizeForGridQueryBuilder(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aPrizeAvailableYear) {
		super(aDepartmentId, aSalesmanIdSet, aPrizeAvailableYear);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("apfg", aQueryBuilderAlias);
		metadata = new BCcgAcceptedPrizeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiAcceptedPrizeItemOTO> createQuery() {
		HibernateQuery<BCiAcceptedPrizeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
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
	protected void addSingleItemPredicate(HibernateQuery<BCiAcceptedPrizeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.prizeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiAcceptedPrizeItemOTO> getResultTypeClass() {
		return BCcgdAcceptedPrizeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(11);

		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_ID, metadata.prizeId);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, metadata.prizeAvailableYear);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_NAME, metadata.prizeName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, metadata.prizeAvailableAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRICE, metadata.price);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.COUNT, metadata.priceCount);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.TOTAL_PRICE, metadata.totalPrice);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.WON_AT, metadata.wonAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.ACCEPTED_AT, metadata.acceptedAt);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.ACCEPTED_BY_USER_NAME, metadata.acceptedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.TAX_PAID_BY_SEAT, metadata.isTaxPaidBySeat);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.prizeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiAcceptedPrizeItemOTO> aQuery) {
		aQuery.orderBy(metadata.prizeId.asc());
	}

	/**
	 * @return the metadata
	 */
	public BCcgAcceptedPrizeForGridEOMetadata getMetadata() {
		return metadata;
	}
}
