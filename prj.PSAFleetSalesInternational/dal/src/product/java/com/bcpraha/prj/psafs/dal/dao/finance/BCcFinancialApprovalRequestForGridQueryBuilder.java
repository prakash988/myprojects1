package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCcgdFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestAuthorizationGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Request For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 11:45
 */
public class BCcFinancialApprovalRequestForGridQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalRequestItemOTO> {

	private final BCcDataId financialApprovalId;
	private final Collection<BCcDataId> financialApprovalAuthorizationGroupIdCollection;
	private BCcgFinancialApprovalRequestForGridEOMetadata metadata;

	/**
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFinancialApprovalAuthorizationGroupIdCollection aFinancialApprovalAuthorizationGroupIdCollection
	 */
	public BCcFinancialApprovalRequestForGridQueryBuilder(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		financialApprovalId = aFinancialApprovalId;
		financialApprovalAuthorizationGroupIdCollection = aFinancialApprovalAuthorizationGroupIdCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("farfg", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalRequestForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalRequestItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiFinancialApprovalRequestItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (financialApprovalId != null) {
			query.where(metadata.financialApprovalId.eq(financialApprovalId));
		}

		if (financialApprovalAuthorizationGroupIdCollection != null) {
			BCcgFinancialApprovalRequestAuthorizationGroupEOMetadata financialApprovalRequestAuthorizationGroupMetadata = BCcgFinancialApprovalRequestAuthorizationGroupEOMetadata.financialApprovalRequestAuthorizationGroup;
			HibernateQuery<?> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					financialApprovalRequestAuthorizationGroupMetadata);

			subQuery.where(financialApprovalRequestAuthorizationGroupMetadata.financialApprovalRequest.financialApprovalRequestId.eq(metadata.financialApprovalRequestId));
			subQuery.where(financialApprovalRequestAuthorizationGroupMetadata.financialApprovalAuthorizationGroup.financialApprovalAuthorizationGroupId.in(
					financialApprovalAuthorizationGroupIdCollection,
					false));

			query.where(subQuery.select(financialApprovalRequestAuthorizationGroupMetadata.financialApprovalRequestAuthorizationGroupId).exists());
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiFinancialApprovalRequestItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.financialApprovalRequestId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalRequestItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalRequestItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_ID,
				metadata.financialApprovalRequestId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.REQUEST_TYPE_NAME,
				metadata.requestTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_GROUPS,
				metadata.financialApprovalAuthorizationGroups);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.SUBJECT, metadata.subject);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalRequestId;
	}
}
