package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Customer payment term for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.03.2023 14:23
 */
public class BCcCustomerPaymentTermForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerPaymentTermFlatItemOTO> {

	private BCcgCustomerPaymentTermForGridEOMetadata metadata;
	private BCcgCustomerPaymentTermEOMetadata customerPaymentTermMetadata;
	private BCcgCustomerPaymentTermApprovalEOMetadata customerPaymentTermApprovalMetadata;

	private StringExpression paymentTermLeadTimeTypeName;

	private final BCcDataId customerId;

	/**
	 * @param aCustomerId the customer id
	 */
	public BCcCustomerPaymentTermForGridQueryBuilder(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("cptfg", aQueryBuilderAlias);
		metadata = new BCcgCustomerPaymentTermForGridEOMetadata(entityAlias);
		customerPaymentTermMetadata = BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm;
		customerPaymentTermApprovalMetadata = BCcgCustomerPaymentTermApprovalEOMetadata.customerPaymentTermApproval;
	}

	@Override
	protected HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		if (customerId != null) {
			query.where(metadata.customerId.eq(customerId));
		}

		/* HPTASK simon.kohout 23.03.2023 11:38 temp  */
		query.leftJoin(customerPaymentTermMetadata).on(customerPaymentTermMetadata.customerPaymentTermId.eq(metadata.customerPaymentTermId));
		BCcgCustomerPaymentTermApprovalItemEOMetadata customerPaymentTermApprovalItemMetadata = BCcgCustomerPaymentTermApprovalItemEOMetadata.customerPaymentTermApprovalItem;
		query.leftJoin(customerPaymentTermApprovalItemMetadata).on(metadata.customerPaymentTermId.eq(customerPaymentTermApprovalItemMetadata.customerPaymentTerm.customerPaymentTermId));
		query.leftJoin(customerPaymentTermApprovalItemMetadata.customerPaymentTermApproval, customerPaymentTermApprovalMetadata);

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.paymentTermLeadTimeTypeResourceKeyId,
				"qb3",
				metadata.paymentTermLeadTimeTypeName);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> aQuery, BCcDataId aDataId) {
		aQuery.where(metadata.customerPaymentTermId.eq(aDataId));
	}

	@Override
	protected Class<? extends BCiCustomerPaymentTermFlatItemOTO> getResultTypeClass() {
		return BCcgdCustomerPaymentTermFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_ID,
				metadata.customerPaymentTermId);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CUSTOMER_VAT_IDENT,
				metadata.customerVatIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);

		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.LEAD_TIME_IN_DAYS,
				metadata.leadTimeInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.STATE,
				metadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.DEFAULT_PAYMENT_TERM_LEAD_TYPE, metadata.isDefault);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CHANGE_DATE,
				customerPaymentTermMetadata.changeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_ID,
				customerPaymentTermApprovalMetadata.customerPaymentTermApprovalId);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerPaymentTermId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.customerPaymentTermId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(metadata.paymentTermLeadTimeTypeId));

		return filterFieldBuilderMap;
	}
}
