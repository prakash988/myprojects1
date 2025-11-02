package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCcgdMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcMarketSystemConfigurationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: marketa system configuration for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.11.2022 10:15
 */
public class BCcMarketSystemConfigurationForGridQueryBuilder extends BCcQueryBuilder<BCiMarketSystemConfigurationItemOTO> {

	private BCcgMarketEOMetadata metadata;

	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcMarketSystemConfigurationForGridQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcMarketSystemConfigurationForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String marketAlias = resolveEntityAlias("mqb", aQueryBuilderAlias);
		metadata = new BCcgMarketEOMetadata(marketAlias);
	}

	@Override
	protected HibernateQuery<BCiMarketSystemConfigurationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiMarketSystemConfigurationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(metadata.marketId.in(marketCondition.getMarketIdSet(), false));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiMarketSystemConfigurationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.marketId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiMarketSystemConfigurationItemOTO> getResultTypeClass() {
		return BCcgdMarketSystemConfigurationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_ID,
				metadata.marketId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_CODE,
				metadata.marketCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.CURRENCY_NAME,
				metadata.currency.currencyName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.PREFERRED_LANGUAGE_NAME,
				metadata.preferredLanguage.languageName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.TIME_ZONE,
				metadata.timeZone);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.DISTANCE_UNIT_TYPE,
				metadata.distanceUnitType);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.C1ST_CUSTOMER_MANAGEMENT_SUPPORTED,
				metadata.isC1stCustomerManagementSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.PROTOCOL_MANAGEMENT_SUPPORTED,
				metadata.isProtocolManagementSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_SUPPORTED,
				metadata.isFinancialApprovalSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.LOGIN_ENABLED,
				metadata.isLoginEnabled);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.marketId;
	}
}
