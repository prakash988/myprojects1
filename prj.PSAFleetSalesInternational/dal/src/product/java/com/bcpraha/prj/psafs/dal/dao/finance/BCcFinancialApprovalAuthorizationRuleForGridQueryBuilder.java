package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 01.07.2022 8:34
 */
public class BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder
		extends BCcQueryBuilder<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> {

	private final BCiMarketCondition marketCondition;

	private final Map<String, Expression<?>> financialApprovalAuthorizationRuleMandantFieldProjectionMap;
	private final Map<Expression<?>, Pair<BCcDataId, BCnCarUtilizationType>> financialApprovalAuthorizationRuleMandantDefinitionMap;

	private BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata metadata;

	/**
	 * @param aMarketCondition the market condition
	 * @param aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList the mandant field definition list
	 */
	public BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList) {

		marketCondition = aMarketCondition;

		financialApprovalAuthorizationRuleMandantFieldProjectionMap = new HashMap<>();
		financialApprovalAuthorizationRuleMandantDefinitionMap = new HashMap<>();

		if (aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList != null) {
			for (BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition fieldDefinition : aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList) {
				String fieldAlias = fieldDefinition.getFieldIdent();
				Pair<BCcDataId, BCnCarUtilizationType> mandantDefinition = Pair.of(
						fieldDefinition.getMandantId(),
						fieldDefinition.getCarUtilizationType());

				StringExpression expression = Expressions.asString(fieldAlias);

				financialApprovalAuthorizationRuleMandantFieldProjectionMap.put(fieldAlias, expression);
				financialApprovalAuthorizationRuleMandantDefinitionMap.put(expression, mandantDefinition);
			}
		}
	}

	/**
	 * @return metadata
	 */
	public BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("fafg", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (marketCondition != null) {
			BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata marketRestrictionEOMetadata = BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata.financialApprovalAuthorizationRuleMarketRestriction;

			HibernateQuery<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					marketRestrictionEOMetadata);
			subQuery.where(marketRestrictionEOMetadata.financialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRuleVersionId.eq(
					metadata.currentFinancialApprovalAuthorizationRuleVersionId));
			BCsCommonDaoUtils.appendMarketCondition(subQuery, marketCondition, marketRestrictionEOMetadata.market.marketId);

			query.where(subQuery.exists());
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalAuthorizationRuleId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalAuthorizationRuleFlatItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalAuthorizationRuleFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID,
				metadata.financialApprovalAuthorizationRuleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.AUTHORIZATION_RULE_NAME,
				metadata.authorizationRuleName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.AUTHORIZATION_RULE_TYPE,
				metadata.authorizationRuleType);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.AUTHORIZATION_RULE_STATE,
				metadata.authorizationRuleState);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.CUSTOMER_CATEGORY_NAME,
				metadata.customerCategoryName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.FINANCING_TYPE,
				metadata.financingType);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.MARKET_CODES,
				metadata.marketCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FLAT_ITEM_OTO.DESCRIPTION,
				metadata.description);

		fieldProjectionMap.putAll(financialApprovalAuthorizationRuleMandantFieldProjectionMap);
		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalAuthorizationRuleId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.financialApprovalAuthorizationRuleId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		for (Map.Entry<Expression<?>, Pair<BCcDataId, BCnCarUtilizationType>> mandantDefinitionEntry : financialApprovalAuthorizationRuleMandantDefinitionMap.entrySet()) {

			Pair<BCcDataId, BCnCarUtilizationType> mandantDefinition = mandantDefinitionEntry.getValue();

			filterFieldBuilderMap.put(
					mandantDefinitionEntry.getKey(),
					new BCcCarUtilizationTypeFilterFieldBuilder(mandantDefinition.getLeft(), mandantDefinition.getRight(), metadata));
		}

		return filterFieldBuilderMap;
	}

	private static final class BCcCarUtilizationTypeFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, Boolean> {

		private final BCcDataId mandantId;
		private final BCnCarUtilizationType carUtilizationValueType;

		private final BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata financialApprovalAuthorizationRuleForGridEOMetadata;

		/**
		 * @param aMandantId the identifier of the promo code
		 * @param aCarUtilizationValueType the car utilization value type
		 * @param aFinancialApprovalAuthorizationRuleForGridEOMetadata entity metadata
		 */
		private BCcCarUtilizationTypeFilterFieldBuilder(
				BCcDataId aMandantId,
				BCnCarUtilizationType aCarUtilizationValueType,
				BCcgFinancialApprovalAuthorizationRuleForGridEOMetadata aFinancialApprovalAuthorizationRuleForGridEOMetadata) {
			mandantId = aMandantId;
			carUtilizationValueType = aCarUtilizationValueType;

			financialApprovalAuthorizationRuleForGridEOMetadata = aFinancialApprovalAuthorizationRuleForGridEOMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Boolean> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata metadata = BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata.financialApprovalAuthorizationRuleMandantRestriction;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			query.select(metadata.financialApprovalAuthorizationRuleMandantRestrictionId);

			query.where(metadata.mandant.mandantId.eq(mandantId));
			query.where(metadata.carUtilizationType.eq(carUtilizationValueType));
			query.where(metadata.financialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRule.financialApprovalAuthorizationRuleId.eq(
					financialApprovalAuthorizationRuleForGridEOMetadata.financialApprovalAuthorizationRuleId));

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}

			return result;
		}
	}
}
