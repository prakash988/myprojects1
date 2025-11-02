package com.bcpraha.prj.sdbp.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCcgdCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelSetForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelSetForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car model set for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/21/2023 2:18 PM
 */
public class BCcCarModelSetForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelSetItemOTO> {

	private BCcgCarModelSetForGridEOMetadata metadata;

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String enityAlias = resolveEntityAlias("cmsfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelSetForGridEOMetadata(enityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelSetItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelSetItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelSetItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelSetId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelSetItemOTO> getResultTypeClass() {
		return BCcgdCarModelSetItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_ID, metadata.carModelSetId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.YEAR, metadata.year);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.PLANNING_INSTRUMENT_TYPE, metadata.planningInstrumentType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.USED, metadata.isUsed);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.carModelSetId;
	}
}
