package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCcgdEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgEmailNotificationConfigurationForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Email Notification Configuration Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/9/2023 12:30 PM
 */
public class BCcEmailNotificationConfigurationForGridQueryBuilder extends BCcQueryBuilder<BCiEmailNotificationConfigurationItemOTO> {

	private BCcgEmailNotificationConfigurationForGridEOMetadata metadata;

	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcEmailNotificationConfigurationForGridQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcEmailNotificationConfigurationForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("encfgqb", aQueryBuilderAlias);
		metadata = new BCcgEmailNotificationConfigurationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiEmailNotificationConfigurationItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiEmailNotificationConfigurationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(BCsCommonDaoUtils.createMarketConditionPredicate(marketCondition, metadata.marketId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiEmailNotificationConfigurationItemOTO> aBCiEmailNotificationConfigurationItemOTOHibernateQuery,
			BCcDataId aBCcDataId) {
		aBCiEmailNotificationConfigurationItemOTOHibernateQuery.where(metadata.emailNotificationConfigurationId.eq(aBCcDataId));
	}

	@Override
	protected Class<? extends BCiEmailNotificationConfigurationItemOTO> getResultTypeClass() {
		return BCcgdEmailNotificationConfigurationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.EMAIL_NOTIFICATION_CONFIGURATION_ID,
				metadata.emailNotificationConfigurationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.USER_NAME,
				metadata.userName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.EMAIL,
				metadata.email);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_EXPIRATION,
				metadata.isCustomerPaymentTermExpiration);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_INVALID_VAT,
				metadata.isCustomerPaymentTermInvalidVat);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION,
				metadata.isCustomerPaymentTermApprovalCreation);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION,
				metadata.isCustomerPaymentTermApprovalCancellation);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.emailNotificationConfigurationId;
	}
}
