package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: financial approval authorization rule mandant restriction for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.08.2022 9:07
 */
public class BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder extends
		BCcQueryBuilder<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> {

	private final Collection<BCcDataId> financialApprovalAuthorizationRuleIdCollection;
	private final Collection<BCcDataId> mandantIdCollection;
	private final Collection<BCnCarUtilizationType> carUtilizationTypeCollection;

	private BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata metadata;

	/**
	 * @param aFinancialApprovalAuthorizationRuleIdCollection the collection of the protocol authorization car model identifiers
	 * @param aMandantIdCollection the collection of the promo code identifiers
	 * @param aCarUtilizationTypeCollection the collection of the restriction value types
	 */
	public BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder(
			Collection<BCcDataId> aFinancialApprovalAuthorizationRuleIdCollection,
			Collection<BCcDataId> aMandantIdCollection,
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection) {

		financialApprovalAuthorizationRuleIdCollection = aFinancialApprovalAuthorizationRuleIdCollection;
		mandantIdCollection = aMandantIdCollection;
		carUtilizationTypeCollection = aCarUtilizationTypeCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("faarmr", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(
				metadata);

		if (financialApprovalAuthorizationRuleIdCollection != null) {
			BCcgFinancialApprovalAuthorizationRuleEOMetadata financialApprovalAuthorizationRuleMetadata = BCcgFinancialApprovalAuthorizationRuleEOMetadata.financialApprovalAuthorizationRule;
			query.join(financialApprovalAuthorizationRuleMetadata)
					.on(financialApprovalAuthorizationRuleMetadata.currentFinancialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRuleVersionId
							.eq(metadata.financialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRuleVersionId));

			query.where(financialApprovalAuthorizationRuleMetadata.financialApprovalAuthorizationRuleId.in(
					financialApprovalAuthorizationRuleIdCollection,
					false));
		}

		if (mandantIdCollection != null) {
			query.where(metadata.mandant.mandantId.in(mandantIdCollection, false));
		}

		if (carUtilizationTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.carUtilizationType, carUtilizationTypeCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalAuthorizationRuleMandantRestrictionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID,
				metadata.financialApprovalAuthorizationRuleMandantRestrictionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID,
				metadata.financialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRuleVersionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID,
				metadata.financialApprovalAuthorizationRuleVersion.financialApprovalAuthorizationRule.financialApprovalAuthorizationRuleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.MANDANT_ID,
				metadata.mandant.mandantId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.CAR_UTILIZATION_TYPE,
				metadata.carUtilizationType);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.EXTENDED_VALUE_SUPPORTED,
				new CaseBuilder()
						.when(metadata.financialApprovalAuthorizationRuleRestrictionCollection.isNotEmpty())
						.then(true)
						.otherwise(false));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_FLAT_CELL_VALUE_OTO.CHANGE_DATE,
				metadata.changeDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalAuthorizationRuleMandantRestrictionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> aQuery) {
		aQuery.orderBy(metadata.financialApprovalAuthorizationRuleMandantRestrictionId.asc());
	}
}
