package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerPersonQueryBuilder}
 * </p>
 * <p>
 * Description: customer person query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2020 12:54 PM
 */
public class BCcCustomerPersonQueryBuilder extends BCcQueryBuilder<BCiCustomerPersonItemOTO> {

	private final BCcDataId customerId;

	private BCcgCustomerPersonForGridEOMetadata metadata;

	/**
	 * @param aCustomerId identifier of the customer
	 */
	public BCcCustomerPersonQueryBuilder(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cpfgqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerPersonForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerPersonItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerPersonItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		query.where(metadata.customer.customerId.eq(customerId));
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerPersonItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerPersonId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerPersonItemOTO> getResultTypeClass() {
		return BCcgdCustomerPersonItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(17);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CUSTOMER_PERSON_ID, metadata.customerPersonId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_MAIN, metadata.isMain);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_DRIVER, metadata.isDriver);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SECRETARY_NAME, metadata.secretaryName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.JOB_NAME, metadata.jobName);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION, metadata.salutationName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.FIRST_NAME, metadata.firstName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.LAST_NAME, metadata.lastName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET, metadata.street);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET_NUMBER, metadata.streetNumber);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY, metadata.city);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.BUSINESS_PHONE, metadata.businessPhone);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.PRIVATE_PHONE, metadata.privatePhone);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.MOBILE, metadata.mobile);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.EMAIL, metadata.email);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerPersonId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerPersonItemOTO> aQuery) {
		aQuery.orderBy(metadata.lastName.asc());
		aQuery.orderBy(metadata.firstName.asc());
		aQuery.orderBy(metadata.customerPersonId.asc());
	}

}
