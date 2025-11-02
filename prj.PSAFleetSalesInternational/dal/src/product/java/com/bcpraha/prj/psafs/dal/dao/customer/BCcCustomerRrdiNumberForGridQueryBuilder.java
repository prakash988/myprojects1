package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRrdiNumberForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberForGridQueryBuilder}
 * </p>
 * <p>
 * Description: customer rrdi number for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/26/2020 09:42 AM
 */
public class BCcCustomerRrdiNumberForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerRrdiNumberRelationItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId customerId;
	private BCcgCustomerRrdiNumberForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId identifier of the customer
	 */
	public BCcCustomerRrdiNumberForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aCustomerId) {
		marketMandantCondition = aMarketMandantCondition;
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("crnfgqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerRrdiNumberForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (customerId != null) {
			query.where(metadata.customerId.eq(customerId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerRrdiNumberId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerRrdiNumberRelationItemOTO> getResultTypeClass() {
		return BCcgdCustomerRrdiNumberRelationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(33);

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CUSTOMER_RRDI_NUMBER_ID,
				metadata.customerRrdiNumberId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ACTIVE, metadata.isActive);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_NUMBER, metadata.rrdiNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_NUMBER_SHARED, metadata.isRrdiNumberShared);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMMERCIAL_NAME, metadata.commercialName);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMPANY_NAME, metadata.companyName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.SHORT_NAME, metadata.shortName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.STREET, metadata.street);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LOCATION, metadata.location);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CITY, metadata.city);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.PROVINCE, metadata.province);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_CODE, metadata.countryCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_NAME, metadata.countryName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.EMAIL, metadata.email);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.PHONE, metadata.phone);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.FAX, metadata.fax);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ACTOR_TYPE_CODE, metadata.actorTypeCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_CREATED_AT, metadata.rrdiCreatedAt);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_TERMINATED_AT, metadata.rrdiTerminatedAt);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.DEACTIVATED_BY_USER_NAME,
				metadata.deactivatedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.DEACTIVATED_AT, metadata.deactivatedAt);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES, metadata.newCarsActivities);

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_SINCE,
				metadata.newCarsActivitiesValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_UNTIL,
				metadata.newCarsActivitiesValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_TERMINATED_AT,
				metadata.newCarsActivitiesTerminatedAt);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LANGUAGE_CODE, metadata.languageCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CONTACT_PERSON_NAME, metadata.contactPersonName);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.FISCAL_CODE, metadata.fiscalCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.SIREN_CODE, metadata.sirenCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.TAX_CODE, metadata.taxCode);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerRrdiNumberId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> aQuery) {
		aQuery.orderBy(metadata.customerRrdiNumberId.asc());
	}
}
