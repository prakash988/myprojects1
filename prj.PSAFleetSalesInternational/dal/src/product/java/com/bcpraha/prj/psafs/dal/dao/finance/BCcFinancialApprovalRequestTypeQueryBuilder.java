package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCcgdFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Request Type For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 16:39
 */
public class BCcFinancialApprovalRequestTypeQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalRequestTypeItemOTO> {

	private BCcgFinancialApprovalRequestTypeEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestTypeQueryBuilder}.
	 */
	public BCcFinancialApprovalRequestTypeQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("fartqb", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalRequestTypeEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalRequestTypeItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiFinancialApprovalRequestTypeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiFinancialApprovalRequestTypeItemOTO> aQuery,
			BCcDataId aFinancialApprovalRequestTypeId) {
		aQuery.where(metadata.financialApprovalRequestTypeId.eq(aFinancialApprovalRequestTypeId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalRequestTypeItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalRequestTypeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(2);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_ID,
				metadata.financialApprovalRequestTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_NAME,
				metadata.requestTypeName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalRequestTypeId;
	}
}
