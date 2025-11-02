package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCcgdPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgPromoCodeGroupForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoCodeGroupForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol base condition for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2020 1:11 PM
 */
public class BCcPromoCodeGroupForGridQueryBuilder extends BCcQueryBuilder<BCiPromoCodeGroupItemOTO> {

	private BCcgPromoCodeGroupForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcPromoCodeGroupForGridQueryBuilder}
	 */
	public BCcPromoCodeGroupForGridQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pcg", aQueryBuilderAlias);
		metadata = new BCcgPromoCodeGroupForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPromoCodeGroupItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiPromoCodeGroupItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPromoCodeGroupItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.promoCodeGroupId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPromoCodeGroupItemOTO> getResultTypeClass() {
		return BCcgdPromoCodeGroupItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(14);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.PROMO_CODE_GROUP_ID,
				metadata.promoCodeGroupId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.PROMO_CODE_GROUP_NAME,
				metadata.promoCodeGroupName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.STATE,
				metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.promoCodeGroupId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPromoCodeGroupItemOTO> aQuery) {
		aQuery.orderBy(metadata.promoCodeGroupId.asc());
	}

}
