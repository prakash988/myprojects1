package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalItemForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalItemForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Customer payment term approval item for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 16:23
 */
public class BCcCustomerPaymentTermApprovalItemForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerPaymentTermApprovalFlatItemOTO> {

	private final BCiMarketCondition marketCondition;
	private final BCcDataId customerPaymentTermApprovalId;
	private final Map<String, Expression<?>> dynamicFieldProjectionMap;
	private final Map<Expression<?>, BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> dynamicFieldDefinitionMap;

	private BCcgCustomerPaymentTermApprovalItemForGridEOMetadata metadata;

	private BCcgPaymentTermLeadTimeTypeEOMetadata paymentTermLeadTimeTypeMetadata;

	private StringExpression paymentTermLeadTimeTypeName;

	/**
	 * @param aMarketCondition the market condition
	 * @param aCustomerPaymentTermApprovalId the identifier of the customer payment term approval
	 * @param aFieldDefinitionList the list of field definitions
	 */
	public BCcCustomerPaymentTermApprovalItemForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList) {
		marketCondition = aMarketCondition;
		customerPaymentTermApprovalId = aCustomerPaymentTermApprovalId;

		dynamicFieldProjectionMap = new HashMap<>();
		dynamicFieldDefinitionMap = new HashMap<>();

		if (aFieldDefinitionList != null) {
			for (BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition fieldDefinition : aFieldDefinitionList) {

				StringExpression expression = Expressions.asString(fieldDefinition.getFieldIdent());

				dynamicFieldProjectionMap.put(
						fieldDefinition.getFieldIdent(),
						expression);
				dynamicFieldDefinitionMap.put(
						expression,
						fieldDefinition);
			}
		}
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cptaifg", aQueryBuilderAlias);
		metadata = new BCcgCustomerPaymentTermApprovalItemForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerPaymentTermApprovalFlatItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiCustomerPaymentTermApprovalFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.marketId);

		if (customerPaymentTermApprovalId != null) {
			query.where(metadata.customerPaymentTermApprovalId.eq(customerPaymentTermApprovalId));
		}

		BCcgCustomerPaymentTermApprovalItemEOMetadata customerPaymentTermApprovalItemMetadata = BCcgCustomerPaymentTermApprovalItemEOMetadata.customerPaymentTermApprovalItem;
		query.join(customerPaymentTermApprovalItemMetadata).on(customerPaymentTermApprovalItemMetadata.customerPaymentTermApprovalItemId.eq(
				metadata.customerPaymentTermApprovalItemId));

		BCcgCustomerPaymentTermEOMetadata customerPaymentTermMetadata = BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm;
		query.join(customerPaymentTermApprovalItemMetadata.customerPaymentTerm, customerPaymentTermMetadata);

		paymentTermLeadTimeTypeMetadata = BCcgPaymentTermLeadTimeTypeEOMetadata.paymentTermLeadTimeType;
		query.join(customerPaymentTermMetadata.paymentTermLeadTimeType, paymentTermLeadTimeTypeMetadata);

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.paymentTermLeadTimeTypeResourceKeyId,
				"qb3",
				metadata.paymentTermLeadTimeTypeName);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerPaymentTermApprovalFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerPaymentTermApprovalItemId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerPaymentTermApprovalFlatItemOTO> getResultTypeClass() {
		return BCcgdCustomerPaymentTermApprovalFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID,
				metadata.customerPaymentTermApprovalItemId);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_ID,
				metadata.customerPaymentTermApprovalId);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE,
				metadata.customerPaymentTermApprovalCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_CODE,
				metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_VAT_IDENT,
				metadata.customerVatIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CITY,
				metadata.city);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.ZIP,
				metadata.zip);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_RELATION_TYPE,
				metadata.customerRelationType);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.MASTER_CUSTOMER_ID,
				metadata.masterCustomerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.MASTER_CUSTOMER_NATIONAL_IDENT,
				metadata.masterCustomerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.MASTER_CUSTOMER_LEGAL_NAME,
				BCsCommonDaoUtils.createNullExpression(String.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.LEAD_TIME_IN_DAYS,
				metadata.leadTimeInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_STATE,
				metadata.customerPaymentTermApprovalState);

		fieldProjectionMap.putAll(dynamicFieldProjectionMap);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerPaymentTermApprovalItemId;
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(paymentTermLeadTimeTypeMetadata.paymentTermLeadTimeTypeId));

		for (Map.Entry<Expression<?>, BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> entry : dynamicFieldDefinitionMap.entrySet()) {

			BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition fieldDefinition = entry.getValue();
			BCnCustomerPaymentTermApprovalAuthorizationFieldType fieldType = fieldDefinition.getFieldType();

			BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?> filter;
			switch (fieldType) {
			case AUTHORIZATION_STATE:
				filter = new BCcCustomerPaymentTermApprovalAuthorizationStateFilterFieldBuilder(
						fieldDefinition.getPaymentTermApprovalAuthorizationGroupId(),
						metadata);
				break;
			case AUTHORIZATION_COMMENT:
				filter = new BCcCustomerPaymentTermApprovalAuthorizationCommentFilterFieldBuilder(
						fieldDefinition.getPaymentTermApprovalAuthorizationGroupId(),
						metadata);
				break;
			case AUTHORIZATION_CHANGED_BY_USER_NAME:
				filter = new BCcCustomerPaymentTermApprovalAuthorizationChangedByUserNameFilterFieldBuilder(
						fieldDefinition.getPaymentTermApprovalAuthorizationGroupId(),
						metadata);
				break;
			case AUTHORIZATION_CHANGED_AT:
				filter = new BCcCustomerPaymentTermApprovalAuthorizationChangedAtFilterFieldBuilder(
						fieldDefinition.getPaymentTermApprovalAuthorizationGroupId(),
						metadata);
				break;
			default:
				throw new IllegalArgumentException("Unsupported field type [" + fieldType + "]!");
			}

			filterFieldBuilderMap.put(entry.getKey(), filter);
		}

		return filterFieldBuilderMap;
	}

	private static final class BCcCustomerPaymentTermApprovalAuthorizationStateFilterFieldBuilder
			extends BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder<BCnCustomerPaymentTermApprovalAuthorizationState> {

		private BCcCustomerPaymentTermApprovalAuthorizationStateFilterFieldBuilder(
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCcgCustomerPaymentTermApprovalItemForGridEOMetadata aCustomerPaymentTermApprovalItemForGridMetadata) {
			super(aPaymentTermApprovalAuthorizationGroupId, aCustomerPaymentTermApprovalItemForGridMetadata);
		}

		@Override
		protected Predicate createPredicate(
				HibernateQuery<?> aSubQuery,
				BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata aMetadata,
				BCnComparisonOperator aComparisonOperator,
				BCnCustomerPaymentTermApprovalAuthorizationState aValue,
				boolean aIsCaseInsensitive) {

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				return aMetadata.authorizationState.eq(aValue);
			}
			if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				return aMetadata.authorizationState.isNull();
			}
			throw new IllegalArgumentException("Unsupported operator [" + aComparisonOperator + "]!");

		}
	}

	private static final class BCcCustomerPaymentTermApprovalAuthorizationCommentFilterFieldBuilder
			extends BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder<String> {

		private BCcCustomerPaymentTermApprovalAuthorizationCommentFilterFieldBuilder(
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCcgCustomerPaymentTermApprovalItemForGridEOMetadata aCustomerPaymentTermApprovalItemForGridMetadata) {
			super(aPaymentTermApprovalAuthorizationGroupId, aCustomerPaymentTermApprovalItemForGridMetadata);
		}

		@Override
		protected Predicate createPredicate(
				HibernateQuery<?> aSubQuery,
				BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata aMetadata,
				BCnComparisonOperator aComparisonOperator,
				String aValue,
				boolean aIsCaseInsensitive) {
			return BCsCommonDaoUtils.createComparisonPredicate(aMetadata.comment, aValue, aComparisonOperator, aIsCaseInsensitive);
		}
	}

	private static final class BCcCustomerPaymentTermApprovalAuthorizationChangedByUserNameFilterFieldBuilder
			extends BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder<String> {

		private BCcCustomerPaymentTermApprovalAuthorizationChangedByUserNameFilterFieldBuilder(
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCcgCustomerPaymentTermApprovalItemForGridEOMetadata aCustomerPaymentTermApprovalItemForGridMetadata) {
			super(aPaymentTermApprovalAuthorizationGroupId, aCustomerPaymentTermApprovalItemForGridMetadata);
		}

		@Override
		protected Predicate createPredicate(
				HibernateQuery<?> aSubQuery,
				BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata aMetadata,
				BCnComparisonOperator aComparisonOperator,
				String aValue,
				boolean aIsCaseInsensitive) {

			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
			aSubQuery.leftJoin(aMetadata.changedBy, userMetadata);

			return BCsCommonDaoUtils.createComparisonPredicate(
					BCsCommonDaoUtils.resolveDisplayName(userMetadata),
					aValue,
					aComparisonOperator,
					aIsCaseInsensitive);
		}
	}

	private static final class BCcCustomerPaymentTermApprovalAuthorizationChangedAtFilterFieldBuilder
			extends BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder<Date> {

		private BCcCustomerPaymentTermApprovalAuthorizationChangedAtFilterFieldBuilder(
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCcgCustomerPaymentTermApprovalItemForGridEOMetadata aCustomerPaymentTermApprovalItemForGridMetadata) {
			super(aPaymentTermApprovalAuthorizationGroupId, aCustomerPaymentTermApprovalItemForGridMetadata);
		}

		@Override
		protected Predicate createPredicate(
				HibernateQuery<?> aSubQuery,
				BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata aMetadata,
				BCnComparisonOperator aComparisonOperator,
				Date aValue,
				boolean aIsCaseInsensitive) {

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				return aMetadata.changedAt.eq(aValue);
			}
			if (BCnComparisonOperator.BEFORE.equals(aComparisonOperator)) {
				return aMetadata.changedAt.before(aValue);
			}
			if (BCnComparisonOperator.AFTER.equals(aComparisonOperator)) {
				return aMetadata.changedAt.after(aValue);
			}
			throw new IllegalArgumentException("Unsupported operator [" + aComparisonOperator + "]!");
		}
	}

	private static abstract class BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder<T>
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, T> {

		private final BCcDataId paymentTermApprovalAuthorizationGroupId;
		private final BCcgCustomerPaymentTermApprovalItemForGridEOMetadata customerPaymentTermApprovalItemForGridMetadata;

		private BCcCustomerPaymentTermApprovalAuthorizationFilterFieldBuilder(
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCcgCustomerPaymentTermApprovalItemForGridEOMetadata aCustomerPaymentTermApprovalItemForGridMetadata) {
			paymentTermApprovalAuthorizationGroupId = aPaymentTermApprovalAuthorizationGroupId;
			customerPaymentTermApprovalItemForGridMetadata = aCustomerPaymentTermApprovalItemForGridMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<T> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata customerPaymentTermApprovalAuthorizationMetadata = BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata.customerPaymentTermApprovalAuthorization;
			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(customerPaymentTermApprovalAuthorizationMetadata);

			query.where(customerPaymentTermApprovalAuthorizationMetadata.paymentTermApprovalAuthorizationGroup.paymentTermApprovalAuthorizationGroupId.eq(
					paymentTermApprovalAuthorizationGroupId));
			query.where(customerPaymentTermApprovalAuthorizationMetadata.customerPaymentTermApprovalAuthorizationRankingGroup.customerPaymentTermApprovalItem.customerPaymentTermApprovalItemId.eq(
					customerPaymentTermApprovalItemForGridMetadata.customerPaymentTermApprovalItemId));

			Predicate predicate = createPredicate(
					query,
					customerPaymentTermApprovalAuthorizationMetadata,
					aComparisonOperator,
					aRightValue.getValue(),
					aIsCaseInsensitive);
			query.where(predicate);

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}

			return result;

		}

		protected abstract Predicate createPredicate(
				HibernateQuery<?> aSubQuery,
				BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata aMetadata,
				BCnComparisonOperator aComparisonOperator, T aValue,
				boolean aIsCaseInsensitive);

	}

}
