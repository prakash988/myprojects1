package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Authorization For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 10:19
 */
public class BCcFinancialApprovalAuthorizationForGridQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalAuthorizationFlatItemOTO> {

	private final BCcDataId financialApprovalId;
	private BCcgFinancialApprovalAuthorizationForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationForGridQueryBuilder}
	 *
	 * @param aFinancialApprovalId financial approval id
	 */
	public BCcFinancialApprovalAuthorizationForGridQueryBuilder(BCcDataId aFinancialApprovalId) {
		financialApprovalId = aFinancialApprovalId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("faafg", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalAuthorizationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		if (financialApprovalId != null) {
			query.where(metadata.financialApprovalId.eq(financialApprovalId));
		}
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalAuthorizationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalAuthorizationFlatItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalAuthorizationFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_ID,
				metadata.financialApprovalAuthorizationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				metadata.ranking);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_GROUP_ID,
				metadata.financialApprovalAuthorizationGroupId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
				metadata.authorizationGroupName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_LEVEL,
				metadata.authorizationLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_TYPE,
				metadata.authorizationType);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_STATE,
				metadata.authorizationState);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.COMMENT,
				metadata.comment);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalAuthorizationId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.sortOrder.asc());
	}
}
