package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCcgdFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalDocumentTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 14:02
 */
public class BCcFinancialApprovalDocumentTypeQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalDocumentTypeItemOTO> {

	private BCcgFinancialApprovalDocumentTypeEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentTypeQueryBuilder}.
	 */
	public BCcFinancialApprovalDocumentTypeQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("fadtqb", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalDocumentTypeEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalDocumentTypeItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiFinancialApprovalDocumentTypeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiFinancialApprovalDocumentTypeItemOTO> aQuery,
			BCcDataId aFinancialApprovalDocumentTypeId) {
		aQuery.where(metadata.financialApprovalDocumentTypeId.eq(aFinancialApprovalDocumentTypeId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalDocumentTypeItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalDocumentTypeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID,
				metadata.financialApprovalDocumentTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_NAME,
				metadata.documentTypeName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalDocumentTypeId;
	}

}
