package com.bcpraha.prj.psafs.dal.dao.bonus;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCcgdBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBonusPaymentForGridQueryBuilder}
 * </p>
 * <p>
 * Description: bonus payment for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/5/2022 7:51 AM
 */
public class BCcBonusPaymentForGridQueryBuilder extends BCcQueryBuilder<BCiBonusPaymentItemOTO> {

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId bonusId;
	private final BCnProtocolLevel protocolLevel;
	private final BCnSalesType salesType;
	private final Boolean isPaid;

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgBonusPaymentForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aProtocolLevel protocol level
	 * @param aSalesType sales type
	 * @param aIsPaid is paid
	 */
	public BCcBonusPaymentForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnProtocolLevel aProtocolLevel,
			BCnSalesType aSalesType,
			Boolean aIsPaid) {

		marketMandantCondition = aMarketMandantCondition;
		customerId = aCustomerId;
		protocolId = aProtocolId;
		bonusId = aBonusId;
		protocolLevel = aProtocolLevel;
		salesType = aSalesType;
		isPaid = aIsPaid;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("bpfg", aQueryBuilderAlias);
		metadata = new BCcgBonusPaymentForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBonusPaymentItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiBonusPaymentItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (customerId != null) {
			query.where(metadata.customerId.eq(customerId));
		}

		if (protocolId != null) {
			query.where(metadata.protocolId.eq(protocolId));
		}

		if (bonusId != null) {
			query.where(metadata.bonusId.eq(bonusId));
		}

		if (protocolLevel != null) {
			query.where(metadata.protocolLevel.eq(protocolLevel));
		}

		if (salesType != null) {
			query.where(metadata.salesType.eq(salesType));
		}

		if (isPaid != null) {
			query.where(metadata.isPaid.eq(isPaid));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBonusPaymentItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.bonusPaymentId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiBonusPaymentItemOTO> getResultTypeClass() {
		return BCcgdBonusPaymentItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_ID, metadata.bonusPaymentId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_RECIPIENT_TYPE, metadata.bonusRecipientType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.RECIPIENT_CODE, metadata.bonusRecipientCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.RECIPIENT_NAME, metadata.bonusRecipientName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_RECIPIENT_CARE_TYPE, metadata.bonusRecipientCareType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_CODE, metadata.protocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_TYPE_NAME, metadata.protocolTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_LEVEL, metadata.protocolLevel);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROMO_CODE, metadata.promoCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.ORDER_NUMBER, metadata.orderNumber);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DISCOUNT, metadata.discount);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_ID, metadata.bonusId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CODE, metadata.bonusCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_NAME, metadata.bonusName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_TYPE, metadata.bonusType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.REFERENCE_DATE_TYPE, metadata.referenceDateType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_VALID_SINCE, metadata.bonusValidSince);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_VALID_UNTIL, metadata.bonusValidUntil);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_LEVEL, metadata.bonusLevel);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_TYPE, metadata.paymentType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_TYPE, metadata.bonusCalculationType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_COUNT, metadata.evaluatedSaleCount);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_BASE_AMOUNT, metadata.bonusCalculationBaseAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_BASE_PERCENTAGE,
				metadata.bonusCalculationBasePercentage);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_AMOUNT, metadata.bonusAmount);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_SCHEDULE_TYPE, metadata.bonusPaymentScheduleType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.ORDER_DATE, metadata.orderDate);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DELIVERY_DATE, metadata.deliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.REGISTRATION_DATE, metadata.registrationDate);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.SALES_TYPE, metadata.salesType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_SALE_CANCELLED, metadata.isSalesCancelled);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.SALE_CANCELLATION_DATE, metadata.salesCancellationDate);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_BONUS_PAID, metadata.isPaid);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_EXPORTED, metadata.isExported);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.EXPORTED_AT, metadata.exportedAt);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.EXPORTED_BY_USER_NAME, metadata.exportedByUserName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.bonusPaymentId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiBonusPaymentItemOTO> aQuery) {
		aQuery.orderBy(metadata.bonusPaymentId.asc());
	}
}
