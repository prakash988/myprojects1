package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCcgdExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalIncentiveActionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: External incentive action for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/24/2020 10:45 AM
 */
public class BCcExternalIncentiveActionForGridQueryBuilder extends BCcQueryBuilder<BCiExternalIncentiveActionItemOTO> {

	private final BCcDataId promoteActionId;
	private BCcgExternalIncentiveActionForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcExternalIncentiveActionForGridQueryBuilder }
	 *
	 * @param aPromoteActionId the promote action identifier
	 */
	public BCcExternalIncentiveActionForGridQueryBuilder(BCcDataId aPromoteActionId) {
		this.promoteActionId = aPromoteActionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("eiafgcb", aQueryBuilderAlias);
		metadata = new BCcgExternalIncentiveActionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiExternalIncentiveActionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiExternalIncentiveActionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (promoteActionId != null) {
			query.where(metadata.promoteActionId.eq(promoteActionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiExternalIncentiveActionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.externalIncentiveActionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiExternalIncentiveActionItemOTO> getResultTypeClass() {
		return BCcgdExternalIncentiveActionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(17);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.EXTERNAL_INCENTIVE_ACTION_ID,
				metadata.externalIncentiveActionId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.YEAR,
				metadata.year
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_CODE,
				metadata.actionCode
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_NAME,
				metadata.actionName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.VALID_SINCE,
				metadata.validSince
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_STATE,
				metadata.externalIncentiveActionState
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACCOUNT_NAME,
				metadata.accountName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BUDGET_NAME,
				metadata.budgetName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.NEW_APPLICATION_COUNT,
				metadata.newApplicationCount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.NEW_APPLICATION_AMOUNT,
				metadata.newApplicationAmount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.EXPORTED_APPLICATION_COUNT,
				metadata.exportedApplicationCount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.EXPORTED_APPLICATION_AMOUNT,
				metadata.exportedApplicationAmount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BOOKED_APPLICATION_COUNT,
				metadata.bookedApplicationCount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BOOKED_APPLICATION_AMOUNT,
				metadata.bookedApplicationAmount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.DECLINED_APPLICATION_COUNT,
				metadata.declinedApplicationCount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.DECLINED_APPLICATION_AMOUNT,
				metadata.declinedApplicationAmount
		);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.externalIncentiveActionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiExternalIncentiveActionItemOTO> aQuery) {
		aQuery.orderBy(metadata.externalIncentiveActionId.asc());
	}

	/**
	 * @return metadata for the queried EO
	 */
	public BCcgExternalIncentiveActionForGridEOMetadata getMetadata() {
		return metadata;
	}
}
