package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCcgdFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTooltipForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipQueryBuilder}
 * </p>
 * <p>
 * Description: financial approval tooltip quetu builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.10.2022 16:24
 */
public class BCcFinancialApprovalTooltipQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalTooltipItemOTO> {

	private BCcgFinancialApprovalTooltipForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalTooltipQueryBuilder}.
	 */
	public BCcFinancialApprovalTooltipQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("fatfgqb", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalTooltipForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalTooltipItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiFinancialApprovalTooltipItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiFinancialApprovalTooltipItemOTO> aQuery,
			BCcDataId aFinancialApprovalTooltipId) {
		aQuery.where(metadata.financialApprovalTooltipId.eq(aFinancialApprovalTooltipId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalTooltipItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalTooltipItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(2);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.FINANCIAL_APPROVAL_TOOLTIP_ID,
				metadata.financialApprovalTooltipId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.FINANCIAL_APPROVAL_FIELD_TYPE,
				metadata.financialApprovalFieldType);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.TOOLTIP,
				metadata.tooltip);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalTooltipId;
	}
}
