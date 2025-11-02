package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCcgdFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalPropertyEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.04.2022 14:02
 */
public class BCcFinancialApprovalForGridQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgFinancialApprovalForGridEOMetadata metadata;
	private BCcgFinancialApprovalPropertyEOMetadata opportunityIdPropertyMetadata;
	private BCcgFinancialApprovalPropertyEOMetadata referencePropertyMetadata;
	private BCcgFinancialApprovalPropertyEOMetadata customerNamePropertyMetadata;

	private final Collection<BCcDataId> financialApprovalAuthorizationGroupIdCollection;
	private final Boolean isConfidential;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupIdCollection aFinancialApprovalAuthorizationGroupIdCollection
	 */
	public BCcFinancialApprovalForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential, Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		marketMandantCondition = aMarketMandantCondition;
		financialApprovalAuthorizationGroupIdCollection = aFinancialApprovalAuthorizationGroupIdCollection;
		isConfidential = aIsConfidential;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		metadata = new BCcgFinancialApprovalForGridEOMetadata(resolveEntityAlias("fafg", aQueryBuilderAlias));

		opportunityIdPropertyMetadata = new BCcgFinancialApprovalPropertyEOMetadata(resolveEntityAlias("fapop", aQueryBuilderAlias));
		referencePropertyMetadata = new BCcgFinancialApprovalPropertyEOMetadata(resolveEntityAlias("fapre", aQueryBuilderAlias));
		customerNamePropertyMetadata = new BCcgFinancialApprovalPropertyEOMetadata(resolveEntityAlias("fapcn", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (marketMandantCondition != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(BCsCommonDaoUtils.createMarketMandantPredicate(
					marketMandantCondition,
					metadata.marketId,
					metadata.mandantId,
					metadata.marketMandantId));
			booleanBuilder.or(metadata.marketMandantId.isNull().and(BCsCommonDaoUtils.createMarketConditionPredicate(
					marketMandantCondition,
					metadata.marketId)));

			query.where(booleanBuilder);
		}

		if (isConfidential != null) {
			query.where(metadata.isConfidential.eq(isConfidential));
		}

		if (financialApprovalAuthorizationGroupIdCollection != null) {
			BCcgFinancialApprovalAuthorizationEOMetadata financialApprovalAuthorizationMetadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;
			HibernateQuery<?> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(financialApprovalAuthorizationMetadata);

			subQuery.where(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationGroup.financialApprovalAuthorizationGroupId.in(
					financialApprovalAuthorizationGroupIdCollection));
			subQuery.where(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationRankingGroup.financialApproval.financialApprovalId.eq(
					metadata.financialApprovalId));

			query.where(subQuery.select(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationId).exists());
		}

		createFinancialApprovalPropertyJoin(query, BCnFinancialApprovalPropertyType.OPPORTUNITY_ID, opportunityIdPropertyMetadata);
		createFinancialApprovalPropertyJoin(query, BCnFinancialApprovalPropertyType.REFERENCE, referencePropertyMetadata);
		createFinancialApprovalPropertyJoin(query, BCnFinancialApprovalPropertyType.CUSTOMER_NAME, customerNamePropertyMetadata);

		return query;
	}

	private void createFinancialApprovalPropertyJoin(
			HibernateQuery<?> aQuery,
			BCnFinancialApprovalPropertyType aFinancialApprovalPropertyType,
			BCcgFinancialApprovalPropertyEOMetadata aFinancialApprovalPropertyEOMetadata) {

		aQuery.leftJoin(aFinancialApprovalPropertyEOMetadata).on(metadata.originType.ne(BCnDataOriginType.APPLICATION)
				.and(metadata.financialApprovalId.eq(aFinancialApprovalPropertyEOMetadata.financialApproval.financialApprovalId))
				.and(aFinancialApprovalPropertyEOMetadata.propertyCode.eq(aFinancialApprovalPropertyType)));

	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_ID, metadata.financialApprovalId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT, metadata.mandantCode);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CONFIDENTIAL, metadata.isConfidential);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_CODE, metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME, metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_CATEGORY_NAME,
				metadata.customerCategoryName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_CODE, metadata.protocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_REQUEST_ID, metadata.protocolRequestId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_REQUEST_CODE, metadata.protocolRequestCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CODE,
				metadata.profitabilityStudyCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CREATED_AT,
				metadata.profitabilityStudyCreatedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_CODE,
				metadata.financialApprovalCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_NAME,
				metadata.financialApprovalTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_STATE,
				metadata.financialApprovalState);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CANCELLATION_REASON,
				metadata.cancellationReason);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.RESPONSIBLE_USER_NAME, metadata.responsibleUserName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.SALES_TYPE, metadata.salesType);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCING_TYPE, metadata.financingType);
		/* HPTASK roman.kunovsky 27.07.2022 16:46 rename the deal type name */
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.DEAL_TYPE_NAME, metadata.customerCategoryName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.BUYBACK_TYPE, metadata.buybackType);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.INTERNATIONAL, metadata.isInternational);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES,
				metadata.pendingFinancialApprovalAuthorizationGroupNames);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.OPPORTUNITY_ID_PROPERTY,
				resolveFinancialApprovalPropertyEffectiveValue(opportunityIdPropertyMetadata));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.REFERENCE_PROPERTY,
				resolveFinancialApprovalPropertyEffectiveValue(referencePropertyMetadata));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NAME_PROPERTY,
				resolveFinancialApprovalPropertyEffectiveValue(customerNamePropertyMetadata));

		return fieldProjectionMap;
	}

	private Expression<?> resolveFinancialApprovalPropertyEffectiveValue(BCcgFinancialApprovalPropertyEOMetadata aFinancialApprovalPropertyEOMetadata) {
		Coalesce<String> comparableCoalesce = new Coalesce<>(
				aFinancialApprovalPropertyEOMetadata.stringValue,
				aFinancialApprovalPropertyEOMetadata.integerValue.stringValue(),
				aFinancialApprovalPropertyEOMetadata.decimalValue.stringValue(),
				aFinancialApprovalPropertyEOMetadata.logicalValue.stringValue());
		return Expressions.asString(comparableCoalesce.getValue());
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiFinancialApprovalItemOTO> aQuery) {
		aQuery.orderBy(metadata.financialApprovalId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(1);

		filterFieldBuilderMap.put(
				metadata.pendingFinancialApprovalAuthorizationGroupNames,
				new BCcPendingFinancialApprovalAuthorizationGroupNamesFieldBuilder(metadata.financialApprovalId));

		return filterFieldBuilderMap;
	}

	private static final class BCcPendingFinancialApprovalAuthorizationGroupNamesFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

		private final BCcgDataIdMetadata financialApprovalIdMetadata;

		/**
		 * @param aFinancialApprovalIdMetadata financial approval id metadata
		 */
		private BCcPendingFinancialApprovalAuthorizationGroupNamesFieldBuilder(BCcgDataIdMetadata aFinancialApprovalIdMetadata) {
			financialApprovalIdMetadata = aFinancialApprovalIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
			}

			/* HPTASK simon.kohout 05.04.2023 15:08 temp code the filter should be defined as 	BCcSingleRightValue<BCcDataId>. It will be fixed in next lib.java  */
			BCcDataId value;
			if (aRightValue.getValue() == null) {
				value = null;
			}
			else if (aRightValue.getValue() instanceof BCcDataId) {
				value = (BCcDataId) aRightValue.getValue();
			}
			else if (aRightValue.getValue() instanceof String) {
				value = new BCcDataId((String) aRightValue.getValue());
			}
			else {
				throw new IllegalArgumentException();
			}

			if (value == null) {
				return null;
			}

			BCcgFinancialApprovalAuthorizationEOMetadata financialApprovalAuthorizationEOMetadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(financialApprovalAuthorizationEOMetadata);

			BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata financialApprovalAuthorizationRankingGroupEOMetadata = BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata.financialApprovalAuthorizationRankingGroup;
			subQuery.join(
					financialApprovalAuthorizationEOMetadata.financialApprovalAuthorizationRankingGroup,
					financialApprovalAuthorizationRankingGroupEOMetadata);

			BCcgFinancialApprovalEOMetadata financialApprovalEOMetadata = BCcgFinancialApprovalEOMetadata.financialApproval;
			subQuery.join(financialApprovalAuthorizationRankingGroupEOMetadata.financialApproval, financialApprovalEOMetadata);

			BCcgFinancialApprovalAuthorizationGroupEOMetadata financialApprovalAuthorizationGroupEOMetadata = BCcgFinancialApprovalAuthorizationGroupEOMetadata.financialApprovalAuthorizationGroup;
			subQuery.join(
					financialApprovalAuthorizationEOMetadata.financialApprovalAuthorizationGroup,
					financialApprovalAuthorizationGroupEOMetadata);

			subQuery.where(financialApprovalEOMetadata.financialApprovalId.eq(financialApprovalIdMetadata));
			subQuery.where(financialApprovalAuthorizationEOMetadata.authorizationState.eq(BCnFinancialApprovalAuthorizationState.PENDING));
			subQuery.where(financialApprovalEOMetadata.financialApprovalState.eq(BCnFinancialApprovalState.RUNNING));
			subQuery.where(financialApprovalAuthorizationGroupEOMetadata.financialApprovalAuthorizationGroupId.eq(value));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();

		}
	}
}
