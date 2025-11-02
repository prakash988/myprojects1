package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCcgdCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerOriginEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerOriginQueryBuilder}
 * </p>
 * <p>
 * Description: Customer Origin Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:35
 */
public class BCcCustomerOriginQueryBuilder extends BCcQueryBuilder<BCiCustomerOriginItemOTO> {

	private BCcgCustomerOriginEOMetadata metadata;
	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcCustomerOriginQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcCustomerOriginQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("coqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerOriginEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerOriginItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiCustomerOriginItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.customerOriginGroup.market.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerOriginItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerOriginId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerOriginItemOTO> getResultTypeClass() {
		return BCcgdCustomerOriginItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(7);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_ID, metadata.customerOriginId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.MARKET_NAME, metadata.customerOriginGroup.market.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_CODE, metadata.customerOriginCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_NAME, metadata.customerOriginName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.EXTERNAL_CUSTOMER_ORIGIN_CODE, metadata.externalCustomerOriginCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_CARE_TYPE, metadata.customerOriginGroup.customerCareType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.ACTIVE, metadata.active);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerOriginId;
	}
}
