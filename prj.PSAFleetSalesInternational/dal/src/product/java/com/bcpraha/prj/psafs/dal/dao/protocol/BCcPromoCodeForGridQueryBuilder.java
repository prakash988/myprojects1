package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCcgdPromoCodeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgPromoCodeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoCodeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: promo code for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 4:39 PM
 */
public class BCcPromoCodeForGridQueryBuilder extends BCcQueryBuilder<BCiPromoCodeItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgPromoCodeForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcPromoCodeForGridQueryBuilder}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcPromoCodeForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pc", aQueryBuilderAlias);
		metadata = new BCcgPromoCodeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPromoCodeItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiPromoCodeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPromoCodeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.promoCodeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPromoCodeItemOTO> getResultTypeClass() {
		return BCcgdPromoCodeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(16);

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_ID, metadata.promoCodeId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE, metadata.promoCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_NAME, metadata.promoCodeName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_GROUP_NAME, metadata.promoCodeGroupName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.STATE, metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.SUB_SUB_CHANNEL_NAMES, metadata.subSubChannelNames);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.promoCodeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPromoCodeItemOTO> aQuery) {
		aQuery.orderBy(metadata.promoCodeId.asc());
	}
}
