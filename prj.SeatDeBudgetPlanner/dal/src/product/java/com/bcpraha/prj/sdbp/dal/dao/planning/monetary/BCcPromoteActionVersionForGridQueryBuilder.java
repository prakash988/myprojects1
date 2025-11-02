package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCcgdPromoteActionVersionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionVersionItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSectionApprovalEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionVersionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionVersionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: promote action version for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/25/2020 4:48 AM
 */
public class BCcPromoteActionVersionForGridQueryBuilder
		extends BCcQueryBuilder<BCiPromoteActionVersionItemOTO> {

	private final BCcDataId[] promoteActionTypeIds;
	private BCcgPromoteActionVersionForGridEOMetadata metadata;

	/**
	 * @param aPromoteActionTypeIds promote action types
	 */
	public BCcPromoteActionVersionForGridQueryBuilder(BCcDataId[] aPromoteActionTypeIds) {
		promoteActionTypeIds = aPromoteActionTypeIds;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("pavfg", aQueryBuilderAlias);
		metadata = new BCcgPromoteActionVersionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPromoteActionVersionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiPromoteActionVersionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (promoteActionTypeIds != null) {
			query.where(metadata.promoteActionTypeId.in(promoteActionTypeIds, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPromoteActionVersionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.promoteActionVersionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPromoteActionVersionItemOTO> getResultTypeClass() {
		return BCcgdPromoteActionVersionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(25);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_ID,
				metadata.promoteActionVersionId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_ID,
				metadata.promoteActionId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_CODE,
				metadata.promoteActionCode
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_NAME,
				metadata.promoteActionName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.YEAR,
				metadata.year
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_TYPE_ID,
				metadata.promoteActionTypeId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_TYPE_GROUP_NAME,
				metadata.promoteActionTypeGroupName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_TYPE_NAME,
				metadata.promoteActionTypeName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.DATA_SOURCE_TYPE,
				metadata.dataSourceType
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.SALES_TYPE,
				metadata.salesType
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VERSION_NUMBER,
				metadata.versionNumber
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VALID_SINCE,
				metadata.validSince
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
				metadata.promoteActionVersionState
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CAR_MODEL_CODES,
				metadata.carModelCodes
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CUSTOMER_CATEGORY_CODES,
				metadata.customerCategoryCodes
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.EXTERNAL_ACTION_NAMES,
				metadata.externalActionNames
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PLANNED_AMOUNT,
				metadata.plannedAmount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PLANNED_BUDGET,
				metadata.plannedBudget
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_SECTION_STATE,
				metadata.budgetSectionState
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_APPROVED_BY_USER_ROLES,
				metadata.budgetApprovedByUserRoles
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_APPROVAL_PENDING_BY_USER_ROLES,
				metadata.budgetApprovalPendingByUserRoles
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_SECTION_STATE,
				metadata.tocSectionState
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVED_BY_USER_ROLES,
				metadata.tocApprovedByUserRoles
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVAL_PENDING_BY_USER_ROLES,
				metadata.tocApprovalPendingByUserRoles
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CREATED_AT,
				metadata.createdAt
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CHANGED_AT,
				metadata.changedAt
		);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.promoteActionVersionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPromoteActionVersionItemOTO> aQuery) {
		aQuery.orderBy(metadata.promoteActionVersionId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				metadata.customerCategoryCodes,
				new BCcPromoteActionCustomerCategoryCodesFieldBuilder(metadata.promoteActionVersionId));
		filterFieldBuilderMap.put(metadata.carModelCodes, new BCcPromoteActionCarModelCodesFieldBuilder(metadata.promoteActionVersionId));

		filterFieldBuilderMap.put(
				metadata.budgetApprovedByUserRoles,
				new BCcUserRoleApprovalFieldBuilder(
						metadata,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET));
		filterFieldBuilderMap.put(
				metadata.budgetApprovalPendingByUserRoles,
				new BCcUserRoleApprovalFieldBuilder(
						metadata,
						BCnPromoteActionApprovalState.PENDING,
						BCnPromoteActionSectionType.BUDGET));

		filterFieldBuilderMap.put(
				metadata.tocApprovedByUserRoles,
				new BCcUserRoleApprovalFieldBuilder(
						metadata,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC));
		filterFieldBuilderMap.put(
				metadata.tocApprovalPendingByUserRoles,
				new BCcUserRoleApprovalFieldBuilder(
						metadata,
						BCnPromoteActionApprovalState.PENDING,
						BCnPromoteActionSectionType.TOC));

		return filterFieldBuilderMap;
	}

	private static final class BCcUserRoleApprovalFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

		private final BCcgPromoteActionVersionForGridEOMetadata metadata;
		private final BCnPromoteActionApprovalState approvalState;
		private final BCnPromoteActionSectionType sectionType;

		/**
		 * @param aMetadata metadata
		 * @param aApprovalState approval state
		 * @param aSectionType section type
		 */
		private BCcUserRoleApprovalFieldBuilder(
				BCcgPromoteActionVersionForGridEOMetadata aMetadata,
				BCnPromoteActionApprovalState aApprovalState,
				BCnPromoteActionSectionType aSectionType) {
			metadata = aMetadata;
			approvalState = aApprovalState;
			sectionType = aSectionType;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
			}

			Object value = aRightValue.getValue();
			if (value == null) {
				return null;
			}

			if (!(value instanceof BCnUserRole)) {
				throw new IllegalArgumentException("Filter supports only BCnUserRole!");
			}

			BCnUserRole userRole = (BCnUserRole) value;

			BCcgPromoteActionSectionApprovalEOMetadata promoteActionSectionApprovalMetadata = BCcgPromoteActionSectionApprovalEOMetadata.promoteActionSectionApproval;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(promoteActionSectionApprovalMetadata);
			subQuery.select(promoteActionSectionApprovalMetadata.promoteActionSectionApprovalId);

			subQuery.where(promoteActionSectionApprovalMetadata.promoteActionSection.promoteActionVersion.promoteActionVersionId.eq(metadata.promoteActionVersionId));
			subQuery.where(promoteActionSectionApprovalMetadata.userRoleDefinition.userRole.eq(userRole));
			subQuery.where(promoteActionSectionApprovalMetadata.approvalState.eq(approvalState));
			subQuery.where(promoteActionSectionApprovalMetadata.promoteActionSection.promoteActionSectionType.eq(sectionType));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}

	}
}
