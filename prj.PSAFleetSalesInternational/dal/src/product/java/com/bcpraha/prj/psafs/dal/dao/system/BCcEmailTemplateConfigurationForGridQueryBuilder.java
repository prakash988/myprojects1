package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCcgdEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgEmailTemplateConfigurationForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Email Configuration Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 9:59
 */
public class BCcEmailTemplateConfigurationForGridQueryBuilder extends
		BCcQueryBuilder<BCiEmailTemplateConfigurationItemOTO> {

	private BCcgEmailTemplateConfigurationForGridEOMetadata metadata;
	private final BCiMarketCondition marketCondition;
	private final Collection<BCnEmailTemplateType> emailTemplateTypeCollection;

	/**
	 * Constructs {@link BCcEmailTemplateConfigurationForGridQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 * @param aEmailTemplateTypeCollection template type collections
	 */
	public BCcEmailTemplateConfigurationForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection) {
		marketCondition = aMarketCondition;
		emailTemplateTypeCollection = aEmailTemplateTypeCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("faecqb", aQueryBuilderAlias);
		metadata = new BCcgEmailTemplateConfigurationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiEmailTemplateConfigurationItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiEmailTemplateConfigurationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BooleanBuilder builder = new BooleanBuilder();
		builder.or(metadata.marketId.isNull());
		builder.or(BCsCommonDaoUtils.createMarketConditionPredicate(marketCondition, metadata.marketId));
		query.where(builder);

		if (emailTemplateTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.emailTemplateType, emailTemplateTypeCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiEmailTemplateConfigurationItemOTO> aQuery,
			BCcDataId aEmailTemplateConfigurationId) {
		aQuery.where(metadata.emailTemplateConfigurationId.eq(aEmailTemplateConfigurationId));
	}

	@Override
	protected Class<? extends BCiEmailTemplateConfigurationItemOTO> getResultTypeClass() {
		return BCcgdEmailTemplateConfigurationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.EMAIL_TEMPLATE_CONFIGURATION_ID,
				metadata.emailTemplateConfigurationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.EMAIL_TEMPLATE_TYPE,
				metadata.emailTemplateType);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.LANGUAGE_NAME,
				metadata.languageName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.SUBJECT,
				metadata.subject);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.BODY,
				metadata.body);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.emailTemplateConfigurationId;
	}
}
