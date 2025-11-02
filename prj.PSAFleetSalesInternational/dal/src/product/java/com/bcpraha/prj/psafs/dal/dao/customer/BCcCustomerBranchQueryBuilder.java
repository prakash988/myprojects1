package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCcgdCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBranchEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerBranchQueryBuilder}
 * </p>
 * <p>
 * Description: Customer branch query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/04/2021 18:25
 */
public class BCcCustomerBranchQueryBuilder extends BCcQueryBuilder<BCiCustomerBranchItemOTO> {

	private BCcgCustomerBranchEOMetadata metadata;
	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcCustomerBranchQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcCustomerBranchQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("cbqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerBranchEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerBranchItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiCustomerBranchItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.customerBranchGroup.market.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerBranchItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerBranchId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerBranchItemOTO> getResultTypeClass() {
		return BCcgdCustomerBranchItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_ID, metadata.customerBranchId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.MARKET_NAME, metadata.customerBranchGroup.market.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_CODE, metadata.customerBranchCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_NAME, metadata.customerBranchName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.EXTERNAL_CUSTOMER_BRANCH_CODE, metadata.externalCustomerBranchCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.ACTIVE, metadata.active);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerBranchId;
	}
}
