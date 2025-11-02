package com.bcpraha.prj.psafs.dal.dao.bonus;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCcgdBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBonusForGridQueryBuilder}
 * </p>
 * <p>
 * Description: bonus for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 9:40 AM
 */
public class BCcBonusForGridQueryBuilder extends BCcQueryBuilder<BCiBonusItemOTO> {

	private final BCcDataId customerId;

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgBonusForGridEOMetadata metadata;

	/**
	 * @param aCustomerId customer id
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcBonusForGridQueryBuilder(BCcDataId aCustomerId, BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("bfg", aQueryBuilderAlias);
		metadata = new BCcgBonusForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBonusItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiBonusItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (customerId != null) {

			BCcgBonusCustomerEOMetadata bonusCustomerMetadata = BCcgBonusCustomerEOMetadata.bonusCustomer;
			HibernateQuery<BCcBonusCustomerEO> bonusCustomerQuery = BCsQueryDslFactory.createDetachedQueryFrom(bonusCustomerMetadata);

			bonusCustomerQuery.where(bonusCustomerMetadata.customer.customerId.eq(customerId));
			bonusCustomerQuery.where(bonusCustomerMetadata.bonus.bonusId.eq(metadata.bonusId));

			query.where(bonusCustomerQuery.exists());
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBonusItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.bonusId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiBonusItemOTO> getResultTypeClass() {
		return BCcgdBonusItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_ID, metadata.bonusId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_CODE, metadata.bonusCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_PERIMETER, metadata.bonusPerimeter);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_RECIPIENT_TYPE, metadata.bonusRecipientType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.RECIPIENT_CODES, metadata.bonusRecipientCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.RECIPIENT_NAMES, metadata.bonusRecipientName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_NAME, metadata.bonusName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_SHORT_NAME, metadata.bonusShortName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_TYPE, metadata.bonusType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_CALCULATION_TYPE, metadata.bonusCalculationType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.OWNER_USER_NAME, metadata.ownerUserName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.REFERENCE_DATE_TYPE, metadata.referenceDateType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_STATE, metadata.bonusState);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CAR_COUNT, metadata.carCount);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.TOTAL_AMOUNT, metadata.totalAmount);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.bonusId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiBonusItemOTO> aQuery) {
		aQuery.orderBy(metadata.bonusId.asc());
	}
}
