package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCcgdFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalEmailNotificationForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 17:02
 */
public class BCcFinancialApprovalEmailNotificationForGridQueryBuilder extends BCcQueryBuilder<BCiFinancialApprovalEmailNotificationItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgFinancialApprovalEmailNotificationForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcFinancialApprovalEmailNotificationForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("faenqb", aQueryBuilderAlias);
		metadata = new BCcgFinancialApprovalEmailNotificationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiFinancialApprovalEmailNotificationItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiFinancialApprovalEmailNotificationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BooleanBuilder builder = new BooleanBuilder();
		builder.or(metadata.marketId.isNull());
    builder.or(BCsCommonDaoUtils.createMarketConditionPredicate(marketMandantCondition, metadata.marketId));

		query.where(builder);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiFinancialApprovalEmailNotificationItemOTO> aQuery,
			BCcDataId aFinancialApprovalEmailNotificationId) {
		aQuery.where(metadata.financialApprovalEmailNotificationId.eq(aFinancialApprovalEmailNotificationId));
	}

	@Override
	protected Class<? extends BCiFinancialApprovalEmailNotificationItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalEmailNotificationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID,
				metadata.financialApprovalEmailNotificationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
				metadata.authorizationGroupName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.MANDANT_NAME,
				metadata.mandantCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CUSTOMER_CATEGORY_NAME,
				metadata.customerCategoryName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CAR_SEGMENT_NAME,
				metadata.carSegmentName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.BUYBACK,
				metadata.buyback);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.F2M,
				metadata.f2m);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CONFIDENTIAL,
				metadata.confidential);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.EMAIL,
				metadata.email);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.COMMENT,
				metadata.comment);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.financialApprovalEmailNotificationId;
	}
}
