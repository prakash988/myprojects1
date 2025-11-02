package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelSetForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car model set for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2020 11:34
 */
public class BCcCarModelSetForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelSetItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgCarModelSetForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition the market mandant condition
	 */
	public BCcCarModelSetForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cmsfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelSetForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelSetItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelSetItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelSetItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelSetId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelSetItemOTO> getResultTypeClass() {
		return BCcgdCarModelSetItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_ID, metadata.carModelSetId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.YEAR, metadata.year);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_CODE, metadata.carModelSetCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_NAME, metadata.carModelSetName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_DESCRIPTION, metadata.carModelSetDescription);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_TYPE, metadata.carModelSetType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.USED, metadata.isUsed);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.AVAILABLE_FOR_DEALERS, metadata.isAvailableForDealers);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_COUNT, metadata.carModelCount);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelSetId;
	}

}
