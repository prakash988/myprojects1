package com.bcpraha.prj.sdbp.dal.dao.planning.parameter;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCcgdCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterForGridQueryBuilder}
 * </p>
 * <p>
 * Description: correction planning parameter for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/19/2021 2:06 PM
 */
public class BCcCorrectionPlanningParameterForGridQueryBuilder extends BCcQueryBuilder<BCiCorrectionPlanningParameterItemOTO> {

	private BCcgCorrectionPlanningParameterForGridEOMetadata metadata;

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("cppfg", aQueryBuilderAlias);
		metadata = new BCcgCorrectionPlanningParameterForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCorrectionPlanningParameterItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCorrectionPlanningParameterItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCorrectionPlanningParameterItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.correctionPlanningParameterId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCorrectionPlanningParameterItemOTO> getResultTypeClass() {
		return BCcgdCorrectionPlanningParameterItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_PLANNING_PARAMETER_ID,
				metadata.correctionPlanningParameterId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_PLANNING_PARAMETER_CODE,
				metadata.correctionPlanningParameterCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.PARAMETER_DISCRIMINATOR,
				metadata.parameterDiscriminator);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.PARAMETER_TYPE,
				metadata.parameterType);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.DISCRIMINATOR_CODES,
				metadata.discriminatorCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_IN_DAYS,
				metadata.correctionInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.ACTIVE,
				metadata.active);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT,
				metadata.inEffect);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.correctionPlanningParameterId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCorrectionPlanningParameterItemOTO> aQuery) {
		aQuery.orderBy(metadata.correctionPlanningParameterId.asc());
	}
}
