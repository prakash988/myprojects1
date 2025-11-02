package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDealerForGridQueryBuilder}
 * </p>
 * <p>
 * Description: dealer for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/13/2020 12:56 PM
 */
public class BCcDealerForGridQueryBuilder extends BCcQueryBuilder<BCiDealerItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final List<BCcDataId> dealerIdList;
	private BCcgDealerForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList identifiers of the dealers
	 */
	public BCcDealerForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList) {
		marketMandantCondition = aMarketMandantCondition;
		dealerIdList = aDealerIdList;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("dfgqb", aQueryBuilderAlias);
		metadata = new BCcgDealerForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiDealerItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiDealerItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (dealerIdList != null) {
			query.where(metadata.dealerId.in(dealerIdList, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiDealerItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.dealerId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiDealerItemOTO> getResultTypeClass() {
		return BCcgdDealerItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(13);

		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_ID, metadata.dealerId);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME, metadata.dealerName);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_NUMBER, metadata.webDacNumber);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_OIC, metadata.webDacOic);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE, metadata.isActive);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY, metadata.city);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME, metadata.salesAreaName);
		fieldProjectionMap.put(
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME,
				metadata.responsibleZoneManagerUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_SCORING_TOOL_SUPPORTED, metadata.isScoringToolSupported);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.dealerId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiDealerItemOTO> aQuery) {
		aQuery.orderBy(metadata.dealerId.asc());
	}
}
