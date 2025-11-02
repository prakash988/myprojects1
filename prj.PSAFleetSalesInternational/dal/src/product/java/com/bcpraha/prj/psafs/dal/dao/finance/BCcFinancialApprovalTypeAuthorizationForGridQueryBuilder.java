package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCcgdFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCnQueryBuilderTransactionMode;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeAuthorizationForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeAuthorizationTransactionForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.06.2022 14:11
 */
public class BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder
		extends BCcQueryBuilder<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> {

	private final BCcDataId financialApprovalTypeAuthorizationId;
	private final BCcDataId financialApprovalTypeAuthorizationTransactionId;

	private final BCcDataId financialApprovalTypeVersionId;
	private final BCnFinancialApprovalAuthorizationLevel authorizationLevel;
	private final BCnQueryBuilderTransactionMode queryBuilderMode;

	private BCcgFinancialApprovalTypeAuthorizationForGridEOMetadata metadata;
	private BCcgFinancialApprovalTypeAuthorizationTransactionForGridEOMetadata transactionMetadata;

	/**
	 * Constructs {@link BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder}
	 *
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization ID
	 * @param aFinancialApprovalTypeAuthorizationTransactionId financial approval type authorization transaction ID
	 * @param aFinancialApprovalTypeVersionId financial approval type version ID
	 * @param aAuthorizationLevel authorization level
	 * @param aQueryBuilderMode query builder mode
	 */
	public BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder(
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId,
			BCcDataId aFinancialApprovalTypeVersionId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnQueryBuilderTransactionMode aQueryBuilderMode) {
		financialApprovalTypeAuthorizationId = aFinancialApprovalTypeAuthorizationId;
		financialApprovalTypeAuthorizationTransactionId = aFinancialApprovalTypeAuthorizationTransactionId;
		financialApprovalTypeVersionId = aFinancialApprovalTypeVersionId;
		authorizationLevel = aAuthorizationLevel;
		queryBuilderMode = aQueryBuilderMode;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("fatafg", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalTypeAuthorizationForGridEOMetadata(entityAlias);

		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (financialApprovalTypeAuthorizationId != null) {
			query.where(metadata.financialApprovalTypeAuthorizationId.eq(financialApprovalTypeAuthorizationId));
		}

		if (aTransactionId == null) {
			if (!BCnQueryBuilderTransactionMode.NO_TRANSACTION.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}
			if (financialApprovalTypeAuthorizationTransactionId != null) {
				throw new IllegalArgumentException("The financial approval type authorization transaction ID is defined but the transaction is not!");
			}

			if (authorizationLevel != null) {
				query.where(metadata.authorizationLevel.eq(authorizationLevel));
			}

			if (financialApprovalTypeVersionId == null) {
				throw new IllegalArgumentException("Financial approval type version must be specified!");
			}

			query.where(metadata.financialApprovalTypeVersionId.eq(financialApprovalTypeVersionId));
		}
		else {
			if (!BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)
					&& !BCnQueryBuilderTransactionMode.NEW_RECORDS.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			transactionMetadata = BCcgFinancialApprovalTypeAuthorizationTransactionForGridEOMetadata.financialApprovalTypeAuthorizationTransactionForGrid;

			if (BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)) {
				query.leftJoin(transactionMetadata)
						.on(metadata.financialApprovalTypeAuthorizationId.eq(transactionMetadata.financialApprovalTypeAuthorizationId)
								.and(transactionMetadata.transactionId.eq(aTransactionId)));

			}
			else { // queryBuilderMode == NEW_RECORDS
				query.rightJoin(transactionMetadata).on(transactionMetadata.transactionId.eq(aTransactionId).and(metadata.isNull()));
				query.where(transactionMetadata.financialApprovalTypeAuthorizationId.isNull());
			}

			if (financialApprovalTypeAuthorizationTransactionId != null) {
				query.where(transactionMetadata.financialApprovalTypeAuthorizationTransactionId.eq(financialApprovalTypeAuthorizationTransactionId));
			}

			BooleanBuilder transactionBooleanBuilder = new BooleanBuilder();

			transactionBooleanBuilder.or(transactionMetadata.isNull());
			transactionBooleanBuilder.orAllOf(
					transactionMetadata.transactionId.eq(aTransactionId),
					transactionMetadata.isDeleted.eq(false));
			query.where(transactionBooleanBuilder);

			if (financialApprovalTypeVersionId != null) {
				BooleanBuilder financialApprovalTypeVersionBooleanBuilder = new BooleanBuilder();

				financialApprovalTypeVersionBooleanBuilder.or(transactionMetadata.isNotNull());
				financialApprovalTypeVersionBooleanBuilder.or(metadata.financialApprovalTypeVersionId.eq(financialApprovalTypeVersionId));
				query.where(financialApprovalTypeVersionBooleanBuilder);
			}
			else {
				query.where(metadata.financialApprovalTypeVersionId.isNull());
				query.where(transactionMetadata.financialApprovalTypeVersionId.isNull());
			}

			if (authorizationLevel != null) {
				query.where(new Coalesce<BCnFinancialApprovalAuthorizationLevel>(
						transactionMetadata.authorizationLevel,
						metadata.authorizationLevel).getValue().eq(authorizationLevel));
			}
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> aQuery, BCcDataId aItemId) {
		throw new IllegalStateException(
				"Given the full join on two tables, single item predicate is handled in the constructor and createQuery method.");
	}

	@Override
	protected Class<? extends BCiFinancialApprovalTypeAuthorizationFlatItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalTypeAuthorizationFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID,
				metadata.financialApprovalTypeAuthorizationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.financialApprovalTypeAuthorizationTransactionId,
						BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.authorizationGroupName,
						metadata.authorizationGroupName));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.ranking,
						metadata.ranking));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_LEVEL,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.authorizationLevel,
						metadata.authorizationLevel));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_TYPE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.authorizationType,
						metadata.authorizationType));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_BUYBACK,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isBuyback,
						metadata.isBuyback));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_F2_M,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isF2M,
						metadata.isF2M));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_MANDATORY,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isMandatory,
						metadata.isMandatory));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_VOLUME_RESTRICTION,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isVolumeRestriction,
						metadata.isVolumeRestriction));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_MARGIN_RESTRICTION,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isMarginRestriction,
						metadata.isMarginRestriction));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.INCLUDED_MARKET_CODES,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.includedMarketCodes,
						metadata.includedMarketCodes));
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.EXCLUDED_MARKET_CODES,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.excludedMarketCodes,
						metadata.excludedMarketCodes));

		return fieldProjectionMap;
	}

	private <T> Expression<T> createValueExpression(
			Function<BCcgFinancialApprovalTypeAuthorizationTransactionForGridEOMetadata, Expression<T>> aTransactionValueExpressionResolver,
			Expression<T> aExpression) {

		if (transactionMetadata == null) {
			return aExpression;
		}

		Expression<T> transactionValueExpression = aTransactionValueExpressionResolver.apply(transactionMetadata);
		return new CaseBuilder()
				.when(transactionMetadata.isNotNull())
				.then(transactionValueExpression)
				.otherwise(aExpression);

	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {

		if (transactionMetadata == null) {
			return metadata.financialApprovalTypeAuthorizationId;
		}
		else {
			return new CaseBuilder()
					.when(metadata.isNotNull())
					.then(metadata.financialApprovalTypeAuthorizationId)
					.otherwise(transactionMetadata.financialApprovalTypeAuthorizationTransactionId);
		}
	}

	/**
	 * @return default sort (should be same as default order)
	 */
	public static BCiGridConfigSortITO getDefaultSort() {
		BCcgdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
		sortITO.setName(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID);
		sortITO.setType(BCnSortType.ASC);
		return sortITO;
	}
}
