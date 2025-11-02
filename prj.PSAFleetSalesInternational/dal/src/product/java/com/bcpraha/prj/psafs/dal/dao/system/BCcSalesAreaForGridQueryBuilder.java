package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCcgdSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesAreaForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Sales Area Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 26/06/2021 19:04
 */
public class BCcSalesAreaForGridQueryBuilder extends BCcQueryBuilder<BCiSalesAreaItemOTO> {

	private BCcgSalesAreaForGridEOMetadata metadata;

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCnSalesAreaType salesAreaType;

	/**
	 * Constructs {@link BCcSalesAreaForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aSalesAreaType sales area type
	 */
	public BCcSalesAreaForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition, BCnSalesAreaType aSalesAreaType) {
		marketMandantCondition = aMarketMandantCondition;
		salesAreaType = aSalesAreaType;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String salesAreaForGridAlias = resolveEntityAlias("safgqb", aQueryBuilderAlias);
		metadata = new BCcgSalesAreaForGridEOMetadata(salesAreaForGridAlias);
	}

	@Override
	protected HibernateQuery<BCiSalesAreaItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSalesAreaItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (salesAreaType != null) {
			query.where(metadata.salesAreaType.eq(salesAreaType));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSalesAreaItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.salesAreaId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSalesAreaItemOTO> getResultTypeClass() {
		return BCcgdSalesAreaItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_ID, metadata.salesAreaId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_CODE, metadata.salesAreaCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_NAME, metadata.salesAreaName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.BUSINESS_TYPE, metadata.businessType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_NAME, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_CODE, metadata.regionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.RESPONSIBLE_USER_NAME,
				metadata.responsibleUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.IS_DEFAULT, metadata.isDefault);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.VALID_UNTIL, metadata.validUntil);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.ZONE_MANAGER_SALES_AREA_NAME, metadata.zoneManagerSalesAreaName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.F2M_LEASER_SALES_AREA_NAME, metadata.f2mLeaserSalesAreaName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.DEALER_SALES_AREA_NAMES, metadata.dealerSalesAreaNames);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.salesAreaId;
	}
}
