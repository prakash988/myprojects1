package com.bcpraha.prj.psafs.dal.dao.bonus;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCcgdBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBonusPaymentExportSelectionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: bonus payment export selection for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/5/2022 10:54 AM
 */
public class BCcBonusPaymentExportSelectionForGridQueryBuilder extends BCcQueryBuilder<BCiBonusPaymentExportSelectionItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgBonusPaymentForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcBonusPaymentExportSelectionForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition) {

		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("bpfg", aQueryBuilderAlias);
		metadata = new BCcgBonusPaymentForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (aTransactionId != null) {
			BCcgBonusPaymentTransactionEOMetadata bonusPaymentTransactionEOMetadata = BCcgBonusPaymentTransactionEOMetadata.bonusPaymentTransaction;
			query.join(bonusPaymentTransactionEOMetadata).on(metadata.bonusPaymentId.eq(bonusPaymentTransactionEOMetadata.bonusPayment.bonusPaymentId).and(
					bonusPaymentTransactionEOMetadata.transaction.transactionId.eq(aTransactionId)));

			query.where(bonusPaymentTransactionEOMetadata.isSelected.eq(true));
		}
		else {
			throw new IllegalArgumentException("Transaction is mandatory!");
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.bonusPaymentId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiBonusPaymentExportSelectionItemOTO> getResultTypeClass() {
		return BCcgdBonusPaymentExportSelectionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_ID, metadata.bonusPaymentId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_RECIPIENT_TYPE, metadata.bonusRecipientType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.RECIPIENT_CODE, metadata.bonusRecipientCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.RECIPIENT_NAME, metadata.bonusRecipientName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_CODE, metadata.protocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_TYPE_NAME, metadata.protocolTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_LEVEL, metadata.protocolLevel);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROMO_CODE, metadata.promoCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.ORDER_NUMBER, metadata.orderNumber);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_ID, metadata.bonusId);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CODE, metadata.bonusCode);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_NAME, metadata.bonusName);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_TYPE, metadata.bonusType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_LEVEL, metadata.bonusLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_TYPE,
				metadata.paymentType);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_TYPE,
				metadata.bonusCalculationType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_COUNT, metadata.evaluatedSaleCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_BASE_AMOUNT,
				metadata.bonusCalculationBaseAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_BASE_PERCENTAGE,
				metadata.bonusCalculationBasePercentage);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.IS_BONUS_PAID, metadata.isPaid);
		fieldProjectionMap.put(
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_SCHEDULE_TYPE,
				metadata.bonusPaymentScheduleType);
		fieldProjectionMap.put(BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.SALES_TYPE, metadata.salesType);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.bonusPaymentId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> aQuery) {
		aQuery.orderBy(metadata.bonusPaymentId.asc());
	}
}
