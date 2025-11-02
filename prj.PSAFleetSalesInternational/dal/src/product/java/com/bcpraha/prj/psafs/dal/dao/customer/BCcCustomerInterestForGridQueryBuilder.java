package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerInterestForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerInterestForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Customer interest for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/29/2020 1:33 PM
 */
public class BCcCustomerInterestForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerInterestItemOTO> {

	private final BCcDataId marketId;

	private BCcgCustomerInterestForGridEOMetadata metadata;

	/**
	 * @param aMarketId market id
	 */
	public BCcCustomerInterestForGridQueryBuilder(BCcDataId aMarketId) {
		marketId = aMarketId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cifgqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerInterestForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerInterestItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerInterestItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(metadata.marketId.eq(marketId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerInterestItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerInterestId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerInterestItemOTO> getResultTypeClass() {
		return BCcgdCustomerInterestItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(7);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_ID, metadata.customerInterestId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_GROUP_NAME,
				metadata.customerInterestGroupName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_NAME, metadata.customerInterestName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_TYPE, metadata.customerInterestType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.IS_ACTIVE, metadata.isActive);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_AT, metadata.createdAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerInterestId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerInterestItemOTO> aQuery) {
		aQuery.orderBy(metadata.customerInterestName.asc());
		aQuery.orderBy(metadata.customerInterestId.asc());
	}

}
