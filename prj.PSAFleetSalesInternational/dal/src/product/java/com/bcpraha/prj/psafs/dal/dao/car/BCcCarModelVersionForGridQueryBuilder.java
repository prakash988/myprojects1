package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelVersionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car model version for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.04.2022 13:33
 */
public class BCcCarModelVersionForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelVersionItemOTO> {

	private BCcgCarModelVersionForGridEOMetadata metadata;
	private final BCcDataId carModelId;

	/**
	 * @param aCarModelId car model id
	 */
	public BCcCarModelVersionForGridQueryBuilder(BCcDataId aCarModelId) {
		carModelId = aCarModelId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("cmvfg", aQueryBuilderAlias);
		metadata = new BCcgCarModelVersionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarModelVersionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelVersionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (carModelId != null) {
			query.where(metadata.carModelId.eq(carModelId));
		}

		query.where(metadata.isDefaultVersion.eq(true).or(metadata.isDeleted.eq(false)));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelVersionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelVersionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelVersionItemOTO> getResultTypeClass() {
		return BCcgdCarModelVersionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_ID, metadata.carModelVersionId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE, metadata.carModelVersionCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_NAME, metadata.carModelVersionName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.STATE, metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.SIGNIFICANT, metadata.isSignificant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_LINE_CODE, metadata.carLineCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_LINE_NAME, metadata.carModelVersionName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.DEFAULT_VERSION, metadata.isDefaultVersion);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_BODY_CODE,
				metadata.carBodyCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_DESIGN_CODE,
				metadata.carDesignCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_ENGINE_CODE,
				metadata.carEngineCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_GEAR_BOX_CODE,
				metadata.carGearBoxCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COUNTRY_CODE,
				metadata.carCountryCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CUSTOMER_SEGMENT_CODE,
				metadata.carCustomerSegmentCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_CODE,
				metadata.carModelYearCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_VERSION_CODE,
				metadata.carModelYearVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_UTILIZATION_CODE,
				metadata.carUtilizationCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_FUEL_TYPE_CODE,
				metadata.carFuelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_TAX_CODE,
				metadata.carTaxCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE,
				metadata.commercialCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE,
				metadata.commercialCarModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE,
				metadata.logisticCarModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SERIE_CODE,
				metadata.carModelSerieCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE,
				metadata.carModelSpecialSerieCode);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelVersionId;
	}
}
