package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCcgdProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCustomerSubsidiaryAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCustomerSubsidiaryAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolDealerAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolLeaserEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.DateTimeExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol for grid query builder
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
public class BCcProtocolForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final Boolean isConfidential;
	private final BCcDataId customerId;
	private final Collection<BCcDataId> dealerIdCollection;
	private final Collection<BCnProtocolState> protocolStateCollection;
	private final Collection<BCnProtocolFinancingType> protocolFinancingTypeCollection;
	private final Collection<BCnCustomerLeaserType> protocolLeaserTypeCollection;

	private BCcgProtocolForGridEOMetadata metadata;
	private BCcgProtocolCustomerSubsidiaryAccessEOMetadata customerSubsidiaryAccessMetadata;
	private StringExpression paymentTermLeadTimeTypeName;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential is confidential
	 * @param aDealerIdCollection dealer id list
	 * @param aProtocolStateCollection protocol state collection
	 * @param aProtocolFinancingTypeCollection protocol financing type collection
	 * @param aProtocolLeaserTypeCollection the protocol leaser type collection
	 */
	public BCcProtocolForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection) {
		marketMandantCondition = aMarketMandantCondition;
		isConfidential = aIsConfidential;
		customerId = aCustomerId;
		dealerIdCollection = aDealerIdCollection;
		protocolStateCollection = aProtocolStateCollection;
		protocolFinancingTypeCollection = aProtocolFinancingTypeCollection;
		protocolLeaserTypeCollection = aProtocolLeaserTypeCollection;

	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolForGridEOMetadata(entityAlias);
		if (customerId != null) {
			customerSubsidiaryAccessMetadata = new BCcgProtocolCustomerSubsidiaryAccessEOMetadata(entityAlias + "_csa");
		}
	}

	@Override
	protected HibernateQuery<BCiProtocolItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (customerId != null) {
			query.leftJoin(customerSubsidiaryAccessMetadata).on(customerSubsidiaryAccessMetadata.protocol.protocolId.eq(metadata.protocolId).and(
					customerSubsidiaryAccessMetadata.customer.customerId.eq(customerId)));

			BCcgProtocolCustomerSubsidiaryAccessEOMetadata customerSubsidiaryAccessMetadata = BCcgProtocolCustomerSubsidiaryAccessEOMetadata.protocolCustomerSubsidiaryAccess;

			HibernateQuery<BCcProtocolCustomerSubsidiaryAccessEO> customerSubsidiaryAccessQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					customerSubsidiaryAccessMetadata);

			customerSubsidiaryAccessQuery.where(customerSubsidiaryAccessMetadata.customer.customerId.eq(customerId));
			customerSubsidiaryAccessQuery.where(customerSubsidiaryAccessMetadata.protocol.protocolId.eq(metadata.protocolId));

			query.where(metadata.customerId.eq(customerId).or(customerSubsidiaryAccessQuery.exists()));
		}

		if (isConfidential != null) {
			query.where(metadata.isConfidential.eq(isConfidential));
		}

		BCsProtocolDaoUtils.appendProtocolDealerCondition(
				query,
				dealerIdCollection,
				metadata.marketMandantId,
				metadata.protocolId,
				metadata.protocolDealerAccessType,
				false);

		if (protocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolState, protocolStateCollection, false));
		}

		if (protocolFinancingTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolFinancingType, protocolFinancingTypeCollection, false));
		}

		BCsProtocolDaoUtils.appendProtocolLeaserCondition(
				query,
				metadata.protocolId,
				protocolLeaserTypeCollection);

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.paymentTermLeadTimeTypeResourceKeyId,
				"qb",
				metadata.paymentTermLeadTimeTypeName);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolItemOTO> getResultTypeClass() {
		return BCcgdProtocolItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		ComparableExpression<Date> validSinceExpression;
		ComparableExpression<Date> validUntilExpression;

		BooleanExpression validSinceWarningExpression;
		BooleanExpression validUntilWarningExpression;

		BooleanExpression protocolValidityWarningExpression;

		if (customerSubsidiaryAccessMetadata == null) {
			validSinceExpression = metadata.validSince;
			validUntilExpression = metadata.validUntil;
			validSinceWarningExpression = Expressions.asBoolean(false);
			validUntilWarningExpression = Expressions.asBoolean(false);
			protocolValidityWarningExpression = Expressions.asBoolean(false);
		}
		else {
			validSinceExpression = new CaseBuilder()
					.when(customerSubsidiaryAccessMetadata.validSince.isNotNull())
					.then(customerSubsidiaryAccessMetadata.validSince)
					.otherwise(metadata.validSince);

			validUntilExpression = new CaseBuilder()
					.when(customerSubsidiaryAccessMetadata.validUntil.isNotNull())
					.then(customerSubsidiaryAccessMetadata.validUntil)
					.otherwise(metadata.validUntil);

			validSinceWarningExpression = validSinceExpression.ne(metadata.validSince);
			validUntilWarningExpression = validUntilExpression.ne(metadata.validUntil);

			DateTimeExpression<Date> currentTimestampExpression = BCsCommonDaoUtils.createCurrentTimestampExpression();

			protocolValidityWarningExpression = new CaseBuilder()
					.when(customerSubsidiaryAccessMetadata.validSince.gt(currentTimestampExpression)).then(true)
					.when(customerSubsidiaryAccessMetadata.validUntil.lt(currentTimestampExpression)).then(true)
					.otherwise(false);
		}

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.ORIGIN_TYPE,
				metadata.originType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CONFIDENTIAL,
				metadata.isConfidential);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_CODE,
				metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_RRDI_NUMBER,
				metadata.customerRrdiNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PARENT_CUSTOMER_NAME,
				metadata.parentCustomerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_BEHAVIOR,
				metadata.protocolBehavior);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS,
				metadata.paymentTermLeadTimeInDays);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROMO_CODES, metadata.promoCodes);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROMO_CODE_NAMES, metadata.promoCodeNames);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_CODE, metadata.tcoCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_USAGE_TYPE, metadata.tcoUsageType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CASH_CCB_CODE, metadata.cashCcbCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.LEASER_CCB_CODE, metadata.leaserCcbCode);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_USER_NAME,
				metadata.ownerUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_AREA_NAME,
				metadata.ownerAreaName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_AREA_TYPE,
				metadata.ownerAreaType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_SINCE, validSinceExpression);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_SINCE_WARNING, validSinceWarningExpression);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_UNTIL, validUntilExpression);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_UNTIL_WARNING, validUntilWarningExpression);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.ORIGINAL_VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.ORIGINAL_VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE,
				metadata.protocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE_CHANGED_BY_USER_NAME,
				metadata.protocolStateChangedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE_CHANGED_AT,
				metadata.protocolStateChangedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OPEN_PROTOCOL_STATE,
				metadata.isOpenProtocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.RESPONSIBLE_USER_GROUP,
				metadata.responsibleUserGroup);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_FINANCING_TYPE,
				metadata.protocolFinancingType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_PROFITABILITY_STUDY_STATE,
				metadata.currentProfitabilityStudyState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.COMMENT,
				metadata.comment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE,
				metadata.protocolDealerAccessType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALERS,
				metadata.protocolDealers);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_LEASERS,
				metadata.protocolLeasers);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_CAR_COUNT,
				metadata.currentCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TARGET_CAR_COUNT,
				metadata.targetCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_VALIDITY_WARNING, protocolValidityWarningExpression);

		return fieldProjectionMap;
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();
		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(metadata.paymentTermLeadTimeTypeId));
		filterFieldBuilderMap.put(
				metadata.protocolDealers,
				new BCcProtocolDealersFilterFieldBuilder(metadata.protocolId));
		filterFieldBuilderMap.put(
				metadata.protocolLeasers,
				new BCcProtocolLeasersFilterFieldBuilder(metadata.protocolId));

		return filterFieldBuilderMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolId.asc());
	}

	private static final class BCcProtocolDealersFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

		private final BCcgDataIdMetadata protocolIdMetadata;

		/**
		 * @param aProtocolIdMetadata protocolId
		 */
		private BCcProtocolDealersFilterFieldBuilder(BCcgDataIdMetadata aProtocolIdMetadata) {
			protocolIdMetadata = aProtocolIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			String value;
			if (aRightValue.getValue() instanceof String) {
				value = (String) aRightValue.getValue();
			}
			else {
				throw new IllegalArgumentException("Unsupported value : " + aRightValue.getValue() + ")");
			}

			BCcgProtocolDealerAccessEOMetadata metadata = BCcgProtocolDealerAccessEOMetadata.protocolDealerAccess;
			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			BCcgProtocolEOMetadata protocolEOMetadata = BCcgProtocolEOMetadata.protocol;
			query.join(metadata.protocol, protocolEOMetadata);

			BCcgDealerEOMetadata dealerEOMetadata = BCcgDealerEOMetadata.dealer;
			query.join(metadata.dealer, dealerEOMetadata);

			query.where(protocolEOMetadata.protocolId.eq(protocolIdMetadata));
			query.where(metadata.isParticularDealer.isTrue());
			query.where(metadata.isDeleted.isFalse());

			query.where(BCsCommonDaoUtils.createComparisonPredicate(
					dealerEOMetadata.dealerNumber,
					value,
					aComparisonOperator,
					aIsCaseInsensitive));

			return aIsNegation ? query.notExists() : query.exists();
		}
	}

	public static class BCcProtocolLeasersFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

		private final BCcgDataIdMetadata protocolIdMetadata;

		/**
		 * @param aProtocolIdMetadata protocolId
		 */
		public BCcProtocolLeasersFilterFieldBuilder(BCcgDataIdMetadata aProtocolIdMetadata) {
			protocolIdMetadata = aProtocolIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			String value;
			if (aRightValue.getValue() instanceof String) {
				value = (String) aRightValue.getValue();
			}
			else {
				throw new IllegalArgumentException("Unsupported value : " + aRightValue.getValue() + ")");
			}

			BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;
			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			BCcgProtocolEOMetadata protocolEOMetadata = BCcgProtocolEOMetadata.protocol;
			query.join(metadata.protocol, protocolEOMetadata);

			BCcgCustomerLeaserEOMetadata customerLeaserEOMetadata = BCcgCustomerLeaserEOMetadata.customerLeaser;
			query.join(metadata.customerLeaser, customerLeaserEOMetadata);

			BCcgCustomerEOMetadata customerEOMetadata = BCcgCustomerEOMetadata.customer;
			query.join(customerLeaserEOMetadata.leaserCustomer, customerEOMetadata);

			query.where(protocolEOMetadata.protocolId.eq(protocolIdMetadata));
			query.where(metadata.isDeleted.isFalse());
			query.where(customerLeaserEOMetadata.isDeleted.isFalse());

			query.where(BCsCommonDaoUtils.createComparisonPredicate(
					customerEOMetadata.customerNationalIdent,
					value,
					aComparisonOperator,
					aIsCaseInsensitive));

			return aIsNegation ? query.notExists() : query.exists();
		}
	}

}
