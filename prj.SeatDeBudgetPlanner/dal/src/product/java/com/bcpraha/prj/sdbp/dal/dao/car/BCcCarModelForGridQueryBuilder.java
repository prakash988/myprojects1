package com.bcpraha.prj.sdbp.dal.dao.car;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCcgdCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/12/2023 10:21 AM
 */
public class BCcCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelItemOTO> {

	private final Collection<BCnCarBrand> carBrandCollection;
	private BCcgCarModelForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcCarModelForGridQueryBuilder}
	 *
	 * @param aCarBrandCollection car brand collection
	 */
	public BCcCarModelForGridQueryBuilder(Collection<BCnCarBrand> aCarBrandCollection) {
		carBrandCollection = aCarBrandCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("cmfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (carBrandCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.carBrand, carBrandCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelItemOTO> getResultTypeClass() {
		return BCcgdCarModelItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID, metadata.carModelId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_BRAND, metadata.carBrand);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.USED, metadata.isUsed);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.carModelId;
	}
}
