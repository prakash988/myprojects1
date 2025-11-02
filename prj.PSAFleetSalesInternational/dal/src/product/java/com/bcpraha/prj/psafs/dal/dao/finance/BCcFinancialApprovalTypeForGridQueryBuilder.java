package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCcgdFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Type For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:29
 */
public class BCcFinancialApprovalTypeForGridQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalTypeItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgFinancialApprovalTypeForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcFinancialApprovalTypeForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("fatfg", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalTypeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalTypeItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalTypeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalTypeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalTypeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalTypeItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalTypeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_ID,
				metadata.financialApprovalTypeId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_CODE,
				metadata.financialApprovalTypeCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_NAME,
				metadata.financialApprovalTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CUSTOMER_CATEGORY_NAMES,
				metadata.customerCategoryNames);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CAR_UTILIZATION_TYPE,
				metadata.carUtilizationType);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.HIGHEST_RANKING, metadata.highestRanking);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.IS_USED, metadata.isUsed);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_STATE,
				metadata.financialApprovalTypeState);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalTypeId;
	}
}
