package com.bcpraha.prj.sdbp.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCcgdEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.common.BCnQueryBuilderTransactionMode;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder}
 * </p>
 * <p>
 * Description: Effective customer category structure transaction item query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2023 14:46
 */
public class BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder
		extends BCcQueryBuilder<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> {

	private final BCcDataId customerCategoryStructureId;
	private final BCcDataId customerCategoryId;
	private final BCcDataId parentCustomerCategoryId;
	private final boolean parentCustomerCategoryFilterEnabled;
	private final BCnQueryBuilderTransactionMode queryBuilderMode;
	private final Boolean isCustomerCategoryChannel;

	private BCcgEffectiveCustomerCategoryStructureEOMetadata metadata;
	private BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata transactionMetadata;
	//private BCcgCustomerCategoryStructureItemEOMetadata customerCategoryStructureItemMetadata;

	/**
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryId customer category id
	 * @param aIsCustomerCategoryChannel is customer category channel
	 * @param aParentCustomerCategoryId parent customer category id
	 * @param aParentCustomerCategoryFilterEnabled if true the null value of aParentCustomerCategoryId is used to identify tree top level
	 * @param aQueryBuilderMode query builder mode
	 */
	public BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			Boolean aIsCustomerCategoryChannel,
			BCcDataId aParentCustomerCategoryId,
			boolean aParentCustomerCategoryFilterEnabled,
			BCnQueryBuilderTransactionMode aQueryBuilderMode) {
		customerCategoryStructureId = aCustomerCategoryStructureId;
		customerCategoryId = aCustomerCategoryId;
		isCustomerCategoryChannel = aIsCustomerCategoryChannel;
		parentCustomerCategoryId = aParentCustomerCategoryId;
		parentCustomerCategoryFilterEnabled = aParentCustomerCategoryFilterEnabled;
		queryBuilderMode = aQueryBuilderMode;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("efccs", aQueryBuilderAlias);
		metadata = new BCcgEffectiveCustomerCategoryStructureEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (aTransactionId == null) {
			if (!BCnQueryBuilderTransactionMode.NO_TRANSACTION.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			if (customerCategoryId != null) {
				query.where(metadata.customerCategoryId.eq(customerCategoryId));
			}
			if (customerCategoryStructureId != null) {
				query.where(metadata.customerCategoryStructureId.eq(customerCategoryStructureId));
			}
			else {
				query.where(metadata.customerCategoryStructureId.isNull());
			}

			if (isCustomerCategoryChannel != null) {
				query.where(metadata.isChannel.eq(isCustomerCategoryChannel));
			}

			if (parentCustomerCategoryFilterEnabled) {
				if (parentCustomerCategoryId != null) {
					query.where(metadata.parentCustomerCategoryId.eq(parentCustomerCategoryId));
				}
				else {
					query.where(metadata.parentCustomerCategoryId.isNull());
				}
			}
			else if (parentCustomerCategoryId != null) {
				throw new IllegalArgumentException("Parent customer category cannot be null!");
			}

		}
		else {
			if (!BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)
					&& !BCnQueryBuilderTransactionMode.NEW_RECORDS.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			transactionMetadata = BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata.effectiveCustomerCategoryStructureTransaction;
			if (BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)) {
				query.leftJoin(transactionMetadata)
						.on(metadata.customerCategoryStructureItemId.eq(transactionMetadata.customerCategoryStructureItemId)
								.and(transactionMetadata.transactionId.eq(aTransactionId)));

			}
			else { // queryBuilderMode == NEW_RECORDS
				query.rightJoin(transactionMetadata).on(transactionMetadata.transactionId.eq(aTransactionId).and(metadata.isNull()));
				query.where(transactionMetadata.customerCategoryStructureItemId.isNull());
			}

			BooleanBuilder transactionBooleanBuilder = new BooleanBuilder();

			transactionBooleanBuilder.or(transactionMetadata.isNull());
			transactionBooleanBuilder.orAllOf(
					transactionMetadata.transactionId.eq(aTransactionId),
					transactionMetadata.isDeleted.eq(false));
			query.where(transactionBooleanBuilder);

			ComparableExpression<BCcDataId> customerCategoryIdExpression = new Coalesce<BCcDataId>(
					transactionMetadata.customerCategoryId,
					metadata.customerCategoryId).getValue();

			if (customerCategoryId != null) {
				query.where(customerCategoryIdExpression.eq(customerCategoryId));
			}

			if (isCustomerCategoryChannel != null) {
				ComparableExpression<Boolean> channelExpression = new Coalesce<Boolean>(
						transactionMetadata.isChannel,
						metadata.isChannel).getValue();

				query.where(channelExpression.eq(isCustomerCategoryChannel));
			}

			ComparableExpression<BCcDataId> customerCategoryStructureIdExpression = new Coalesce<BCcDataId>(
					transactionMetadata.customerCategoryStructureId,
					metadata.customerCategoryStructureId).getValue();
			if (customerCategoryStructureId != null) {
				query.where(customerCategoryStructureIdExpression.eq(customerCategoryStructureId));
			}
			else {
				query.where(customerCategoryStructureIdExpression.isNull());
			}

			if (parentCustomerCategoryFilterEnabled) {
				ComparableExpression<BCcDataId> parentCustomerCategoryIdExpression = new CaseBuilder()
						.when(transactionMetadata.isNotNull())
						.then(transactionMetadata.parentCustomerCategoryId)
						.otherwise(metadata.parentCustomerCategoryId);

				if (parentCustomerCategoryId != null) {
					query.where(parentCustomerCategoryIdExpression.eq(parentCustomerCategoryId));
				}
				else {
					query.where(parentCustomerCategoryIdExpression.isNull());
				}
			}
			else if (parentCustomerCategoryId != null) {
				throw new IllegalArgumentException("Parent customer category cannot be null!");
			}

		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> aQuery,
			BCcDataId aBCcDataId) {
		throw new IllegalStateException(
				"Given the full join on two tables, single item predicate is handled in the constructor and createQuery method.");
	}

	@Override
	protected Class<? extends BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> getResultTypeClass() {
		return BCcgdEffectiveCustomerCategoryStructureTransactionalItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_ITEM_ID,
				metadata.customerCategoryStructureItemId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_ITEM_TRANSACTION_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryStructureItemTransactionId,
						BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryId,
						metadata.customerCategoryId));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_CODE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryCode,
						metadata.customerCategoryCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryName,
						metadata.customerCategoryName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CHANNEL,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.isChannel,
						metadata.isChannel));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.INCENTIVE_TYPE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.incentiveType,
						metadata.incentiveType));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.ACTIVE,
				createValueExpression(
						aTransactionalMetadata -> new Coalesce<Boolean>(
								aTransactionalMetadata.isActive,
								Expressions.asBoolean(false))
								.getValue(),
						metadata.active));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.PARENT_CUSTOMER_CATEGORY_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.parentCustomerCategoryId,
						metadata.parentCustomerCategoryId));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.PARENT_CUSTOMER_CATEGORY_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.parentCustomerCategoryName,
						metadata.parentCustomerCategoryName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.PARENT_CUSTOMER_CATEGORY_CODE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.parentCustomerCategoryCode,
						metadata.parentCustomerCategoryCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.SORT_ORDER,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.sortOrder,
						metadata.sortOrder));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.DESCRIPTION,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.description,
						metadata.description));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.DEMO_CAR_CUSTOMER_CATEGORY,
				createValueExpression(
						aTransactionalMetadata -> new Coalesce<Boolean>(
								aTransactionalMetadata.isDemoCarCustomerCategory,
								Expressions.asBoolean(false))
								.getValue(),
						metadata.isDemoCarCustomerCategory));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.VALID_SINCE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.validSince,
						metadata.validSince));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.VALID_UNTIL,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.validUntil,
						metadata.validUntil));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CLUSTER_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerClusterId,
						metadata.customerClusterId));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CLUSTER_CODE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerClusterCode,
						metadata.customerClusterCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CLUSTER_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerClusterName,
						metadata.customerClusterName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CREATED_BY_USER_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.createdByUserName,
						metadata.createdByUserName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CREATED_AT,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.createdAt,
						metadata.createdAt));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CHANGED_BY_USER_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.changedByUserName,
						metadata.changedByUserName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CHANGED_AT,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.changedAt,
						metadata.changedAt));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_KPI_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryKpiId,
						metadata.customerCategoryKpiId));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.CUSTOMER_CATEGORY_KPI_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.customerCategoryKpiName,
						metadata.customerCategoryKpiName));

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.customerCategoryId;
	}

	private <T> Expression<T> createValueExpression(
			Function<BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata, Expression<T>> aTransactionValueExpressionResolver,
			Expression<T> aExpression) {

		if (transactionMetadata == null) {
			return aExpression;
		}

		Expression<T> transactionValueExpression = aTransactionValueExpressionResolver.apply(transactionMetadata);
		return new CaseBuilder()
				.when(transactionMetadata.isNotNull())
				.then(transactionValueExpression)
				.otherwise(aExpression);

	}

	/**
	 * @return default sort (should be same as default order)
	 */
	public static BCiGridConfigSortITO getDefaultSort() {
		BCcgdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
		sortITO.setName(BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.SORT_ORDER);
		sortITO.setType(BCnSortType.ASC);
		return sortITO;
	}
}
