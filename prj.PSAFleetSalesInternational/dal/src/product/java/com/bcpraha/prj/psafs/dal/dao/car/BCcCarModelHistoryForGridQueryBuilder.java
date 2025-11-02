package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelHistoryForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelHistoryForGridQueryBuilder}
 * </p>
 * <p>
 * Description: car model history for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/24/2021 10:14 AM
 */
public class BCcCarModelHistoryForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelHistoryItemOTO> {

	private BCcgCarModelHistoryForGridEOMetadata metadata;

	private final BCcDataId carModelId;

	/**
	 * @param aCarModelId car model identifier
	 */
	public BCcCarModelHistoryForGridQueryBuilder(BCcDataId aCarModelId) {
		carModelId = aCarModelId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("cmhfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelHistoryForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelHistoryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelHistoryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		if (carModelId != null) {
			query.where(metadata.carModelId.eq(carModelId));
		}
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelHistoryItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelHistoryId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelHistoryItemOTO> getResultTypeClass() {
		return BCcgdCarModelHistoryItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(26);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_HISTORY_ID, metadata.carModelHistoryId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_ID, metadata.carModelId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_DESCRIPTION, metadata.carModelDescription);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_LINE_CODE, metadata.carLineCode);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_BODY_CONDITION, metadata.carBodyCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_BODY_CONDITION_INCLUDED,
				metadata.isCarBodyConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_DESIGN_CONDITION, metadata.carDesignCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_DESIGN_CONDITION_INCLUDED,
				metadata.isCarDesignConditionIncluded);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_ENGINE_CONDITION, metadata.carEngineCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_ENGINE_CONDITION_INCLUDED,
				metadata.isCarEngineConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_GEAR_BOX_CONDITION, metadata.carGearBoxCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_GEAR_BOX_CONDITION_INCLUDED,
				metadata.isCarGearBoxConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COUNTRY_CONDITION, metadata.countryCondition);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COUNTRY_CONDITION_INCLUDED, metadata.isCountryConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION, metadata.customerSegmentCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION_INCLUDED,
				metadata.isCustomerSegmentConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_YEAR_CONDITION, metadata.carModelYearCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_YEAR_CONDITION_INCLUDED,
				metadata.isCarModelYearConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_FUEL_TYPE_CONDITION, metadata.carFuelTypeCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_FUEL_TYPE_CONDITION_INCLUDED,
				metadata.isCarFuelTypeConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION,
				metadata.carUtilizationTypeCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION_INCLUDED,
				metadata.isCarUtilizationTypeConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION,
				metadata.commercialCarModelCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED,
				metadata.isCommercialCarModelConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
				metadata.commercialCarModelVersionCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED,
				metadata.isCommercialCarModelVersionConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
				metadata.logisticCarModelVersionCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED,
				metadata.isLogisticCarModelVersionConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SERIE_CONDITION, metadata.carSerieCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SERIE_CONDITION_INCLUDED,
				metadata.isCarSerieConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION, metadata.carSpecialSerieCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION_INCLUDED,
				metadata.isCarSpecialSerieConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelHistoryId;
	}
}
