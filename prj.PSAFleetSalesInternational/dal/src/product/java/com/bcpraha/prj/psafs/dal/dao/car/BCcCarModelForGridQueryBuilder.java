package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car model query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2020 11:34
 */
public class BCcCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelFlatItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCnCarModelDefinitionType carModelDefinitionType;
	private BCcgCarModelForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCarModelDefinitionType car model definition type
	 */
	public BCcCarModelForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType) {
		marketMandantCondition = aMarketMandantCondition;
		carModelDefinitionType = aCarModelDefinitionType;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("cnfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (carModelDefinitionType != null) {
			query.where(metadata.carModelDefinitionType.eq(carModelDefinitionType));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(38);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_ID, metadata.carModelId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.YEAR, metadata.year);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_DESCRIPTION, metadata.carModelDescription);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_TYPE, metadata.carModelType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.IS_ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.IS_USED, metadata.isUsed);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.SIGNIFICANT, metadata.significant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.STATE, metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_CODE, metadata.carLineCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_BODY_CONDITION, metadata.carBodyCondition);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_BODY_CONDITION_INCLUDED, metadata.isCarBodyConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_DESIGN_CONDITION, metadata.carDesignCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_DESIGN_CONDITION_INCLUDED,
				metadata.isCarDesignConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_ENGINE_CONDITION, metadata.carEngineCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_ENGINE_CONDITION_INCLUDED,
				metadata.isCarEngineConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_GEAR_BOX_CONDITION, metadata.carGearBoxCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_GEAR_BOX_CONDITION_INCLUDED,
				metadata.isCarGearBoxConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COUNTRY_CONDITION, metadata.countryCondition);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COUNTRY_CONDITION_INCLUDED, metadata.isCountryConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION, metadata.customerSegmentCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION_INCLUDED,
				metadata.isCustomerSegmentConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CONDITION, metadata.carModelYearCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CONDITION_INCLUDED,
				metadata.isCarModelYearConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CONDITION, metadata.carFuelTypeCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CONDITION_INCLUDED,
				metadata.isCarFuelTypeConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_UTILIZATION_CONDITION, metadata.carUtilizationTypeCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION_INCLUDED,
				metadata.isCarUtilizationTypeConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION,
				metadata.commercialCarModelCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED,
				metadata.isCommercialCarModelConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
				metadata.commercialCarModelVersionCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED,
				metadata.isCommercialCarModelVersionConditionIncluded);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
				metadata.logisticCarModelVersionCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED,
				metadata.isLogisticCarModelVersionConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_SERIE_CONDITION, metadata.carSerieCondition);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_SERIE_CONDITION_INCLUDED, metadata.isCarSerieConditionIncluded);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION, metadata.carSpecialSerieCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION_INCLUDED,
				metadata.isCarSpecialSerieConditionIncluded);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.SPECIFIC_CAR_MODEL, metadata.isSpecificCarModel);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE, metadata.carModelVersionCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelId;
	}
}
