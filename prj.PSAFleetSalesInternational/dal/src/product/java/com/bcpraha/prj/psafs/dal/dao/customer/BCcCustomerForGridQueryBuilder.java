package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.filter.BCsQueryDslFilterExpressionUtils;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerForGridQueryBuilder}
 * </p>
 * <p>
 * Description: customer for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2020 10:00 AM
 */
public class BCcCustomerForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerItemOTO> {

	private final BCiMarketCondition marketCondition;
	private final BCnCustomerCareType customerCareType;
	private final BCiCustomerProtocolCondition customerProtocolCondition;

	private final Expression<String> responsibleZoneManagerUserNameExpression;
	private final Expression<String> salesAreaNameExpression;

	private BCcgCustomerForGridEOMetadata metadata;

	private StringExpression paymentTermLeadTimeTypeName;

	/**
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType customer care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 */
	public BCcCustomerForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition) {
		marketCondition = aMarketCondition;
		customerCareType = aCustomerCareType;
		customerProtocolCondition = aCustomerProtocolCondition;

		responsibleZoneManagerUserNameExpression = Expressions.asString(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME);
		salesAreaNameExpression = Expressions.asString(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME);

	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cfgqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.marketId);
		BCsCustomerDaoUtils.appendCustomerProtocolCondition(query, customerProtocolCondition, metadata.customerId, "qb");

		if (customerCareType != null) {
			query.where(metadata.customerCareType.eq(customerCareType));
		}

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.paymentTermLeadTimeTypeResourceKeyId,
				"qb3",
				metadata.paymentTermLeadTimeTypeName);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerItemOTO> getResultTypeClass() {
		return BCcgdCustomerItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(38);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CODE, metadata.customerCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, metadata.customerNationalIdent);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_VAT_IDENT, metadata.customerVatIdent);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_LEGAL_NAME, metadata.customerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DUNS_NUMBER, metadata.dunsNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RRDI_NUMBERS, metadata.customerRrdiNumbers);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET, metadata.street);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER, metadata.streetNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY, metadata.city);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CARE_TYPE, metadata.customerCareType);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_KAM_USER_NAME, metadata.responsibleKamUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME, responsibleZoneManagerUserNameExpression);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_DISTRICT_NAME, metadata.kamDistrictNameName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME, salesAreaNameExpression);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE, metadata.customerType);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LEASER, metadata.isLeaser);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_BUSINESS_TYPE_NAME, metadata.customerBusinessTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE, metadata.isDirectCustomerCare);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, metadata.customerClassificationName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE, metadata.customerRelationType);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_ID, metadata.masterCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_LEGAL_NAME, metadata.masterCustomerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_RRDI_NUMBERS, metadata.masterCustomerRrdiNumbers);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS,
				metadata.paymentTermLeadTimeInDays);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.TOTAL_ANNUAL_DEMAND, metadata.totalAnnualDemand);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_ANNUAL_DEMAND, metadata.peugeotAnnualDemand);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_ANNUAL_DEMAND, metadata.citroenAnnualDemand);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_ANNUAL_DEMAND, metadata.dsAnnualDemand);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_ANNUAL_DEMAND, metadata.opelAnnualDemand);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CAR_COUNT, metadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_PROTOCOL_REMAINING_DAYS,
				metadata.peugeotProtocolRemainingDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_PROTOCOL_REMAINING_DAYS,
				metadata.citroenProtocolRemainingDays);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_PROTOCOL_REMAINING_DAYS, metadata.dsProtocolRemainingDays);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_PROTOCOL_REMAINING_DAYS, metadata.opelProtocolRemainingDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VAUXHALL_PROTOCOL_REMAINING_DAYS,
				metadata.vauxhallProtocolRemainingDays);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerItemOTO> aQuery) {
		aQuery.orderBy(metadata.customerLegalName.asc());
		aQuery.orderBy(metadata.customerId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				metadata.customerRrdiNumbers,
				new BCcCustomerRrdiNumberFilterFieldBuilder(metadata.customerId));
		filterFieldBuilderMap.put(
				metadata.masterCustomerRrdiNumbers,
				new BCcCustomerRrdiNumberFilterFieldBuilder(metadata.masterCustomerId));

		filterFieldBuilderMap.put(
				responsibleZoneManagerUserNameExpression,
				new BCcResponsibleZoneManagerNamesFieldBuilder(metadata.customerId));
		filterFieldBuilderMap.put(
				salesAreaNameExpression,
				new BCcSalesAreaNamesFieldBuilder(metadata.customerId));
		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(metadata.paymentTermLeadTimeTypeId));

		return filterFieldBuilderMap;
	}

	private static final class BCcResponsibleZoneManagerNamesFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

		private final BCcgDataIdMetadata customerIdMetadata;

		/**
		 * @param aCustomerIdMetadata customer id metadata
		 */
		private BCcResponsibleZoneManagerNamesFieldBuilder(BCcgDataIdMetadata aCustomerIdMetadata) {
			customerIdMetadata = aCustomerIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			String value = aRightValue.getValue();

			BCcgCustomerSalesAreaEOMetadata metadata = BCcgCustomerSalesAreaEOMetadata.customerSalesArea;
			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			ComparableExpression<BCcDataId> finalSalesAreaIdExpression = new Coalesce<BCcDataId>(
					metadata.preferredSalesArea.salesAreaId,
					metadata.salesArea.salesAreaId).getValue();
			subQuery.leftJoin(salesAreaMetadata).on(finalSalesAreaIdExpression.eq(salesAreaMetadata.salesAreaId));
			subQuery.leftJoin(salesAreaMetadata.responsibleUser, userMetadata);

			subQuery.select(metadata.customerSalesAreaId);

			if (BCnComparisonOperator.STARTS_WITH.equals(aComparisonOperator)) {
				BooleanBuilder booleanBuilder = new BooleanBuilder();

				if (aIsCaseInsensitive) {
					booleanBuilder.or(BCsQueryDslFilterExpressionUtils.startsWithIgnoreCase(userMetadata.firstName, value));
					booleanBuilder.or(BCsQueryDslFilterExpressionUtils.startsWithIgnoreCase(userMetadata.lastName, value));
				}
				else {
					booleanBuilder.or(BCsQueryDslFilterExpressionUtils.startsWith(userMetadata.firstName, value));
					booleanBuilder.or(BCsQueryDslFilterExpressionUtils.startsWith(userMetadata.lastName, value));
				}
				subQuery.where(booleanBuilder);
			}
			else if (BCnComparisonOperator.ENDS_WITH.equals(aComparisonOperator)) {
				if (aIsCaseInsensitive) {
					subQuery.where(userMetadata.firstName.endsWithIgnoreCase(value).or(userMetadata.lastName.endsWithIgnoreCase(value)));
				}
				else {
					subQuery.where(userMetadata.firstName.endsWith(value).or(userMetadata.lastName.endsWith(value)));
				}
			}
			else if (BCnComparisonOperator.CONTAINS.equals(aComparisonOperator)) {
				if (aIsCaseInsensitive) {
					subQuery.where(userMetadata.firstName.containsIgnoreCase(value).or(userMetadata.lastName.containsIgnoreCase(value)));
				}
				else {
					subQuery.where(userMetadata.firstName.contains(value).or(userMetadata.lastName.contains(value)));
				}
			}
			else if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				if (aIsCaseInsensitive) {
					subQuery.where(userMetadata.firstName.equalsIgnoreCase(value).or(userMetadata.lastName.equalsIgnoreCase(value)));
				}
				else {
					subQuery.where(userMetadata.firstName.eq(value).or(userMetadata.lastName.eq(value)));
				}
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				subQuery.where(salesAreaMetadata.responsibleUser.isNull());
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			subQuery.where(metadata.customer.customerId.eq(customerIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}

	private static final class BCcSalesAreaNamesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

		private final BCcgDataIdMetadata customerIdMetadata;

		/**
		 * @param aCustomerIdMetadata customer id metadata
		 */
		private BCcSalesAreaNamesFieldBuilder(BCcgDataIdMetadata aCustomerIdMetadata) {
			customerIdMetadata = aCustomerIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			String value = aRightValue.getValue();

			BCcgCustomerSalesAreaEOMetadata metadata = BCcgCustomerSalesAreaEOMetadata.customerSalesArea;
			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			ComparableExpression<BCcDataId> finalSalesAreaIdExpression = new Coalesce<BCcDataId>(
					metadata.preferredSalesArea.salesAreaId,
					metadata.salesArea.salesAreaId).getValue();
			subQuery.leftJoin(salesAreaMetadata).on(finalSalesAreaIdExpression.eq(salesAreaMetadata.salesAreaId));

			subQuery.select(metadata.customerSalesAreaId);

			Predicate predicate = BCsCommonDaoUtils.createComparisonPredicate(
					salesAreaMetadata.salesAreaName,
					value,
					aComparisonOperator,
					aIsCaseInsensitive);

			subQuery.where(predicate);
			subQuery.where(metadata.customer.customerId.eq(customerIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}

}
