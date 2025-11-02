package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgDocumentEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerDocumentQueryBuilder}
 * </p>
 * <p>
 * Description: customer document query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2020 11:17 AM
 */
public class BCcCustomerDocumentQueryBuilder extends BCcQueryBuilder<BCiCustomerDocumentItemOTO> {

	private final BCcDataId customerId;
	private final Boolean isInternal;

	private BCcgCustomerDocumentEOMetadata customerDocumentMetadata;
	private BCcgDocumentEOMetadata documentMetadata;

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aIsInternal is internal
	 */
	public BCcCustomerDocumentQueryBuilder(BCcDataId aCustomerId, Boolean aIsInternal) {
		customerId = aCustomerId;
		isInternal = aIsInternal;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("cdqb", aQueryBuilderAlias);
		customerDocumentMetadata = new BCcgCustomerDocumentEOMetadata(entityAlias);

		String documentAlias = resolveEntityAlias("d", aQueryBuilderAlias);
		documentMetadata = new BCcgDocumentEOMetadata(documentAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerDocumentItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerDocumentItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(customerDocumentMetadata);

		query.leftJoin(customerDocumentMetadata.document, documentMetadata);
		query.where(customerDocumentMetadata.customer.customerId.eq(customerId));

		if (isInternal != null) {
			query.where(customerDocumentMetadata.isInternal.eq(isInternal));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerDocumentItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(customerDocumentMetadata.customerDocumentId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerDocumentItemOTO> getResultTypeClass() {
		return BCcgdCustomerDocumentItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID,
				customerDocumentMetadata.customerDocumentId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD, customerDocumentMetadata.keyword);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DESCRIPTION, customerDocumentMetadata.description);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.IS_INTERNAL, customerDocumentMetadata.isInternal);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_ID, documentMetadata.documentId);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_NAME, documentMetadata.documentName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return customerDocumentMetadata.customerDocumentId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerDocumentItemOTO> aQuery) {
		aQuery.orderBy(customerDocumentMetadata.keyword.asc());
		aQuery.orderBy(customerDocumentMetadata.description.asc());
		aQuery.orderBy(customerDocumentMetadata.customerDocumentId.asc());
	}

}
